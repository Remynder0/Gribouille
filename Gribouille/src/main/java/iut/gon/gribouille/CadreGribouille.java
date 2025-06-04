package iut.gon.gribouille;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.modele.Dessin;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;

import java.net.URL;
import java.util.ResourceBundle;


public class CadreGribouille implements Initializable {

    @FXML
    private Label labelX;

    @FXML
    private Label labelY;

    @FXML
    private Canvas dessin;

    @FXML
    private Pane mainPane;

    private Controleur controleur;
    private Dessin dessinMemoire;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        controleur = new Controleur();

        // Liaison des propriétés
        labelX.textProperty().bind(controleur.precX.asString("%.1f")); // Mise à jour dynamique du label X
        labelY.textProperty().bind(controleur.precY.asString("%.1f")); // Mise à jour dynamique du label Y


        // Gérer le redimensionnement du canvas
        dessin.widthProperty().bind(mainPane.widthProperty());
        dessin.heightProperty().bind(mainPane.heightProperty());
        dessin.widthProperty().addListener((observable, oldValue, newValue) -> redessiner());
        dessin.heightProperty().addListener((observable, oldValue, newValue) -> redessiner());

    }

    public void setDessin(Dessin dessinMemoire) {
        this.dessinMemoire = dessinMemoire;
    }


    @FXML
    public void onMousePressed(MouseEvent event) {
        controleur.precX.set(event.getX());
        controleur.precY.set(event.getY());

        controleur.figureCourante = new iut.gon.gribouille.modele.Trace(
                controleur.epaisseur.get(), // Épaisseur
                Paint.valueOf(controleur.couleur.get().toString()).toString(), // Couleur
                controleur.precX.get(),
                controleur.precY.get()
        );

        controleur.dessin.addFigure(controleur.figureCourante);
    }


    @FXML
    public void onMouseDragged(MouseEvent event) {
        double currentX = event.getX();
        double currentY = event.getY();

        // Dessiner sur le Canvas
        GraphicsContext gc = dessin.getGraphicsContext2D();
        gc.setStroke(Paint.valueOf(controleur.couleur.get().toString()));
        gc.setLineWidth(controleur.epaisseur.get());
        gc.strokeLine(controleur.precX.get(), controleur.precY.get(), currentX, currentY);


        // Ajouter le point à la figure courante
        if (controleur.figureCourante instanceof iut.gon.gribouille.modele.Trace trace) {
            trace.addPoint(currentX, currentY);
        }



        // Mettre à jour les coordonnées
        controleur.precX.set(currentX);
        controleur.precY.set(currentY);


    }

    @FXML
    public void onMouseMoved(MouseEvent event) {
        controleur.precX.set(event.getX());
        controleur.precY.set(event.getY());
    }




        private void redessiner() {
            // Nettoyer le Canvas
            GraphicsContext gc = dessin.getGraphicsContext2D();
            gc.clearRect(0, 0, dessin.getWidth(), dessin.getHeight());

            for (var figure : controleur.dessin.getFigures()) {
                gc.setLineWidth(figure.getEpaisseur());
                gc.setStroke(Paint.valueOf(figure.getCouleur()));
                for (int i = 1; i < figure.getPoints().size(); i++) {
                    var p1 = figure.getPoints().get(i - 1);
                    var p2 = figure.getPoints().get(i);
                    gc.strokeLine(p1.getX(), p1.getY(), p2.getX(), p2.getY());
                }
            }
        }


    }