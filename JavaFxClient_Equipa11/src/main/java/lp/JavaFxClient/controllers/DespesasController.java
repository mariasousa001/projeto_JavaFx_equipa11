package lp.JavaFxClient.controllers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lp.JavaFxClient.models.DespesaDTO;
import lp.JavaFxClient.services.ApiService;

import java.util.List;

public class DespesasController {

    @FXML private TableView<DespesaDTO> table;
    @FXML private TableColumn<DespesaDTO, Long> colId;
    @FXML private TableColumn<DespesaDTO, Double> colValor;
    @FXML private TableColumn<DespesaDTO, String> colDescricao;
    @FXML private TableColumn<DespesaDTO, String> colData;

    private final ApiService api = new ApiService();
    private final ObjectMapper mapper = new ObjectMapper();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("valor"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        colData.setCellValueFactory(new PropertyValueFactory<>("data"));

        loadDespesas();
    }

    @FXML
    public void onRefresh() {
        loadDespesas();
    }

    private void loadDespesas() {
        try {
            Long userId = 1L;

            String response = api.get("/despesas/user/" + userId);

            // 🔴 A API devolveu erro (texto simples)
            if (response == null || response.isBlank()) {
                showError("Resposta vazia da API");
                return;
            }

            if (response.startsWith("ERROR")) {
                showError("Erro da API:\n" + response);
                return;
            }

            // ✅ Agora sim, sabemos que é JSON válido
            List<DespesaDTO> despesas =
                    mapper.readValue(response, new TypeReference<List<DespesaDTO>>() {});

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

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


}
