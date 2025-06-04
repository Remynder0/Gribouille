package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import iut.gon.gribouille.outils.Outil;
import iut.gon.gribouille.outils.OutilCrayon;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import iut.gon.gribouille.outils.Outil;
import iut.gon.gribouille.outils.OutilCrayon;
import iut.gon.gribouille.outils.OutilEtoile;

public class Controleur {
    public final Dessin dessin;
    public final SimpleDoubleProperty precX;
    public final SimpleDoubleProperty precY;
    public final SimpleObjectProperty<Color> couleur;
    public final SimpleIntegerProperty epaisseur;
    public Figure figureCourante;
    public Outil outil;


    public Controleur() {
        this.dessin = new Dessin();
        this.precX = new SimpleDoubleProperty(0);
        this.precY = new SimpleDoubleProperty(0);
        this.couleur = new SimpleObjectProperty<>(Color.BLACK);
        this.epaisseur = new SimpleIntegerProperty(1);
        this.figureCourante = null;
        this.outil = new OutilCrayon(this);
    }


    public void onMousePressed(MouseEvent event, DessinControleur vue) {
        precX.set(event.getX());
        precY.set(event.getY());
        outil.onMousePressed(event, vue);
    }

    public void onMouseDragged(MouseEvent event, DessinControleur vue) {
        outil.onMouseDragged(event, vue);
    }

    public void onMouseMoved(MouseEvent event, DessinControleur vue) {
        precX.set(event.getX());
        precY.set(event.getY());
    }

    public void dessine(DessinControleur vue) {
        vue.efface();
        for (var figure : dessin.getFigures()) {
            if (figure instanceof iut.gon.gribouille.modele.Etoile etoile) {
                var gc = vue.dessin.getGraphicsContext2D();
                gc.setLineWidth(etoile.getEpaisseur());
                gc.setStroke(Paint.valueOf(etoile.getCouleur()));
                var centre = etoile.getCentre();
                gc.strokeLine(precX.get(), precY.get(), centre.getX(), centre.getY());
            } else {
                vue.dessineFigure(figure);
            }
        }
    }

    public boolean onQuitter() {
        return iut.gon.gribouille.Dialogues.confirmation();
    }


    public void onCrayon() {
        this.outil = new OutilCrayon(this);
        if (statutController != null) {
            statutController.setOutilLabel("Crayon");
        }
    }

    public void onEtoile() {
        this.outil = new OutilEtoile(this);
        if (statutController != null) {
            statutController.setOutilLabel("Étoile");
        }
    }

    private StatutControleur statutController;
    public void setStatutController(StatutControleur statutController) {
        this.statutController = statutController;
    }
}