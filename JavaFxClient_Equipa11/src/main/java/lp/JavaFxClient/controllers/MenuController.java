package lp.JavaFxClient.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MenuController {

    private AnchorPane contentPane;

    public void setContentPane(AnchorPane contentPane) {
        this.contentPane = contentPane;
    }

    @FXML
    public void showDespesas() {
        load("/despesas-table.fxml");
    }

    @FXML
    public void showNovaDespesa() {
        load("/despesa-form.fxml");
    }

    @FXML
    public void showCategorias() {
        load("/categorias-table.fxml");
    }

    @FXML
    public void showDashboard() {
        load("/dashboard.fxml");
    }

    @FXML
    public void onLogout() {
        Stage stage = (Stage) contentPane.getScene().getWindow();
        stage.close();
    }

    private void load(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Node view = loader.load();

            contentPane.getChildren().setAll(view);
            AnchorPane.setTopAnchor(view, 0.0);
            AnchorPane.setRightAnchor(view, 0.0);
            AnchorPane.setBottomAnchor(view, 0.0);
            AnchorPane.setLeftAnchor(view, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

