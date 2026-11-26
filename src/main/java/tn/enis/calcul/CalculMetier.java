package tn.enis.calcul;

public class CalculMetier {

    public int addition(int a, int b) {
        return a + b;
    }

    public int somme(int a, int b) {
        return a + b;
    }

    public int produit(int a, int b) {
        return a * b;
    }

    public int soustraction(int a, int b) {
        return a - b;
    }

    public double division(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zero");
        }
        return (double) a / b;
    }
}
