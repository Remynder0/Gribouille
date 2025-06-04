package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class StatutControleur {
    @FXML
    public Label labelX;

    @FXML
    public Label labelY;

    @FXML
    public Label labelEpaisseur;
    @FXML
    public Label labelCouleur;

    private Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;

        // Liaison aux propriétés du contrôleur principal
        labelX.textProperty().bind(controleur.precX.asString());
        labelY.textProperty().bind(controleur.precY.asString());
        labelEpaisseur.textProperty().bind(controleur.epaisseur.asString());
        labelCouleur.textProperty().bind(controleur.couleur.asString());
    }
}