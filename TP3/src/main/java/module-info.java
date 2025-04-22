module iut.gon.tp3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens iut.gon.tp3 to javafx.fxml;
    exports iut.gon.tp3;
}