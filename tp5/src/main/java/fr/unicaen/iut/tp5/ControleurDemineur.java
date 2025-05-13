package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class ControleurDemineur implements Initializable {
    @FXML
    private TextField nb_inconnues;

    @FXML
    private TextField nb_marques;

    @FXML
    private ToggleGroup difficulte;

    private ModeleDemineur modele;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation du modèle de démineur
        modele = new ModeleDemineur(10, 10, 20);

        nb_inconnues.textProperty().bind(modele.nbInconnuesProperty().asString());
        nb_marques.textProperty().bind(modele.nbMarquesProperty().asString());

        difficulte.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if(newToggle != null) {
                String userData = (String) newToggle.getUserData();
                initGrille(userData);
            }
        });
    }

    private void initGrille(String userData) {
        System.out.println("Niveau: " + userData);
    }

}
