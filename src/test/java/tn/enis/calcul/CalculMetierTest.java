package tn.enis.calcul;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculMetierTest {
    private final CalculMetier cm = new CalculMetier();

    @Test
    void addition() { assertEquals(15, cm.addition(5, 10)); }

    @Test
    void somme() { assertEquals(15, cm.somme(5, 10)); }

    @Test
    void produit() { assertEquals(50, cm.produit(5, 10)); }

    @Test
    void soustraction() { assertEquals(-5, cm.soustraction(5, 10)); }

    @Test
    void division() { assertEquals(0.5, cm.division(5, 10)); }
}
