package iut.gon.tp2;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TP2App extends Application {

  private BorderPane contenu;
  private ListView<String> gauche;
  private ListView<String> droite;
  private Button versGauche;
  private Button versDroite;
  private Button retireTout;
  private Button ajouteTout;

  @Override
  public void start(Stage stage) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(TP2App.class.getResource("Tp2.fxml"));
    contenu = fxmlLoader.load();
    Scene scene = new Scene(contenu);
    extraitIds(scene);

    prepareMenus((MenuBar) scene.lookup("#menus"));
    prepareListe();
    prepareBoutons();
    prepareFermeture(stage);

    stage.setTitle("Gestion de groupe");
    stage.setScene(scene);
    stage.show();
  }

  /** Prépare la fenêtre pour demander confirmation avant fermeture */
  private void prepareFermeture(Stage stage) {
    stage.setOnCloseRequest(event -> {
      //TODO confirmer ou consommer l'événement
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Êtes-vous sûr de vouloir quitter ?");
        ButtonType okButton = new ButtonType("Yes");
        ButtonType cancelButton = new ButtonType("No");
        alert.getButtonTypes().setAll(okButton, cancelButton);
        alert.showAndWait().ifPresent(response -> {
          if (response == okButton) {
            Platform.exit();
          } else {
            event.consume();
          }
        });
    });
  }

  /** Prépare les actions des boutons */
  private void prepareBoutons() {
    ajouteTout.setOnAction(this::onAjouteTout);
    retireTout.setOnAction(this::onRetireTout);
    // TODO actions des deux boutons centraux
    versDroite.setOnAction(event -> {
      int index = gauche.getSelectionModel().getSelectedIndex();
      if (index != -1) {
        droite.getItems().add(gauche.getItems().get(index));
        gauche.getItems().remove(index);

      }
    });
    versGauche.setOnAction(event -> {
      int index = droite.getSelectionModel().getSelectedIndex();
      if (index != -1) {
        gauche.getItems().add(droite.getItems().get(index));
        droite.getItems().remove(index);

      }
    });
  }

  /** Ajoute tous les éléments de gauche dans la liste de droite
   Active le bouton "Retirer tout" et désactive le bouton "Ajouter tout" */
  private void onAjouteTout(ActionEvent actionEvent) {
    droite.getItems().addAll(gauche.getItems());
    gauche.getItems().clear();
    //TODO active/désactive les boutons
    ajouteTout.setDisable(true);
    retireTout.setDisable(false);
  }

  /** Ajoute tous les éléments de droite dans la liste de gauche
   Active le bouton "Ajouter tout" et désactive le bouton "Retirer tout" */
  private void onRetireTout(ActionEvent actionEvent) {
    gauche.getItems().addAll(droite.getItems());
    droite.getItems().clear();
    retireTout.setDisable(true);
    ajouteTout.setDisable(false);
  }

  /** Prépare les menus et leurs événements */
  private void prepareMenus(MenuBar menus) {
    //TODO Remplir la barre de menus
    Menu menu1 = new Menu("_Fichier");
    Menu menu2 = new Menu("_Aide");
    MenuItem item1 = new MenuItem("_Quitter");
    MenuItem item2 = new MenuItem("_A propos");

    item1.addEventHandler(ActionEvent.ACTION, event -> {
        Platform.exit();
    });
    item2.addEventHandler(ActionEvent.ACTION, event -> {
      Alert alert = new Alert(Alert.AlertType.NONE);
      ButtonType close = ButtonType.CLOSE;
      alert.setTitle("Fait par...vous!");
      alert.getButtonTypes().setAll(close);

      alert.show();
    });

    menu1.getItems().addAll(item1);
    menu2.getItems().addAll(item2);

    menus.getMenus().addAll(menu1, menu2);
  }

  /**
   Remplit la liste de gauche avec des valeurs
   Active le bouton "Ajouter tout"
   */
  private void prepareListe() {
    //TODO active le bouton "Ajouter tout"
    List<String> itemsToAdd = Arrays.asList("Item 1", "Item 2", "Item 3", "Item 4");
    gauche.getItems().addAll(itemsToAdd);
    ajouteTout.setDisable(false);
  }

  private void extraitIds(Scene scene) {
    gauche = (ListView<String>) scene.lookup("#gauche");
    droite = (ListView<String>) scene.lookup("#droite");
    versGauche = (Button) scene.lookup("#versGauche");
    versDroite = (Button) scene.lookup("#versDroite");
    retireTout = (Button) scene.lookup("#retireTout");
    ajouteTout = (Button) scene.lookup("#ajouteTout");
  }

  public static void main(String[] args) {
    launch();
  }
}
