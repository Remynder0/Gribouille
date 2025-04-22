package iut.gon.tp3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        GrilleModel model = new GrilleModel();
        GrilleController controller = new GrilleController(model);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        fxmlLoader.setController(controller);
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);

        stage.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            System.out.println(event.getText());
            switch (event.getText()) {
                case "1" : model.setCase(2,0, "Touche"); break;// en bas à gauche
                case "2" : model.setCase(2,1, "Touche"); break;// en bas au milieu
                case "3" : model.setCase(2,2, "Touche"); break;// en bas à droite
                case "4" : model.setCase(1,0, "Touche"); break;// au milieu à gauche
                case "5" : model.setCase(1,1, "Touche"); break;// au milieu au milieu
                case "6" : model.setCase(1,2, "Touche"); break;// au milieu à droite
                case "7" : model.setCase(0,0, "Touche"); break;// en haut à gauche
                case "8" : model.setCase(0,1, "Touche"); break;// en haut au milieu
                case "9" : model.setCase(0,2, "Touche"); break;// en haut à droite
            }
        });
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}