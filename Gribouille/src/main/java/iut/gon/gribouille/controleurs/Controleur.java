package iut.gon.gribouille.controleurs;

import iut.gon.gribouille.modele.Dessin;
import iut.gon.gribouille.modele.Figure;
import iut.gon.gribouille.outils.Outil;
import iut.gon.gribouille.outils.OutilCrayon;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import iut.gon.gribouille.outils.OutilEtoile;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class Controleur {
    public final Dessin dessin;
    public final SimpleDoubleProperty precX;
    public final SimpleDoubleProperty precY;
    public final SimpleObjectProperty<Color> couleur;
    public final SimpleIntegerProperty epaisseur;
    public Figure figureCourante;
    public Outil outil;
    private Stage primaryStage;



    public Controleur( Stage stage) {
        this.dessin = new Dessin();
        this.precX = new SimpleDoubleProperty(0);
        this.precY = new SimpleDoubleProperty(0);
        this.couleur = new SimpleObjectProperty<>(Color.BLACK);
        this.epaisseur = new SimpleIntegerProperty(1);
        this.figureCourante = null;
        this.outil = new OutilCrayon(this);
        this.primaryStage = stage;

    }


    public void onMousePressed(MouseEvent event, DessinControleur vue) {
        precX.set(event.getX());
        precY.set(event.getY());
        outil.onMousePressed(event, vue);
    }

    public void onMouseDragged(MouseEvent event, DessinControleur vue) {
        outil.onMouseDragged(event, vue);
    }

    public void onMouseMoved(MouseEvent event, DessinControleur vue) {
        precX.set(event.getX());
        precY.set(event.getY());
    }

    public boolean onQuitter() {
        return iut.gon.gribouille.Dialogues.confirmation();
    }

    public void onKeyPressed(String key) {
        switch (key) {
            // couleurs
            case "r": changeCouleur("red"); break;
            case "b": changeCouleur("blue"); break;
            case "g": changeCouleur("green"); break;

            // outils
            case "c": changeOutil(new OutilCrayon(this)); break;
            case "e": changeOutil(new OutilEtoile(this)); break;

            // épaisseur
            default:
                if (key.matches("\\d")) {
                    changeEpaisseur(Integer.parseInt(key));
                }
                break;
        }
    }

    public void onCrayon() {
        this.outil = new OutilCrayon(this);
        if (statutController != null) {
            statutController.setOutilLabel("Crayon");
        }
    }

    public void onEtoile() {
        this.outil = new OutilEtoile(this);
        if (statutController != null) {
            statutController.setOutilLabel("Étoile");
        }
    }

    public int getEpaisseurCourante() {
        return this.epaisseur.get();
    }


    public void changeCouleur(String couleur) {
        this.couleur.set(Color.web(couleur));
        if (figureCourante != null) {
            dessin.addFigure(figureCourante);
            figureCourante = figureCourante.changeCouleur(couleur);
        }
        if (dessinController != null) {
            dessinController.redessine();
        }
    }

    public void changeEpaisseur(int epaisseur) {
        this.epaisseur.set(epaisseur);
        if (figureCourante != null) {
            dessin.addFigure(figureCourante);
            figureCourante = figureCourante.changeEpaisseur(epaisseur);
        }
        if (dessinController != null) {
            dessinController.redessine();
        }
    }

    public void changeOutil(Outil nouvelOutil) {
        this.outil = nouvelOutil;

        if (figureCourante != null) {
            dessin.addFigure(figureCourante);
            figureCourante = null;
        }

        // Mettez à jour l'UI
        if (statutController != null) {
            String outilLabel = (nouvelOutil instanceof OutilCrayon) ? "Crayon"
                    : (nouvelOutil instanceof OutilEtoile) ? "Étoile"
                    : "Outil inconnu";
            statutController.setOutilLabel(outilLabel);
        }
    }

    public void sauvegarde() {
        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Sauvegarder le dessin");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Fichier Gribouille", "*.gribouille"),
                new FileChooser.ExtensionFilter("Tous les fichiers", "*.*")
        );

        File fichierChoisi = fileChooser.showSaveDialog(primaryStage);
        if (fichierChoisi != null) {
            if (!fichierChoisi.getName().endsWith(".gribouille")) {
                fichierChoisi = new File(fichierChoisi.getAbsolutePath() + ".gribouille");
            }

            dessin.sauveSous(fichierChoisi.getAbsolutePath());
            dessin.setNomDuFichier(fichierChoisi.getName());
        }
    }

    public void charge() {
        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Charger un dessin");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Fichier Gribouille", "*.gribouille"),
                new FileChooser.ExtensionFilter("Tous les fichiers", "*.*")
        );

        File fichierChoisi = fileChooser.showOpenDialog(primaryStage);
        if (fichierChoisi != null) {
            try {
                dessin.charge(fichierChoisi.getAbsolutePath());

                if (dessinController != null) {
                    dessinController.efface();
                    dessinController.redessine();
                }

                dessin.setNomDuFichier(fichierChoisi.getName());
            } catch (IllegalArgumentException e) {
                System.err.println("Erreur lors du chargement : " + e.getMessage());
            }
        }
    }


    public DessinControleur dessinController;
    public void setDessinController(DessinControleur dessinController) { this.dessinController = dessinController; }

    private StatutControleur statutController;
    public void setStatutController(StatutControleur statutController) {
        this.statutController = statutController;
    }
}