package lp.JavaFxClient.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private AnchorPane contentPane;

    // Ao arrancar a app mostra logo as despesas
    @FXML
    public void initialize() {
        showDespesasView();
    }

    // ================= VISTAS =================

    @FXML
    public void showDespesasView() {
        loadView("/despesas-table.fxml");
    }

    @FXML
    public void showNovaDespesaView() {
        loadView("/despesa-form.fxml");
    }

    @FXML
    public void showCategoriasView() {
        loadView("/categorias-table.fxml");
    }

    @FXML
    public void showDashboardView() {
        loadView("/dashboard.fxml");
    }

    // ============ MÉTODO CENTRAL ==============

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Node view = loader.load();

            contentPane.getChildren().setAll(view);

            AnchorPane.setTopAnchor(view, 0.0);
            AnchorPane.setRightAnchor(view, 0.0);
            AnchorPane.setBottomAnchor(view, 0.0);
            AnchorPane.setLeftAnchor(view, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
            Alert a = new Alert(
                    Alert.AlertType.ERROR,
                    "Erro ao carregar vista:\n" + e.getMessage()
            );
            a.showAndWait();
        }
    }

    // ================= MENU ===================

    @FXML
    public void onLogout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Logout");
        alert.setHeaderText(null);
        alert.setContentText("Logout efetuado com sucesso.");
        alert.showAndWait();

        // mais tarde: voltar ao login.fxml
    }

    @FXML
    public void onExit() {
        Stage stage = (Stage) contentPane.getScene().getWindow();
        stage.close();
    }
}
