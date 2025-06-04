package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class Controleur {
    public final Dessin dessin;
    public final SimpleDoubleProperty precX;
    public final SimpleDoubleProperty precY;
    public final SimpleObjectProperty<Color> couleur;
    public final SimpleIntegerProperty epaisseur;
    public Figure figureCourante;

    public Controleur() {
        this.dessin = new Dessin();
        this.precX = new SimpleDoubleProperty(0);
        this.precY = new SimpleDoubleProperty(0);
        this.couleur = new SimpleObjectProperty<>(Color.BLACK);
        this.epaisseur = new SimpleIntegerProperty(1);
        this.figureCourante = null;
    }


    public void onMousePressed(MouseEvent event, DessinControleur vue) {
        precX.set(event.getX());
        precY.set(event.getY());
        figureCourante = new Trace(epaisseur.get(), Paint.valueOf(couleur.get().toString()).toString(), precX.get(), precY.get());
        dessin.addFigure(figureCourante);
    }

    public void onMouseDragged(MouseEvent event, DessinControleur vue) {
        double currentX = event.getX();
        double currentY = event.getY();

        vue.trace(precX.get(), precY.get(), currentX, currentY);

        // Ajouter le point à la figure courante
        if (figureCourante instanceof Trace trace) {
            trace.addPoint(currentX, currentY);
        }

        precX.set(currentX);
        precY.set(currentY);
    }

    public void onMouseMoved(MouseEvent event, DessinControleur vue) {
        precX.set(event.getX());
        precY.set(event.getY());
    }

    public void dessine(DessinControleur vue) {
        vue.efface();
        for (var figure : dessin.getFigures()) {
            vue.dessineFigure(figure);
        }
    }

    public boolean onQuitter() {
        return iut.gon.gribouille.Dialogues.confirmation();
    }
}