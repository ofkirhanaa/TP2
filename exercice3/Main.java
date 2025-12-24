package exercice3;

public class Main {

    public static void main(String[] args) {

        Forme[] formes = new Forme[2];
        formes[0] = new Cercle(5);
        formes[1] = new Rectangle(4, 6);

        for (Forme f : formes) {
            f.afficherType();
            System.out.println("Aire = " + f.calculerAire());
        }
    }
}
