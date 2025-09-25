package batailleNavale.models;

public class Rectangle extends Forme {
    private double longueur, largeur;

    public Rectangle(){}

    public Rectangle(double longueur, double largeur) {
        this.setLongueur(longueur);
        this.setLargeur(largeur);
    }

    public double getLongueur() {
        return longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLongueur(double longueur) {
        if (longueur <= 0) {
            throw new IllegalArgumentException("La longueur doit être positive.");
        }
        this.longueur = longueur;
    }

    public void setLargeur(double largeur) {
        if (largeur <= 0) {
            throw new IllegalArgumentException("La largeur doit être positive.");
        }
        this.largeur = largeur;
    }

    @Override
    public double SurfaceForme() {
        return longueur * largeur;
    }

    @Override
    public double PerimetreForme() {
        return (longueur + largeur) * 2;
    }

    @Override
    public void afficher() {
        System.out.println("Rectangle = " + longueur + " x " + largeur);
        System.out.println("Surface = " + SurfaceForme());
        System.out.println("Périmètre = " + PerimetreForme());
        System.out.println("-------------------");
    }
}
