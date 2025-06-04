package iut.gon.gribouille.controleurs;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MenuControleur {
    private Controleur controleur;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
    }

    @FXML
    public void onQuitte(ActionEvent event) {
        if (controleur != null && controleur.onQuitter()) {
            Platform.exit();
        }
    }
}