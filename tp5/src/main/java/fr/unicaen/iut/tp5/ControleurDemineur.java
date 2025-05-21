package fr.unicaen.iut.tp5;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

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

    //backgrounds pour chaque statut
    private final Background bgInconnu = new Background(
            new BackgroundFill(Color.AQUA, new CornerRadii(6), Insets.EMPTY));
    private final Background bgLibre = new Background(
            new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY));
    private final Background bgEchec = new Background(
            new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY));
    private final Background bgMarquee = new Background(
            new BackgroundFill(Color.LEMONCHIFFON, CornerRadii.EMPTY, Insets.EMPTY));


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


        // Réinitialisation du modèle
        modele.setTaille(nbLignes, nbColonnes, nbMines);
        grille.getChildren().clear();

        for (int ligne = 0; ligne < nbLignes; ligne++) {
            for (int col = 0; col < nbColonnes; col++) {
                final int r = ligne;
                final int c = col;
                Label cell = new Label();
                cell.setPrefSize(31, 31);
                cell.setAlignment(Pos.CENTER);
                cell.setBackground(bgInconnu);
                // Lie le texte de la case au texte du modèle
                cell.textProperty().bind(modele.texteProperty(r, c));

                //Handler
                cell.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        modele.revele(r, c);
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        modele.marque(r, c);
                    }
                    // Mise à jour du fond
                    if (modele.estRevelee(r, c)) {
                        if ("X".equals(modele.getText(r, c))) {
                            cell.setBackground(bgEchec);
                        } else {
                            cell.setBackground(bgLibre);
                        }
                    } else if (modele.estMarquee(r, c)) {
                        cell.setBackground(bgMarquee);
                    } else {
                        cell.setBackground(bgInconnu);
                    }
                });
                grille.add(cell, c, r);
            }
        }

    }
    public void quitter(ActionEvent event) {
        Platform.exit();
    }

}
