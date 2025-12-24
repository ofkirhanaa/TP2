package exercice1;

public class Main {

	    public static void main(String[] args) {

	        Developer dev1 = new Developer("Alice");
	        Developer dev2 = new Developer("Bob");
	        Developer dev3 = new Developer("Charlie");
	        Project projet = new Project("Application Java");
	        projet.ajouterDeveloppeur(dev1);
	        projet.ajouterDeveloppeur(dev2);
	        projet.ajouterDeveloppeur(dev3);
	        projet.afficherEquipe();
	    }
	}



