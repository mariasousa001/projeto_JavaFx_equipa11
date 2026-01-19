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
            Long userId = 1L; // 🔴 user fixo (para já)

            // ✅ ENDPOINT CORRETO
            String json = api.get("/despesas/user/" + userId);

            if (json == null || json.isBlank() || json.startsWith("ERROR")) {
                showError("Resposta inválida da API:\n" + json);
                return;
            }

            List<DespesaDTO> despesas =
                    mapper.readValue(json, new TypeReference<List<DespesaDTO>>() {});

            table.getItems().setAll(despesas);

        } catch (Exception e) {
            showError("Erro ao carregar despesas:\n" + e.getMessage());
        }
    }

    @FXML
    public void onAdd() {
        showInfo("Info", "Abrir despesa-form.fxml (por implementar)");
    }

    @FXML
    public void onDelete() {
        DespesaDTO d = table.getSelectionModel().getSelectedItem();
        if (d == null) {
            showError("Seleciona uma despesa primeiro");
            return;
        }

        api.delete("/despesas/" + d.getId());
        loadDespesas();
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
