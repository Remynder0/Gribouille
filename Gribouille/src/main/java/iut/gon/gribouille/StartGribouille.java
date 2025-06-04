package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.controleurs.GribouilleControleur;
import iut.gon.gribouille.modele.Dessin;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

import javafx.application.Application;

public class StartGribouille extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        Controleur controleur = new Controleur();

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Gribouille.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        GribouilleControleur gribouille = fxmlLoader.getController();
        gribouille.setControleur(controleur);

        stage.titleProperty().bind(controleur.dessin.nomDuFichierProperty());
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
