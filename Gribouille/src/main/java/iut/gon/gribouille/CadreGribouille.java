package iut.gon.gribouille;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class CadreGribouille extends Application {
    private BorderPane contenu;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("CadreGribouille.fxml"));
        contenu = fxmlLoader.load();
        Scene scene = new Scene(contenu);

        stage.setTitle("Cadre Gribouille");
        stage.setScene(scene);
        stage.show();

        // Interception de la fermeture de la fenêtre
        stage.setOnCloseRequest(event -> {
            if (!Dialogues.confirmation()) {
                event.consume();
            }
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}