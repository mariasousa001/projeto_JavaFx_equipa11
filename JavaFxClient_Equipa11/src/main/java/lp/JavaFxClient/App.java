package lp.JavaFxClient;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/main-view.fxml")
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Gestão de Despesas - API Client");
        stage.setScene(scene);

        // Tamanho da janela (como no modelo do professor)
        stage.setWidth(500);
        stage.setHeight(400);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
