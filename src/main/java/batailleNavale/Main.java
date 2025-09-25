package batailleNavale;

import batailleNavale.models.*;

public class Main {
    public static void main(String[] args) {
        Grille joueur1 = new Grille("Joueur 1");
        Grille joueur2 = new Grille("Joueur 2");

        joueur1.ajouterForme(new Cercle(5));
        joueur1.ajouterForme(new Croix(1,1));
        joueur1.ajouterForme(new Rectangle(1,1));
        joueur1.ajouterForme(new Triangle(1,1,1));

        joueur2.ajouterForme(new Cercle(5));
        joueur2.ajouterForme(new Croix(1,1));
        joueur2.ajouterForme(new Rectangle(1,1));
        joueur2.ajouterForme(new Triangle(1,1,1));

        joueur1.afficher();
        joueur2.afficher();
    }
}
