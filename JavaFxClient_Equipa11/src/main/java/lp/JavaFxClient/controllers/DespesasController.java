package lp.JavaFxClient.controllers;

import javafx.beans.property.SimpleStringProperty; // Importante para a Categoria
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lp.JavaFxClient.models.DespesaDTO;
import lp.JavaFxClient.services.ApiService;

import java.time.LocalDate;
import java.util.List;

public class DespesasController {

    @FXML private TableView<DespesaDTO> table;
    @FXML private TableColumn<DespesaDTO, Long> colId;
    @FXML private TableColumn<DespesaDTO, Double> colValor;
    @FXML private TableColumn<DespesaDTO, LocalDate> colData;
    
    // Novas colunas (repara nos tipos)
    @FXML private TableColumn<DespesaDTO, String> colCategoria;
    @FXML private TableColumn<DespesaDTO, String> colMetodo;

    private final ApiService api = new ApiService();

    @FXML
    public void initialize() {
        // Colunas simples (Valor, Data, ID)
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));
        
        // Coluna Método de Pagamento (texto simples)
        colMetodo.setCellValueFactory(new PropertyValueFactory<>("metodoPagamento"));

        // --- COLUNA CATEGORIA (ESPECIAL) ---
        // Como a Categoria é um objeto, temos de entrar nele e pegar no Nome
        colCategoria.setCellValueFactory(cellData -> {
            if (cellData.getValue().getCategoria() != null) {
                // Mostra o nome da categoria
                return new SimpleStringProperty(cellData.getValue().getCategoria().getNome());
            } else {
                return new SimpleStringProperty("Sem Categoria");
            }
        });

        loadDespesas();
    }

    @FXML
    public void onRefresh() {
        loadDespesas();
    }

    private void loadDespesas() {
        try {
            Long userId = 1L;
            List<DespesaDTO> despesas = api.getDespesasByUser(userId);
            table.getItems().setAll(despesas);

        } catch (Exception e) {
            showError("Erro ao carregar despesas:\n" + e.getMessage());
        }
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}