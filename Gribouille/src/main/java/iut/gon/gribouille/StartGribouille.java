package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.controleurs.GribouilleControleur;
import iut.gon.gribouille.modele.Dessin;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

import javafx.application.Application;

public class StartGribouille extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        Controleur controleur = new Controleur(stage);

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Gribouille.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        GribouilleControleur gribouille = fxmlLoader.getController();
        gribouille.setControleur(controleur);

        stage.titleProperty().bind(
                Bindings.concat(
                        Bindings.when(controleur.dessin.estModifieProperty())
                                .then("*")
                                .otherwise(""),
                        controleur.dessin.nomDuFichierProperty()
                )
        );

        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(event -> {
            if (!Dialogues.confirmation()) {
                event.consume();
            }
        });

        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            controleur.onKeyPressed(event.getText());
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}
