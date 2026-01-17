package lp.JavaFxClient.models;


import java.time.LocalDate;

public class DespesaDTO {
    private Long id;
    private Double valor;
    private String descricao;
    private String data;

    public Long getId() { return id; }
    public Double getValor() { return valor; }
    public String getDescricao() { return descricao; }
    public String getData() { return data; }
}
