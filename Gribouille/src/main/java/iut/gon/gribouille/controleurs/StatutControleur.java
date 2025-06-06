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

    @FXML
    public Label labelOutil;

    private Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;

        // Liaison aux propriétés du contrôleur principal
        labelX.textProperty().bind(controleur.precX.asString("%.2f"));
        labelY.textProperty().bind(controleur.precY.asString("%.2f"));
        labelEpaisseur.textProperty().bind(controleur.epaisseur.asString());
        labelCouleur.textProperty().bind(controleur.couleur.asString());
    }

    public void setOutilLabel(String nom) {
        if (labelOutil != null) {
            labelOutil.setText("Outil : " + nom);
        }

    }
}