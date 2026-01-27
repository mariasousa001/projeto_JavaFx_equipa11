package lp.JavaFxClient.controllers;

import javafx.collections.FXCollections;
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
        // 1. Ler o texto
        String nome = txtNovaCategoria.getText();

        if (nome == null || nome.trim().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Escreva um nome primeiro!").showAndWait();
            return;
        }

        try {
            // 2. Criar a categoria
            CategoriaDTO nova = new CategoriaDTO();
            nova.setNome(nome);
            api.createCategoria(nova);

            // 3. Limpar a caixa e atualizar a tabela
            txtNovaCategoria.clear();
            onRefresh(); 

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erro ao criar: " + e.getMessage()).showAndWait();
        }
    }
}