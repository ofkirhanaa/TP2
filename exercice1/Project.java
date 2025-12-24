package exercice1;

public class Project {

    private String nomProjet;
    private Developer[] equipe;
    private int nombreDeveloppeurs;

    public Project(String nomProjet) {
        this.nomProjet = nomProjet;
        this.equipe = new Developer[5]; 
        this.nombreDeveloppeurs = 0;
    }


    public void ajouterDeveloppeur(Developer dev) {
        if (nombreDeveloppeurs < equipe.length) {
            equipe[nombreDeveloppeurs] = dev;
            nombreDeveloppeurs++;
        } else {
            System.out.println("Équipe pleine, impossible d'ajouter un développeur.");
        }
    }

    public void afficherEquipe() {
        System.out.println("Projet : " + nomProjet);
        System.out.println("Équipe :");

        for (int i = 0; i < nombreDeveloppeurs; i++) {
            System.out.println("- " + equipe[i].getNom());
        }
    }
}
