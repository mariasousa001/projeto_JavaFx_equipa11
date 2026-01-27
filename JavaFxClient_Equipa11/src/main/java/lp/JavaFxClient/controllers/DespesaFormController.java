package lp.JavaFxClient.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
// import javafx.stage.Stage; // Já não precisamos disto para fechar
import lp.JavaFxClient.models.CategoriaDTO;
import lp.JavaFxClient.models.DespesaDTO;
import lp.JavaFxClient.models.UserDTO;
import lp.JavaFxClient.services.ApiService;

import java.time.LocalDate;
import java.util.List;

public class DespesaFormController {

    @FXML private TextField txtValor;
    @FXML private TextField txtData;
    @FXML private TextField txtMetodo;
    @FXML private TextField txtCategoriaNome;

    private final ApiService api = new ApiService();

    @FXML
    public void onSave() {
        try {
            double valor = Double.parseDouble(txtValor.getText());
            String dataTexto = txtData.getText();
            String metodo = txtMetodo.getText();
            String nomeCategoria = txtCategoriaNome.getText();

            // 1. Procurar Categoria
            Long idEncontrado = null;
            List<CategoriaDTO> todasCategorias = api.getAllCategorias();
            
            for (CategoriaDTO cat : todasCategorias) {
                if (cat.getNome().equalsIgnoreCase(nomeCategoria)) {
                    idEncontrado = cat.getId();
                    break;
                }
            }

            if (idEncontrado == null) {
                new Alert(Alert.AlertType.WARNING, "A categoria '" + nomeCategoria + "' não existe!").showAndWait();
                return;
            }

            // 2. Criar Despesa
            DespesaDTO novaDespesa = new DespesaDTO();
            novaDespesa.setValor(valor);
            novaDespesa.setData(LocalDate.parse(dataTexto));
            novaDespesa.setDescricao("Sem descrição");
            novaDespesa.setMetodoPagamento(metodo);

            CategoriaDTO catObj = new CategoriaDTO();
            catObj.setId(idEncontrado);
            novaDespesa.setCategoria(catObj);

            UserDTO userObj = new UserDTO();
            userObj.setId(1L);
            novaDespesa.setUtilizador(userObj);

            // 3. Enviar para a API
            api.createDespesa(novaDespesa);

            // 4. Sucesso
            Alert alerta = new Alert(Alert.AlertType.INFORMATION, "Despesa guardada! Pode inserir outra.");
            alerta.showAndWait();
            
            // --- ALTERAÇÃO AQUI ---
            // Removemos o close() para a janela não fechar.
            // ((Stage) txtValor.getScene().getWindow()).close(); 
            
            // Limpamos os campos para facilitar a próxima inserção
            limparCampos();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erro: " + e.getMessage()).showAndWait();
        }
    }

    // Método auxiliar para limpar o formulário
    private void limparCampos() {
        txtValor.clear();
        // txtData.clear(); // Podes comentar se quiseres manter a data
        txtMetodo.clear();
        txtCategoriaNome.clear();
        txtValor.requestFocus(); // Coloca o cursor no valor novamente
    }
}