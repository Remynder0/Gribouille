package iut.gon.gribouille;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

import javafx.application.Application;

public class StartGribouille extends Application {
    private CadreGribouille controller;
    ;


    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("CadreGribouille.fxml"));
        controller = fxmlLoader.getController();

        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Cadre Gribouille");
        stage.setScene(scene);
        stage.show();

        // Récup du Canvas et ajout EventHandler
        Canvas dessin = controller.dessin;
        if (dessin != null) {
            dessin.setOnMousePressed(controller::handleMousePressed);
            dessin.setOnMouseDragged(event -> controller.handleMouseDragged(event, dessin));
        }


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
