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

            List<CategoriaDTO> categorias =
                    mapper.readValue(json, new TypeReference<List<CategoriaDTO>>() {});

            table.getItems().setAll(categorias);

        } catch (Exception e) {
            showError("Erro ao carregar categorias:\n" + e.getMessage());
        }
    }

    @FXML
    public void onAdd() {
        showInfo("Info", "Adicionar categoria (por implementar)");
    }

    @FXML
    public void onEdit() {
        CategoriaDTO c = table.getSelectionModel().getSelectedItem();
        if (c == null) {
            showError("Seleciona uma categoria primeiro");
            return;
        }

        showInfo("Editar", "Editar categoria:\nID=" + c.getId() + "\nNome=" + c.getNome());
    }

    @FXML
    public void onDelete() {
        CategoriaDTO c = table.getSelectionModel().getSelectedItem();
        if (c == null) {
            showError("Seleciona uma categoria primeiro");
            return;
        }

        api.delete("/categories/" + c.getId() + "?role=ADMIN");
        loadCategorias();
    }

    private void showError(String m) {
        Alert a = new Alert(Alert.AlertType.ERROR, m);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void showInfo(String t, String m) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, m);
        a.setTitle(t);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
