package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;

public class CouleursControleur {
    @FXML
    public ColorPicker colorPicker;

    private Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;

        // Liaison de la couleur sélectionnée au contrôleur principal
        colorPicker.valueProperty().bindBidirectional(controleur.couleur);
    }
}