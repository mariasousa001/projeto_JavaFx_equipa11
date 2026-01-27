package lp.JavaFxClient.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DespesaDTO {
    
    private Long id;
    private UserDTO utilizador;
    private CategoriaDTO categoria;
    private Double valor;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate data;
    
    private String metodoPagamento;
    private String descricao;
    
    public DespesaDTO() {}
    
    public DespesaDTO(Long id, UserDTO utilizador, CategoriaDTO categoria, 
                      Double valor, LocalDate data, String metodoPagamento, String descricao) {
        this.id = id;
        this.utilizador = utilizador;
        this.categoria = categoria;
        this.valor = valor;
        this.data = data;
        this.metodoPagamento = metodoPagamento;
        this.descricao = descricao;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public UserDTO getUtilizador() {
        return utilizador;
    }
    
    public void setUtilizador(UserDTO utilizador) {
        this.utilizador = utilizador;
    }
    
    public CategoriaDTO getCategoria() {
        return categoria;
    }
    
    public void setCategoria(CategoriaDTO categoria) {
        this.categoria = categoria;
    }
    
    public Double getValor() {
        return valor;
    }
    
    public void setValor(Double valor) {
        this.valor = valor;
    }
    
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
    }
    
    public String getMetodoPagamento() {
        return metodoPagamento;
    }
    
    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    @Override
    public String toString() {
        return "DespesaDTO{" +
                "id=" + id +
                ", valor=" + valor +
                ", data=" + data +
                ", categoria=" + (categoria != null ? categoria.getNome() : "N/A") +
                ", metodoPagamento='" + metodoPagamento + '\'' +
                '}';
    }
}