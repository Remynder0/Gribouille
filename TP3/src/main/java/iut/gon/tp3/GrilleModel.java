package iut.gon.tp3;

public class GrilleModel {

    private String[][] tab = new String[3][3];

    public GrilleModel() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tab[i][j] = String.format("T%d%d", i, j);
            }
        }
    }

    public void setCase(int lg, int col, String string) {
        tab[lg][col] = string;
    }

    public String getCase(int lg, int col) {
        return tab[lg][col];
    }
}