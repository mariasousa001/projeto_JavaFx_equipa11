package lp.JavaFxClient.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lp.JavaFxClient.models.CategoriaDTO;
import lp.JavaFxClient.services.ApiService;

import java.util.List;

public class CategoriasController {

    @FXML private TableView<CategoriaDTO> table;
    @FXML private TableColumn<CategoriaDTO, Long> colId;
    @FXML private TableColumn<CategoriaDTO, String> colNome;

    private final ApiService api = new ApiService();
    private final ObjectMapper mapper = new ObjectMapper();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        loadCategorias();
    }

    @FXML
    public void onRefresh() {
        loadCategorias();
    }

    private void loadCategorias() {
        try {
            String json = api.get("/categories");

            if (json.startsWith("ERROR")) {
                showError(json);
                return;
            }

            List<CategoriaDTO> categorias =
                    mapper.readValue(json, new TypeReference<List<CategoriaDTO>>() {});

            table.getItems().setAll(categorias);

        } catch (Exception e) {
            showError("Error loading categories: " + e.getMessage());
        }
    }

    @FXML
    public void onAdd() {
        showInfo("TODO", "Abrir formulário para criar categoria (categoria-form.fxml)");
    }

    @FXML
    public void onEdit() {
        CategoriaDTO selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a category first.");
            return;
        }

        showInfo("TODO", "Abrir formulário para editar categoria: " + selected.getNome());
    }

    @FXML
    public void onDelete() {
        CategoriaDTO selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a category first.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete category " + selected.getNome() + "?",
                ButtonType.YES, ButtonType.NO);

        confirm.showAndWait();
        if (confirm.getResult() != ButtonType.YES) return;

        String result = api.delete("/categories/" + selected.getId());
        showInfo("Delete result", result);
        loadCategorias();
    }

    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg);
        a.showAndWait();
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg);
        a.setTitle(title);
        a.showAndWait();
    }
}

