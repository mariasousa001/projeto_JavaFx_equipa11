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
    try {
        long userId = 1L; 
        long categoriaId = 1L;

        // CORREÇÃO: Removemos o "/api" inicial porque o ApiService já o tem!
        // Antes: "/api/despesas/total?..."
        // Agora: "/despesas/total?..."
        String pathTotal = "/despesas/total?userId=" + userId + "&categoriaId=" + categoriaId;
        
        String totalResponse = api.get(pathTotal);
        lblTotal.setText("Total gasto: " + totalResponse + "€");

        // CORREÇÃO: Removemos o "/api" inicial aqui também
        // Antes: "/api/despesas/user/..."
        // Agora: "/despesas/user/..."
        String listaJson = api.get("/despesas/user/" + userId);
        
        if (!listaJson.startsWith("ERROR:")) {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            java.util.List<?> lista = mapper.readValue(listaJson, java.util.List.class);
            lblNumDespesas.setText("Número de despesas: " + lista.size());
        }

    } catch (Exception e) {
        lblNumDespesas.setText("Erro.");
    }
}
}
