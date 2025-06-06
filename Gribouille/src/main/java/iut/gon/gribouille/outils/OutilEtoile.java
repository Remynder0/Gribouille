package iut.gon.gribouille.outils;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.controleurs.DessinControleur;
import iut.gon.gribouille.modele.Etoile;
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
        double x = event.getX();
        double y = event.getY();

        controleur.figureCourante = new Etoile(controleur.epaisseur.get(), controleur.couleur.asString().getValue(), x, y);
        controleur.dessin.addFigure(controleur.figureCourante);
        centerX = x;
        centerY = y;
    }

    @Override
    public void onMouseDragged(MouseEvent event, DessinControleur vue) {
        double x = event.getX();
        double y = event.getY();

        // Efface et redessine l'étoile dynamique
        if (controleur.figureCourante != null) {
            controleur.figureCourante.addPoint(x, y);
        }

        controleur.dessinController.trace(centerX, centerY, x, y);
        controleur.precX.set(x);
        controleur.precY.set(y);

        // appliquer les changements à la vue (couleur, épaisseur, etc.)
        vue.efface();
        vue.redessine();
    }
}