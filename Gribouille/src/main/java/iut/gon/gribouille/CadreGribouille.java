package iut.gon.gribouille;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.modele.Trace;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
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

    private Dessin dessinMemoire;
    private Trace traceCourante;

    private double prevX;
    private double prevY;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation des coordonnées
        dessin.widthProperty().bind(mainPane.widthProperty());
        dessin.heightProperty().bind(mainPane.heightProperty());

        dessin.widthProperty().addListener((observable, oldValue, newValue) -> redessiner());
        dessin.heightProperty().addListener((observable, oldValue, newValue) -> redessiner());

    }

    public void setDessin(Dessin dessinMemoire) {
        this.dessinMemoire = dessinMemoire;
    }


    @FXML
    public void onMousePressed(MouseEvent event) {
        prevX = event.getX();
        prevY = event.getY();

        traceCourante = new Trace(
                1,
                "BLACK",
                prevX, prevY
        );

        dessinMemoire.addFigure(traceCourante);

        System.out.println("prevX = " + prevX + ", prevY = " + prevY);
    }


    @FXML
    public void onMouseDragged(MouseEvent event) {
        double currentX = event.getX();
        double currentY = event.getY();

        GraphicsContext gc = dessin.getGraphicsContext2D();
        gc.setStroke(Paint.valueOf("BLACK"));
        gc.setLineWidth(1);
        gc.strokeLine(prevX, prevY, currentX, currentY);

        // Ajoute le nouveau point à la trace courante
        if (traceCourante != null) {
            traceCourante.addPoint(currentX, currentY);
        }


        // Mettre à jour les coordonnées
        prevX = currentX;
        prevY = currentY;
    }

    private void redessiner() {
        // Nettoyer le Canvas
        GraphicsContext gc = dessin.getGraphicsContext2D();
        gc.clearRect(0, 0, dessin.getWidth(), dessin.getHeight());

        // Redessiner toutes les figures
        for (Figure figure : dessinMemoire.getFigures()) {
            gc.setLineWidth(figure.getEpaisseur());
            gc.setStroke(Paint.valueOf(figure.getCouleur()));
            for (int i = 1; i < figure.getPoints().size(); i++) {
                double x1 = figure.getPoints().get(i - 1).getX();
                double y1 = figure.getPoints().get(i - 1).getY();
                double x2 = figure.getPoints().get(i).getX();
                double y2 = figure.getPoints().get(i).getY();
                gc.strokeLine(x1, y1, x2, y2);
            }
        }
    }

}