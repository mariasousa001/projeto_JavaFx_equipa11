package lp.JavaFxClient.controllers;

import java.net.URL;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MainController {

    @FXML
    private AnchorPane contentPane;

    // Ao arrancar a app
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
            URL resource = getClass().getResource(fxmlPath);

            if (resource == null) {
                throw new RuntimeException("FXML não encontrado no classpath: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(resource);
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
    try {
        // Carregar a tela de login
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login-view.fxml"));
        Parent loginView = loader.load();
        
        // Obter o Stage atual e trocar a cena
        Stage stage = (Stage) contentPane.getScene().getWindow();
        Scene scene = new Scene(loginView);
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
        
    } catch (Exception e) {
        e.printStackTrace();
        Alert errorAlert = new Alert(Alert.AlertType.ERROR);
        errorAlert.setContentText("Erro ao fazer logout: " + e.getMessage());
        errorAlert.showAndWait();
    }
}

    @FXML
    public void onExit() {
        Stage stage = (Stage) contentPane.getScene().getWindow();
        stage.close();
    }
}
