package exercice3;

public class Cercle extends Forme {

    private double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    public double getRayon() {
        return rayon;
    }

  
    public double calculerAire() {
        return Math.PI * rayon * rayon;
    }

    public void afficherType() {
        System.out.println("Cercle");
    }
}
