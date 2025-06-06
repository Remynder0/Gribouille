package iut.gon.gribouille.controleurs;

import javafx.fxml.FXML;
import javafx.scene.control.ColorPicker;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.Node;

public class CouleursControleur {
    @FXML
    public ColorPicker colorPicker;

    private Controleur controleur;
    private Rectangle selectedRectangle = null;

    public void setControleur(Controleur controleur) {
        this.controleur = controleur;
        colorPicker.valueProperty().bindBidirectional(controleur.couleur);
    }

    @FXML
    public void onMouseClicked(MouseEvent event) {
        if (event.getTarget() instanceof Rectangle rect) {
            // Remettre l'ancien rectangle à l'état d'origine
            if (selectedRectangle != null) {
                selectedRectangle.setArcWidth(1);
                selectedRectangle.setArcHeight(1);
                selectedRectangle.setStrokeWidth(1);
            }
            // Appliquer le style sélectionné
            rect.setArcWidth(10);
            rect.setArcHeight(10);
            rect.setStrokeWidth(5);
            selectedRectangle = rect;

            // Appliquer la couleur au contrôleur
            String couleur = ((Paint) rect.getFill()).toString();
            controleur.setCouleur(couleur);
        }
    }
}