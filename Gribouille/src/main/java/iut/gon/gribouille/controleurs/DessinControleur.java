package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Figure;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Paint;

public class DessinControleur {
    @FXML
    public Canvas dessin;

    @FXML
    public Pane root;

    private Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;

        // Liaison du Canvas à son parent Pane
        root.widthProperty().addListener((obs, oldVal, newVal) -> dessin.setWidth(newVal.doubleValue()));
        root.heightProperty().addListener((obs, oldVal, newVal) -> dessin.setHeight(newVal.doubleValue()));

        // Redessine à chaque redimensionnement du Canvas
        dessin.widthProperty().addListener((obs, oldVal, newVal) -> redessine());
        dessin.heightProperty().addListener((obs, oldVal, newVal) -> redessine());
    }

    public void efface() {
        dessin.getGraphicsContext2D().clearRect(0, 0, dessin.getWidth(), dessin.getHeight());
    }

    public void trace(double x1, double y1, double x2, double y2) {
        var gc = dessin.getGraphicsContext2D();
        gc.strokeLine(x1, y1, x2, y2);
    }

    @FXML
    public void onMousePressed(MouseEvent event) {
        controleur.onMousePressed(event, this);
    }

    @FXML
    public void onMouseDragged(MouseEvent event) {
        controleur.onMouseDragged(event, this);
    }

    @FXML
    public void onMouseMoved(MouseEvent event) {
        controleur.onMouseMoved(event, this);
    }

    public void dessineFigure(Figure figure, int epaisseur, String couleur) {
        var gc = dessin.getGraphicsContext2D();
        setEpaisseur(epaisseur);
        gc.setStroke(Paint.valueOf(couleur));
        var points = figure.getPoints();
        for (int i = 1; i < points.size(); i++) {
            var p1 = points.get(i - 1);
            var p2 = points.get(i);
            gc.strokeLine(p1.getX(), p1.getY(), p2.getX(), p2.getY());
        }
    }

    public void dessineEtoile(iut.gon.gribouille.modele.Etoile etoile, int epaisseur, String couleur) {
        var gc = dessin.getGraphicsContext2D();
        setEpaisseur(epaisseur);
        gc.setStroke(Paint.valueOf(couleur));

        // Obtient tous les points de l'étoile
        var points = etoile.getPoints();
        if (points.size() < 2) return; // Pas assez de points pour dessiner

        // Le centre de l'étoile
        var centerX = etoile.getCentre().getX();
        var centerY = etoile.getCentre().getY();

        for (int i = 0; i < points.size(); i++) {
            var p1 = points.get(i);
            gc.strokeLine(p1.getX(), p1.getY(), centerX, centerY);
            controleur.precX.set(p1.getX());
            controleur.precY.set(p1.getY());
        }
    }

    public void redessine() {
        efface();
        for (var figure : controleur.dessin.getFigures()) {
            if (figure instanceof iut.gon.gribouille.modele.Etoile etoile) {
                dessineEtoile(etoile, etoile.getEpaisseur(), etoile.getCouleur());
            } else {
                dessineFigure(figure, figure.getEpaisseur(), figure.getCouleur());
            }
        }
    }

    public void setEpaisseur(int epaisseur) {
        dessin.getGraphicsContext2D().setLineWidth(epaisseur);
    }

    public void setCouleur(String couleur) {
        dessin.getGraphicsContext2D().setStroke(Paint.valueOf(couleur));
    }
}