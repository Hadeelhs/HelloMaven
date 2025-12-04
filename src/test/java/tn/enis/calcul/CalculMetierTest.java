package tn.enis.calcul;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class CalculMetierTest {
    
    private CalculMetier metier;
    
    @BeforeEach
    public void setUp() {
        metier = new CalculMetier();
    }
    
    @Test
    public void testSomme() {
        assertEquals(15.0, metier.somme(10.0, 5.0), 0.001);
        assertEquals(-5.0, metier.somme(-10.0, 5.0), 0.001);
        assertEquals(0.0, metier.somme(0.0, 0.0), 0.001);
    }
    
    @Test
    public void testProduit() {
        assertEquals(50.0, metier.produit(10.0, 5.0), 0.001);
        assertEquals(-50.0, metier.produit(-10.0, 5.0), 0.001);
        assertEquals(0.0, metier.produit(10.0, 0.0), 0.001);
    }
}