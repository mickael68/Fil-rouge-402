package batailleNavale.models;

public class Cercle extends Forme {

    private double rayon;

    public Cercle() {}

    public Cercle(double rayon) {
        this.setRayon(rayon);
    }

    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public double SurfaceForme() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public double PerimetreForme() {
        return 2 * Math.PI * rayon;
    }

    @Override
    public void afficher() {
        System.out.println("Cercle de rayon = " + rayon);
    }
}
