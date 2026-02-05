package lp.JavaFxClient.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lp.JavaFxClient.models.CategoriaDTO;
import lp.JavaFxClient.models.DespesaDTO;
import lp.JavaFxClient.models.UserDTO;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

public class ApiService {

    private static final String BASE_URL = "http://localhost:8080/api";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper;

    public ApiService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        
        System.out.println("=== API SERVICE INITIALIZED ===");
        System.out.println("Base URL: " + BASE_URL);
    }
    private UserDTO currentUser = null;
    // ==================== GESTÃO DE SESSÃO ====================

public void setCurrentUser(UserDTO user) {
    this.currentUser = user;
    System.out.println("✅ User logado: " + user.getName() + " - Role: " + user.getRole());
}

public UserDTO getCurrentUser() {
    return this.currentUser;
}

public void clearCurrentUser() {
    this.currentUser = null;
    System.out.println("🔓 Sessão limpa");
}

    // ==================== MÉTODOS GENÉRICOS (manter compatibilidade) ====================
    
    public String get(String path) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body();
            }

            return "ERROR: status " + response.statusCode();

        } catch (Exception e) {
            System.err.println("❌ GET Error: " + e.getMessage());
            return "ERROR: " + e.getMessage();
        }
    }

    public String post(String path, String json) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body();
            }

            return "ERROR: status " + response.statusCode();

        } catch (Exception e) {
            System.err.println("❌ POST Error: " + e.getMessage());
            return "ERROR: " + e.getMessage();
        }
    }

    public String delete(String path) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .DELETE()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return "OK";
            }

            return "ERROR: status " + response.statusCode();

        } catch (Exception e) {
            System.err.println("❌ DELETE Error: " + e.getMessage());
            return "ERROR: " + e.getMessage();
        }
    }

    // ==================== USER ENDPOINTS ====================
    
    public UserDTO login(String email, String password) {
        String path = "/users/login?email=" + email + "&password=" + password;
        
        System.out.println("\n=== LOGIN REQUEST ===");
        System.out.println("URL: " + BASE_URL + path);
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .POST(HttpRequest.BodyPublishers.noBody())
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());
            System.out.println("Body: " + response.body());

            if (response.statusCode() == 200) {
                UserDTO user = objectMapper.readValue(response.body(), UserDTO.class);
                System.out.println("✅ Login successful: " + user.getName());
                return user;
            } else if (response.statusCode() == 401) {
                throw new RuntimeException("Credenciais inválidas!");
            } else if (response.statusCode() == 404) {
                throw new RuntimeException("Endpoint não encontrado!");
            } else {
                throw new RuntimeException("Erro no servidor: " + response.statusCode());
            }

        } catch (java.net.ConnectException e) {
            System.err.println("❌ Connection refused!");
            throw new RuntimeException("API não está rodando! Inicie o servidor.");
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao conectar: " + e.getMessage());
        }
    }
    
    public UserDTO register(UserDTO user) {
        String path = "/users/register";
        
        System.out.println("\n=== REGISTER REQUEST ===");
        System.out.println("URL: " + BASE_URL + path);
        
        try {
            String jsonBody = objectMapper.writeValueAsString(user);
            System.out.println("Body: " + jsonBody);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());
            System.out.println("Response: " + response.body());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                UserDTO registered = objectMapper.readValue(response.body(), UserDTO.class);
                System.out.println("✅ Registration successful");
                return registered;
            } else {
                throw new RuntimeException("Erro ao registar: " + response.body());
            }

        } catch (java.net.ConnectException e) {
            System.err.println("❌ Connection refused!");
            throw new RuntimeException("API não está rodando!");
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao registar: " + e.getMessage());
        }
    }

    // ==================== CATEGORIA ENDPOINTS ====================
    
    public List<CategoriaDTO> getAllCategorias() {
        String path = "/categories";
        
        System.out.println("\n=== GET CATEGORIES ===");
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());

            if (response.statusCode() == 200) {
                List<CategoriaDTO> categorias = objectMapper.readValue(
                    response.body(), 
                    new TypeReference<List<CategoriaDTO>>() {}
                );
                System.out.println("✅ Categories loaded: " + categorias.size());
                return categorias;
            }
            throw new RuntimeException("Erro ao buscar categorias");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao buscar categorias: " + e.getMessage());
        }
    }
    
    public CategoriaDTO createCategoria(CategoriaDTO categoria) {
    // Obter o role do utilizador logado
    UserDTO user = this.getCurrentUser(); // ← MUDANÇA AQUI
    
    if (user == null) {
        throw new RuntimeException("Nenhum utilizador autenticado!");
    }
    
    String role = user.getRole();
    String path = "/categories?role=" + role;
    
    System.out.println("\n=== CREATE CATEGORY ===");
    System.out.println("Role: " + role);
    
    try {
        String jsonBody = objectMapper.writeValueAsString(categoria);
        System.out.println("JSON: " + jsonBody);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        System.out.println("Status: " + response.statusCode());
        System.out.println("Response: " + response.body());

        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            CategoriaDTO created = objectMapper.readValue(response.body(), CategoriaDTO.class);
            System.out.println("✅ Categoria criada!");
            return created;
        }
        
        throw new RuntimeException("Erro API (" + response.statusCode() + "): " + response.body());

    } catch (RuntimeException e) {
        throw e;
    } catch (Exception e) {
        System.err.println("❌ Erro: " + e.getMessage());
        throw new RuntimeException("Falha na ligação: " + e.getMessage());
    }
}
    
   public void updateCategoria(Long id, CategoriaDTO categoria) {
    UserDTO user = this.getCurrentUser(); // ← MUDANÇA AQUI
    
    if (user == null) {
        throw new RuntimeException("Nenhum utilizador autenticado!");
    }
    
    String role = user.getRole();
    String path = "/categories/" + id + "?role=" + role;
    
    System.out.println("\n=== UPDATE CATEGORY ===");
    
    try {
        String jsonBody = objectMapper.writeValueAsString(categoria);
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new RuntimeException("Erro ao atualizar categoria: " + response.body());
        }
        System.out.println("✅ Category updated");

    } catch (Exception e) {
        System.err.println("❌ Error: " + e.getMessage());
        throw new RuntimeException("Erro ao atualizar: " + e.getMessage());
    }
}
    
    public void deleteCategoria(Long id) {
    UserDTO user = this.getCurrentUser(); // ← MUDANÇA AQUI
    
    if (user == null) {
        throw new RuntimeException("Nenhum utilizador autenticado!");
    }
    
    String role = user.getRole();
    String path = "/categories/" + id + "?role=" + role;
    
    System.out.println("\n=== DELETE CATEGORY ===");
    
    try {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        System.out.println("Status: " + response.statusCode());

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new RuntimeException("Erro ao eliminar categoria: " + response.body());
        }
        System.out.println("✅ Category deleted");

    } catch (Exception e) {
        System.err.println("❌ Error: " + e.getMessage());
        throw new RuntimeException("Erro ao eliminar: " + e.getMessage());
    }
}
    // ==================== DESPESA ENDPOINTS ====================
    
    public List<DespesaDTO> getDespesasByUser(Long userId) {
        String path = "/despesas/user/" + userId;
        
        System.out.println("\n=== GET DESPESAS ===");
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());

            if (response.statusCode() == 200) {
                List<DespesaDTO> despesas = objectMapper.readValue(
                    response.body(), 
                    new TypeReference<List<DespesaDTO>>() {}
                );
                System.out.println("✅ Despesas loaded: " + despesas.size());
                return despesas;
            }
            throw new RuntimeException("Erro ao buscar despesas");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao buscar despesas: " + e.getMessage());
        }
    }
    
    public DespesaDTO createDespesa(DespesaDTO despesa) {
        String path = "/despesas";
        
        System.out.println("\n=== CREATE DESPESA ===");
        
        try {
            String jsonBody = objectMapper.writeValueAsString(despesa);
            System.out.println("Body: " + jsonBody);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());
            System.out.println("Response: " + response.body());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                DespesaDTO created = objectMapper.readValue(response.body(), DespesaDTO.class);
                System.out.println("✅ Despesa created");
                return created;
            }
            throw new RuntimeException("Erro ao criar despesa: " + response.body());

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao criar despesa: " + e.getMessage());
        }
    }
    
    public void updateDespesa(Long id, DespesaDTO despesa) {
        String path = "/despesas/" + id;
        
        System.out.println("\n=== UPDATE DESPESA ===");
        
        try {
            String jsonBody = objectMapper.writeValueAsString(despesa);
            
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new RuntimeException("Erro ao atualizar despesa");
            }
            System.out.println("✅ Despesa updated");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw new RuntimeException("Erro ao atualizar: " + e.getMessage());
        }
    }
    
    public void deleteDespesa(Long id) {
        String path = "/despesas/" + id;
        
        System.out.println("\n=== DELETE DESPESA ===");
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + path))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("Status: " + response.statusCode());

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new RuntimeException("Erro ao eliminar despesa");
            }
            System.out.println("✅ Despesa deleted");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            throw new RuntimeException("Erro ao eliminar: " + e.getMessage());
        }
    }
}