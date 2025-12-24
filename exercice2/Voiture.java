package exercice2;


public class Voiture extends Vehicule {
	
    private int nombreDePortes;
    
    public Voiture(String marque, String modele, int annee, int nombreDePortes) {
        super(marque, modele, annee); 
        this.nombreDePortes = nombreDePortes;
    }
    public void afficherDetails() {
        super.afficherDetails();
        System.out.println("Nombre de portes : " + nombreDePortes);
    }
}
