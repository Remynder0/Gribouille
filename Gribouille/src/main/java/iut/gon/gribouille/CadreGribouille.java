package iut.gon.gribouille;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class CadreGribouille extends Application {
    private BorderPane contenu;

    private double prevX;
    private double prevY;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("CadreGribouille.fxml"));
        contenu = fxmlLoader.load();
        Scene scene = new Scene(contenu);

        stage.setTitle("Cadre Gribouille");
        stage.setScene(scene);
        stage.show();

        // Récup du Canvas et ajout EventHandler
        Canvas dessin = (Canvas) scene.lookup("Canvas");
        if (dessin != null) {
            dessin.setOnMousePressed(this::handleMousePressed);
            dessin.setOnMouseDragged(event -> handleMouseDragged(event, dessin));

            Pane pane = (Pane) dessin.getParent();
            pane.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> handlePaneMousePressed(event, pane));



        }

        // Interception de la fermeture de la fenêtre
        stage.setOnCloseRequest(event -> {
            if (!Dialogues.confirmation()) {
                event.consume();
            }
        });
    }

    private void handleMousePressed(MouseEvent event) {
        prevX = event.getX();
        prevY = event.getY();
        System.out.println("prevX = " + prevX + ", prevY = " + prevY);
    }

    private void handleMouseDragged(MouseEvent event, Canvas dessin) {
        double currentX = event.getX();
        double currentY = event.getY();

        // Dessiner
        dessin.getGraphicsContext2D().strokeLine(prevX, prevY, currentX, currentY);

        // Mettre à jour les coordonnées
        prevX = currentX;
        prevY = currentY;

    }
    private void handlePaneMousePressed(MouseEvent event, Pane pane) {
        if (event.getButton() == MouseButton.SECONDARY) {
            // cercle de 5 pixels
            Circle cercle = new Circle(event.getX(), event.getY(), 5, Color.BLACK);
            cercle.setMouseTransparent(true);
            pane.getChildren().add(cercle);
            

            event.consume();

        }
    }



    public static void main(String[] args) {
        launch(args);
    }
}