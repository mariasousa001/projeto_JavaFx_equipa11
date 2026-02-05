package lp.JavaFxClient.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lp.JavaFxClient.models.CategoriaDTO;
import lp.JavaFxClient.models.UserDTO;
import lp.JavaFxClient.services.ApiService;

import java.util.List;

public class CategoriasController {

    @FXML private TableView<CategoriaDTO> table;
    @FXML private TableColumn<CategoriaDTO, Long> colId;
    @FXML private TableColumn<CategoriaDTO, String> colNome;

    // A variável para a nova caixa de texto
    @FXML private TextField txtNovaCategoria;

    private final ApiService api = new ApiService();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        onRefresh();
    }

    @FXML
    public void onRefresh() {
        try {
            List<CategoriaDTO> lista = api.getAllCategorias();
            table.setItems(FXCollections.observableArrayList(lista));
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erro: " + e.getMessage()).showAndWait();
        }
    }

    @FXML
public void onAdd() {
    String nome = txtNovaCategoria.getText();

    if (nome == null || nome.trim().isEmpty()) {
        new Alert(Alert.AlertType.WARNING, "Escreva um nome primeiro!").showAndWait();
        return;
    }

    // ✅ VERIFICAR SE É ADMIN
    UserDTO currentUser = api.getCurrentUser();
    
    if (currentUser == null) {
        new Alert(Alert.AlertType.ERROR, "Faça login primeiro!").showAndWait();
        return;
    }
    
    if (!"Admin".equalsIgnoreCase(currentUser.getRole())) {
        new Alert(Alert.AlertType.WARNING, "Apenas administradores podem criar categorias!").showAndWait();
        return;
    }

    try {
        CategoriaDTO nova = new CategoriaDTO();
        nova.setNome(nome);
        api.createCategoria(nova);

        txtNovaCategoria.clear();
        onRefresh(); 

    } catch (Exception e) {
        new Alert(Alert.AlertType.ERROR, "Erro ao criar: " + e.getMessage()).showAndWait();
    }
}
}