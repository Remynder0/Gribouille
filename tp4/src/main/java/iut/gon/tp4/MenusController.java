package iut.gon.tp4;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.MenuBar;
import javafx.application.Platform;

import java.io.IOException;

public class MenusController {

    @FXML
    private MenuBar menus;

    private Scores scores;

    public void setScores(Scores scores) {
        this.scores = scores;
    }

    @FXML
    public void onMenuNouvelle(ActionEvent evt) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("grille.fxml"));

            GrilleController gc = new GrilleController(scores);
            loader.setController(gc);
            Parent root = loader.load();
            menus.getScene().setRoot(root);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void onMenuTable(ActionEvent evt) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("table.fxml"));
            Parent root = loader.load();
            TableController tc = loader.getController();
            tc.setScores(scores);
            menus.getScene().setRoot(root);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void setParams(GrilleModel modele, Scores scores) {
        this.scores = scores;
    }

    @FXML
    public void onMenuQuitter(ActionEvent evt) {
        Platform.exit();
    }
}