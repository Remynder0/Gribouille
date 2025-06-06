package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

public class GribouilleControleur implements Initializable {
    @FXML
    public MenuControleur menusController;

    @FXML
    public StatutControleur statutController;

    @FXML
    public CouleursControleur couleursController;

    @FXML
    public DessinControleur dessinController;

    private Controleur controleur;



    public void setControleur(Controleur controleur) {
        this.controleur = controleur;

        menusController.setControleur(controleur);
        statutController.setControleur(controleur);
        couleursController.setControleur(controleur);
        dessinController.setControleur(controleur);
        controleur.setDessinController(dessinController);

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // initialisation via setControleur
    }
}