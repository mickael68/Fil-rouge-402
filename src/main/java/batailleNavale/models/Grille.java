package batailleNavale.models;

import java.util.ArrayList;
import java.util.List;

public class Grille {
    private String joueur;
    private List<Forme> formes;

    public Grille() {
        this.formes = new ArrayList<>();
    }

    public Grille(String joueur) {
        this.joueur = joueur;
        this.formes = new ArrayList<>();
    }

    public String getJoueur() {
        return joueur;
    }

    public void setJoueur(String joueur) {
        this.joueur = joueur;
    }

    public void ajouterForme(Forme f) {
        formes.add(f);
    }

    public double aireTotal() {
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
        System.out.println("Aire totale : " + aireTotal());
        System.out.println("Périmètre total : " + perimetreTotal());
        System.out.println("=============================\n");
    }

    public List<Forme> getFormes() {
        return formes;
    }
}
