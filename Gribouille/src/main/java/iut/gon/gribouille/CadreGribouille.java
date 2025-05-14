package iut.gon.gribouille;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.ResourceBundle;


public class CadreGribouille implements Initializable {

    @FXML
    private Rectangle blueRectangle;

    @FXML
    private ColorPicker colorPicker;

    @FXML
    private HBox coordX;

    @FXML
    private HBox coordY;

    @FXML
    private Rectangle cyanRectangle;

    @FXML
    private HBox epaisseur;

    @FXML
    private ToggleGroup epaisseurGroup;

    @FXML
    private ToggleGroup epaisseurGroup1;

    @FXML
    private ToggleGroup epaisseurGroup2;

    @FXML
    private ToggleGroup epaisseurGroup3;

    @FXML
    private ToggleGroup epaisseurGroup4;

    @FXML
    private ToggleGroup epaisseurGroup5;

    @FXML
    private ToggleGroup epaisseurGroup6;

    @FXML
    private Rectangle greenRectangle;

    @FXML
    private Label labelEpaisseur;

    @FXML
    private Label labelX;

    @FXML
    private Label labelY;

    @FXML
    private ToggleGroup outilsGroup;

    @FXML
    private Rectangle pinkRectangle;

    @FXML
    private Rectangle redRectangle;

    @FXML
    private VBox toolsBox;

    @FXML
    private Rectangle yellowRectangle;

    @FXML
    Canvas dessin;

    @FXML
    private Pane mainPane;

    private double prevX;
    private double prevY;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation des coordonnées
        dessin.widthProperty().bind(mainPane.widthProperty());
        dessin.heightProperty().bind(mainPane.heightProperty());
    }



    @FXML
    public void onMousePressed(MouseEvent event) {
        prevX = event.getX();
        prevY = event.getY();
        System.out.println("prevX = " + prevX + ", prevY = " + prevY);
    }

    @FXML
    public void onMouseDragged(MouseEvent event) {
        double currentX = event.getX();
        double currentY = event.getY();

        // Dessiner
        dessin.getGraphicsContext2D().strokeLine(prevX, prevY, currentX, currentY);

        // Mettre à jour les coordonnées
        prevX = currentX;
        prevY = currentY;
    }
}