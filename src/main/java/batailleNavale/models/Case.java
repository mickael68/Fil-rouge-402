package batailleNavale.models;

import java.util.ArrayList;
import java.util.List;

public class Case {
    private String joueur;
    private List<Forme> formes;

    public Case(String joueur) {
        this.joueur = joueur;
        this.formes = new ArrayList<>();
    }

    public void ajouterForme(Forme f) {
        formes.add(f);
    }

    public double aireTotale() {
        double result = 0;
        for (Forme f : formes) {
            result += f.SurfaceForme();
        }
        return result;
    }

    public double perimetreTotal() {
        double result = 0;
        for (Forme f : formes) {
            result += f.PerimetreForme();
        }
        return result;
    }

    public void afficher() {
        System.out.println("=== Grille : " + joueur + " ===");
        for (Forme f : formes) {
            f.afficher();
        }
        System.out.println("Aire totale : " + aireTotale());
        System.out.println("Périmètre total : " + perimetreTotal());
        System.out.println("=============================\n");
    }
}
