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

    @FXML public ToggleGroup epaisseurGroup;
    @FXML public RadioMenuItem epaisseur1;
    @FXML public RadioMenuItem epaisseur2;
    @FXML public RadioMenuItem epaisseur3;
    @FXML public RadioMenuItem epaisseur4;
    @FXML public RadioMenuItem epaisseur5;
    @FXML public RadioMenuItem epaisseur6;
    @FXML public RadioMenuItem epaisseur7;
    @FXML public RadioMenuItem epaisseur8;
    @FXML public RadioMenuItem epaisseur9;


    @Override
    public void initialize(URL location, ResourceBundle resources) {

        // outilsGroup listener
        outilsGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == crayonMenu) {
                if (controleur != null) controleur.onCrayon();
            } else if (newToggle == etoileMenu) {
                if (controleur != null) controleur.onEtoile();
            }
        });

        // epaisseurGroup listener
        epaisseurGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (controleur != null && newToggle != null) {
                RadioMenuItem selected = (RadioMenuItem) newToggle;
                int value = Integer.parseInt(selected.getText());
                controleur.changeEpaisseur(value);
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

    @FXML
    public void onSauvegarder(ActionEvent event) {
        if (controleur != null) {
            controleur.sauvegarde();
        }
    }

    @FXML
    public void onCharger(ActionEvent event) {
        if (controleur != null) {
            controleur.charge();
        }
    }
}