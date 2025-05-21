package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;

public class ControleurDemineur implements Initializable {
    @FXML
    private TextField nb_inconnues;
    @FXML
    private TextField nb_marques;
    @FXML
    private ToggleGroup difficulte;
    @FXML
    private GridPane grille;

    private ModeleDemineur modele;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // init du modèle de démineur
        modele = new ModeleDemineur(10, 10, 20);

        nb_inconnues.textProperty().bind(modele.nbInconnuesProperty().asString());
        nb_marques.textProperty().bind(modele.nbMarquesProperty().asString());

        difficulte.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if(newToggle != null) {
                String userData = (String) newToggle.getUserData();
                initGrille(userData);
            }
        });
        if(difficulte.getSelectedToggle() != null) {
            String userData = (String) difficulte.getSelectedToggle().getUserData();
            initGrille(userData);
        }
    }

    private void initGrille(String userData) {
        System.out.println("Niveau: " + userData);

        grille.getColumnConstraints().clear();
        grille.getRowConstraints().clear();

        // Découpe en trois entiers : colonnes, lignes et mines
        int[] params = ModeleDemineur.parseUserData(userData);
        int nbColonnes = params[0];
        int nbLignes = params[1];
        int nbMines = params[2];


    }

}
