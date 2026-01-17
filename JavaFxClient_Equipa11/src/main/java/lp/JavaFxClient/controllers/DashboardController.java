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
            // Exemplos de endpoints (ajusta se necessário)
            String total = api.get("/despesas/total");
            String count = api.get("/despesas/count");

            lblTotal.setText("Total gasto: " + total);
            lblNumDespesas.setText("Número de despesas: " + count);

        } catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR,
                    "Erro ao carregar dashboard: " + e.getMessage());
            a.showAndWait();
        }
    }
}
