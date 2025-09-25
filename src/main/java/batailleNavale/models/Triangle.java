package batailleNavale.models;

public class Triangle extends Forme {
    private double a, b, c;

    public Triangle()
    {}

    public Triangle(double a, double b, double c) {
        this.setA(a);
        this.setB(b);
        this.setC(c);
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public void setA(double a) {
        if (a <= 0) {
            throw new IllegalArgumentException("La longueur d'un côté doit être positive.");
        }
        this.a = a;
        inegaliteTriangulaire();
    }

    public void setB(double b) {
        if (b <= 0) {
            throw new IllegalArgumentException("La longueur d'un côté doit être positive.");
        }
        this.b = b;
        inegaliteTriangulaire();
    }

    public void setC(double c) {
        if (c <= 0) {
            throw new IllegalArgumentException("La longueur d'un côté doit être positive.");
        }
        this.c = c;
        inegaliteTriangulaire();
    }

    public void inegaliteTriangulaire(){
        if (a > 0 && b > 0 && c > 0){
            if (a + b < c || a + c < b || b + c < a) {
                throw new IllegalArgumentException("Les côtés ne respectent pas l'inégalité triangulaire.");
            }
        }
    }

    @Override
    public double SurfaceForme() {
        double Surface = (a + b + c) / 2;
        return Math.sqrt(Surface * (Surface - a) * (Surface - b) * (Surface - c));
    }

    @Override
    public double PerimetreForme() {
        return a + b + c;
    }

    @Override
    public void afficher() {
        System.out.println("Triangle avec côtés " + a + ", " + b + ", " + c);
        System.out.println("Surface = " + SurfaceForme());
        System.out.println("Périmètre = " + PerimetreForme());
        System.out.println("-------------------");
    }
}