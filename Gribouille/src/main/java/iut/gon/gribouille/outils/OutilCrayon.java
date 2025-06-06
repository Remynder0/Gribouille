package iut.gon.gribouille.outils;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.controleurs.DessinControleur;
import iut.gon.gribouille.modele.Trace;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;

public class OutilCrayon extends Outil {
    public OutilCrayon(Controleur controleur) {
        super(controleur);
    }

    @Override
    public void onMousePressed(MouseEvent event, DessinControleur vue) {
        String couleurActuelle = Paint.valueOf(controleur.couleur.get().toString()).toString();
        controleur.figureCourante = new Trace(
                controleur.epaisseur.get(), couleurActuelle,
                controleur.precX.get(), controleur.precY.get()
        );
        controleur.dessin.addFigure(controleur.figureCourante);
    }

    @Override
    public void onMouseDragged(MouseEvent event, DessinControleur vue) {
        double currentX = event.getX();
        double currentY = event.getY();

        vue.trace(controleur.precX.get(), controleur.precY.get(), currentX, currentY);

        if (controleur.figureCourante instanceof Trace trace) {
            trace.addPoint(currentX, currentY);
        }

        controleur.precX.set(currentX);
        controleur.precY.set(currentY);

        // appliquer les changements à la vue (couleur, épaisseur, etc.)
        vue.efface();
        vue.redessine();

    }
}