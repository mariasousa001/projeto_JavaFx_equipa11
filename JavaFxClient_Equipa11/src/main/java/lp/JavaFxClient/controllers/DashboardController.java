package lp.JavaFxClient.controllers;


import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import lp.JavaFxClient.services.ApiService;

public class DashboardController {

    @FXML
    private Label lblTotal;

    @FXML
    private Label lblNumDespesas;

    private final ApiService api = new ApiService();

    @FXML
    public void initialize() {
        loadDashboard();
    }

    @FXML
    public void onRefresh() {
        loadDashboard();
    }

    private void loadDashboard() {
    long userId = 1L; // O teu user fixo

    // --- 1. CARREGAR NÚMERO DE DESPESAS (Isto já está a funcionar) ---
    try {
        // Usa o método do ApiService que já corrige as datas!
        // Se usares api.get(...) manual, tens de configurar o mapper com JavaTimeModule
        String json = api.get("/despesas/user/" + userId);
        
        if (json != null && !json.startsWith("ERROR")) {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule()); // IMPORTANTE
            
            java.util.List<?> lista = mapper.readValue(json, java.util.List.class);
            lblNumDespesas.setText("Número de despesas: " + lista.size());
        }
    } catch (Exception e) {
        System.out.println("Erro ao contar: " + e.getMessage());
    }

    // --- 2. CARREGAR TOTAL GASTO (Onde está o problema) ---
    try {
        long categoriaId = 1L; // Tens de ter uma categoria válida (ex: 1)
        
        // URL tem de ter userId E categoriaId
        String path = "/despesas/total?userId=" + userId + "&categoriaId=" + categoriaId;
        String resposta = api.get(path);

        // Verifica se veio erro antes de mostrar
        if (resposta.startsWith("ERROR")) {
            System.out.println("Erro no Total: " + resposta);
            lblTotal.setText("Erro na API");
        } else {
            // Tenta formatar para garantir que é um número
            double total = Double.parseDouble(resposta);
            lblTotal.setText("Total gasto: " + total + "€");
        }
    } catch (NumberFormatException e) {
        lblTotal.setText("Erro: Não é número");
    } catch (Exception e) {
        lblTotal.setText("Erro ao calcular");
        e.printStackTrace();
    }
}
}
