package exercice2;

public class Main {
	
	    public static void main(String[] args) {

	        Vehicule voiture = new Voiture("Toyota", "Coro", 2022, 4);
	        Vehicule moto = new Moto("Hanaa", "MT", 2021, 689);

	        voiture.afficherDetails();
	        System.out.println("------------------");
	        moto.afficherDetails();
	    }
	}
