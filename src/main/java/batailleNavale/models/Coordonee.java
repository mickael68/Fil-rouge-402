/**package src.main.java.src;

public class Coordonee {
    private int colonne;
    private char ligne;

    public  Coordonee(int colonne, char ligne) {
        if (colonne < 0 || colonne > 10) {
            throw new IllegalArgumentException("Argument colonne invalide");
        }
        if (ligne < 'A' || ligne > 'J'){
            throw new IllegalArgumentException("Argument ligne invalide");
        }
        this.colonne = colonne;
        this.ligne = ligne;
    }

    public int getColonne() {
        return colonne;
    }

    public void setColonne(int colonne) {
        this.colonne = colonne;
    }

    public char getLigne() {
        return ligne;
    }

    public void setLigne(String ligne) {
        this.ligne = ligne;
    }

    public String toString() {

        return  ligne + ":" + colonne;
    }
}*/
