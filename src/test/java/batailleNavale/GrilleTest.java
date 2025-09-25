/*package batailleNavale;

import batailleNavale.models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GrilleTest {
    @BeforeEach
    public void setUp(){
        Grille Grille = new Grille("joueur 1");
    }

    @Test
    public void Given_UneGrilleAvecUnCercle_When_CalculerPerimetreTotal_Then_RetournePerimetreCercle(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Cercle(5.0));
        double perimetreTotal = Grille.perimetreTotal();
        assertEquals(2 * Math.PI * 5, perimetreTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUnCercle_When_CalculerAireTotale_Then_RetourneAireCercle(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Cercle(5.0));
        double aireTotal = Grille.aireTotal();
        assertEquals(Math.PI * 5.0 * 5.0, aireTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUnCercle_When_Afficher_Then_NeLancePasException() {
        Grille grille = new Grille("joueur 1");
        grille.ajouterForme(new Cercle(5.0));
        assertDoesNotThrow(() -> grille.afficher());
    }

    @Test
    public void Given_UneGrilleAvecUnTriangle_When_CalculerPerimetreTotal_Then_RetournePerimetreTriangle(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Triangle(5.0, 5.0, 5.0));
        double perimetreTotal = Grille.perimetreTotal();
        assertEquals(5 + 5 + 5, perimetreTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUnTriangle_When_CalculerAireTotale_Then_RetourneAireTriangle(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Triangle(5.0,  5.0, 5.0));
        double aireTotal = Grille.aireTotal();
        double s = (5.0 + 5.0 + 5.0) / 2.0;
        double expected = Math.sqrt(s * (s - 5.0) * (s - 5.0) * (s - 5.0));
        assertEquals(expected, aireTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUnTriangle_When_Afficher_Then_NeLancePasException() {
        Grille grille = new Grille("joueur 1");
        grille.ajouterForme(new Triangle(5.0,5,5));
        assertDoesNotThrow(() -> grille.afficher());
    }

    @Test
    public void Given_UneGrilleAvecUnRectangle_When_CalculerPerimetreTotal_Then_RetournePerimetreRectangle(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Rectangle(5.0, 5));
        double perimetreTotal = Grille.perimetreTotal();
        assertEquals((5+5)*2, perimetreTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUnRectangle_When_CalculerAireTotale_Then_RetourneAireRectangle(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Rectangle(5.0, 5));
        double aireTotal = Grille.aireTotal();
        assertEquals(5*5, aireTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUnRectangle_When_Afficher_Then_NeLancePasException() {
        Grille grille = new Grille("joueur 1");
        grille.ajouterForme(new Rectangle(5.0,5));
        assertDoesNotThrow(() -> grille.afficher());
    }

    @Test
    public void Given_UneGrilleAvecUneCroix_When_CalculerPerimetreTotal_Then_RetournePerimetreCroix(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Croix(5.0, 5));
        double perimetreTotal = Grille.perimetreTotal();
        assertEquals(2*(5+5)*2, perimetreTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUneCroix_When_CalculerAireTotale_Then_RetourneAireCroix(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Croix(5.0, 5));
        double aireTotal = Grille.aireTotal();
        assertEquals((5*5)*2-(5*5), aireTotal, 0.001);
    }

    @Test
    public void Given_UneGrilleAvecUneCroix_When_Afficher_Then_NeLancePasException() {
        Grille grille = new Grille("joueur 1");
        grille.ajouterForme(new Croix(5.0,5));
        assertDoesNotThrow(() -> grille.afficher());
    }

    @Test
    public void Given_UneGrilleAvecPlusieursForme_When_CalculerAireTotale_Then_RetourneSommeAires(){
        Grille Grille = new Grille("joueur 1");
        Grille.ajouterForme(new Cercle(5));
        Grille.ajouterForme(new Croix(1,1));
        double aireTotal = Grille.aireTotal();
        double aireCercle = Math.PI * 5.0 * 5.0;
        double aireCroix = 1.0;
        double aireAttendue = aireCercle + aireCroix;

        assertEquals(aireAttendue, aireTotal, 0.001);
    }
}*/