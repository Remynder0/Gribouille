package iut.gon.tp3;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;


public class GrilleController implements Initializable {
    @FXML
    private GridPane grille;

    private Label[][] labels = new Label[3][3];

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        grille.setStyle("-fx-background-color: seashell");
        for (int lg = 0; lg < 3; lg++) {
            for (int col = 0; col < 3; col++) {
                Label l = new Label(String.format("L%dC%d", lg, col));
                l.setOnMouseClicked(event -> l.setText("Bonjour"));
                l.setAlignment(Pos.CENTER);
                l.setMaxWidth(100);
                l.setMaxHeight(100);
                grille.add(l, col, lg);
                labels[lg][col] = l;
            }
        }
    }
}
