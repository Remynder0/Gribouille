package iut.gon.tp3;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;

public class GrilleModel {

    private SimpleStringProperty[][] tab = new SimpleStringProperty[3][3];

    public GrilleModel() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] =  new SimpleStringProperty("T"+i+j); //("T%d%d", i, j);
            }
        }
    }

    public void setCase(int lg, int col, String string) {
        tab[lg][col].set(string);
    }

    public ObservableValue<? extends String> getCase(int lg, int col) {
        return tab[lg][col];
    }

}