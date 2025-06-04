package iut.gon.gribouille.outils;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.controleurs.DessinControleur;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;


public class OutilEtoile extends Outil {
    private double centerX, centerY;

    public OutilEtoile(Controleur controleur) {
        super(controleur);
    }

    @Override
    public void onMousePressed(MouseEvent event, DessinControleur vue) {
        centerX = controleur.precX.get();
        centerY = controleur.precY.get();
        controleur.figureCourante = new Trace(
                controleur.epaisseur.get(),
                Paint.valueOf(controleur.couleur.get().toString()).toString(),
                centerX, centerY
        );
        controleur.dessin.addFigure(controleur.figureCourante);
    }

    @Override
    public void onMouseDragged(MouseEvent event, DessinControleur vue) {
        double x = event.getX();
        double y = event.getY();

        // Efface et redessine l'étoile dynamique
        vue.efface();
        controleur.dessine(vue);

        // Ajoute un rayon de l'étoile
        vue.trace(centerX, centerY, x, y);

        if (controleur.figureCourante instanceof Trace trace) {
            trace.addPoint(x, y);
        }

        controleur.precX.set(x);
        controleur.precY.set(y);
    }
}