package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Trace;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;

public class DessinControleur {
    @FXML
    public Canvas dessin;

    private Controleur controleur;

    private Dessin dessinMemoire;
    private Trace traceCourante;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;

        dessin.widthProperty().addListener((observable, oldValue, newValue) -> redessiner());
        dessin.heightProperty().addListener((observable, oldValue, newValue) -> redessiner());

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