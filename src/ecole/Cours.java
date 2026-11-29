
package ecole;

import java.util.ArrayList;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> listeEtudiants;

    // Constructeur
    public Cours(String intitule, Enseignant enseignantResponsable) {

        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.listeEtudiants = new ArrayList<Etudiant>();
    }

    // Ajouter un etudiant
    public void ajouterEtudiant(Etudiant e) {
        listeEtudiants.add(e);
    }

    // Afficher le meilleur etudiant
    public void afficherMeilleurEtudiant() {

        if (listeEtudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit");
            return;
        }

        Etudiant meilleur = listeEtudiants.get(0);

        for (Etudiant e : listeEtudiants) {

            if (e.calculerMoyenne() >
                meilleur.calculerMoyenne()) {

                meilleur = e;
            }
        }

        System.out.println("Cours : " + intitule);

        System.out.println("Enseignant responsable : "
                + enseignantResponsable.getNom());

        System.out.println("Meilleur etudiant : "
                + meilleur.getNom());

        System.out.println("Moyenne : "
                + meilleur.calculerMoyenne());
    }
}

