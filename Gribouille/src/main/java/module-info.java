module iut.gon.gribouille {
    requires javafx.controls;
    requires javafx.fxml;

    exports iut.gon.gribouille;
    exports iut.gon.gribouille.modele;
    exports iut.gon.gribouille.controleurs;
    opens iut.gon.gribouille.controleurs to javafx.fxml;
}