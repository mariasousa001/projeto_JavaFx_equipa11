package lp.JavaFxClient.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import lp.JavaFxClient.services.ApiService;

public class DespesaFormController {

    @FXML private TextField txtValor;
    @FXML private TextField txtData;
    @FXML private TextField txtDescricao;
    @FXML private TextField txtMetodo;
    @FXML private TextField txtCategoriaId;
    @FXML private TextField txtUserId;

    private final ApiService api = new ApiService();

    @FXML
    public void onSave() {
        try {
            String json = """
                {
                  "valor": %s,
                  "data": "%s",
                  "descricao": "%s",
                  "metodoPagamento": "%s",
                  "utilizador": { "id": %s },
                  "categoria": { "id": %s }
                }
                """.formatted(
                    txtValor.getText(),
                    txtData.getText(),
                    txtDescricao.getText(),
                    txtMetodo.getText(),
                    txtUserId.getText(),
                    txtCategoriaId.getText()
                );

            String result = api.post("/despesas", json);

            Alert a = new Alert(
                    Alert.AlertType.INFORMATION,
                    "Despesa criada com sucesso:\n" + result
            );
            a.setHeaderText(null);
            a.showAndWait();

            clearForm();

        } catch (Exception e) {
            Alert a = new Alert(
                    Alert.AlertType.ERROR,
                    "Erro ao criar despesa:\n" + e.getMessage()
            );
            a.setHeaderText(null);
            a.showAndWait();
        }
    }

    @FXML
    public void onCancel() {
        clearForm();
    }

    private void clearForm() {
        txtValor.clear();
        txtData.clear();
        txtDescricao.clear();
        txtMetodo.clear();
        txtCategoriaId.clear();
        txtUserId.clear();
    }
}
