package iut.gon.gribouille.outils;

import iut.gon.gribouille.controleurs.Controleur;
import iut.gon.gribouille.controleurs.DessinControleur;
import javafx.scene.input.MouseEvent;

public abstract class Outil {
    protected Controleur controleur;

    public Outil(Controleur controleur) {
        this.controleur = controleur;
    }

    public abstract void onMousePressed(MouseEvent event, DessinControleur vue);
    public abstract void onMouseDragged(MouseEvent event, DessinControleur vue);
}