package lp.JavaFxClient.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lp.JavaFxClient.services.ApiService;

public class RegistoController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cargoComboBox;

    private final ApiService api = new ApiService();

    @FXML
public void initialize() {
    // Adicionar opções ao ComboBox
    if (cargoComboBox != null) {
        cargoComboBox.getItems().addAll("User", "Admin");
        cargoComboBox.setValue("User"); // Definir padrão
    }
}

    @FXML
    public void onRegistar() {
        if (txtNome.getText().isBlank() ||
            txtEmail.getText().isBlank() ||
            txtPassword.getText().isBlank() ||
            cargoComboBox.getValue() == null) {

            showError("Preenche todos os campos");
            return;
        }

        String json = """
        {
          "nome": "%s",
          "email": "%s",
          "password": "%s",
          "cargo": "%s"
        }
        """.formatted(
                txtNome.getText(),
                txtEmail.getText(),
                txtPassword.getText(),
                cargoComboBox.getValue()
        );

        try {
            api.post("/users", json);

            Alert a = new Alert(Alert.AlertType.INFORMATION,
                    "Registo efetuado com sucesso!");
            a.showAndWait();

            voltarLogin();

        } catch (Exception e) {
            showError("Erro no registo");
        }
    }

    @FXML
    public void onVoltar() {
        voltarLogin();
    }

    private void voltarLogin() {
        try {
            Stage stage = (Stage) txtEmail.getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/login-view.fxml")
            );

            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Login");

        } catch (Exception e) {
            showError("Erro ao voltar ao login");
        }
    }

    private void showError(String m) {
        Alert a = new Alert(Alert.AlertType.ERROR, m);
        a.showAndWait();
    }
}