package lp.JavaFxClient.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lp.JavaFxClient.services.ApiService;

public class LoginController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;

    private final ApiService api = new ApiService();

    @FXML
    public void onLogin() {
        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            showError("Preencha todos os campos.");
            return;
        }

        String result = api.post(
                "/users/login?email=" + email + "&password=" + password,
                null
        );

        if (result.startsWith("ERROR")) {
            showError(result);
            return;
        }

        openMainView();
    }

    private void openMainView() {
        try {
            Stage stage = (Stage) txtEmail.getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/main-view.fxml")
            );

            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Gestão de Despesas");
            stage.show();

        } catch (Exception e) {
            showError("Erro ao abrir aplicação: " + e.getMessage());
        }
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg);
        a.showAndWait();
    }
}
