package iut.gon.gribouille;

import iut.gon.gribouille.modele.Dessin;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

import javafx.application.Application;

public class StartGribouille extends Application {
    private CadreGribouille controller;


    @Override
    public void start(Stage stage) throws IOException {

        Dessin dessin = new Dessin();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("CadreGribouille.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        CadreGribouille controller = fxmlLoader.getController();
        controller.setDessin(dessin);

        stage.titleProperty().bind(dessin.nomDuFichierProperty());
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
