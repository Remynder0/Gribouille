package iut.gon.gribouille.controleurs;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;

import java.net.URL;
import java.util.ResourceBundle;

public class MenuControleur implements Initializable {
    private Controleur controleur;

    @FXML
    public RadioMenuItem crayonMenu;
    @FXML
    public RadioMenuItem etoileMenu;
    @FXML
    public ToggleGroup outilsGroup;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        outilsGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == crayonMenu) {
                if (controleur != null) controleur.onCrayon();
            } else if (newToggle == etoileMenu) {
                if (controleur != null) controleur.onEtoile();
            }
        });
    }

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