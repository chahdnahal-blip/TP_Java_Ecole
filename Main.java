
package ecole;

public class Main {

    public static void main(String[] args) {

        // Creation de 2 etudiants
        Etudiant e1 = new Etudiant(
            "Ali", "Ben Salah",
            "ali@gmail.com", "E001"
        );

        Etudiant e2 = new Etudiant(
            "Sara", "Ahmed",
            "sara@gmail.com", "E002"
        );

        // Ajouter les notes
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(13);

        e2.ajouterNote(12);
        e2.ajouterNote(14);
        e2.ajouterNote(16);

        // Creation de 2 enseignants
        Enseignant ens1 = new Enseignant(
            "Mohamed", "Ali",
            "mohamed@gmail.com", "Java", 20
        );

        Enseignant ens2 = new Enseignant(
            "Amira", "Sami",
            "amira@gmail.com", "Python", 18
        );

        // Tableau Personne
        Personne[] Personnes = {
            e1, e2, ens1, ens2
        };

        // Parcours du tableau
        for (int i = 0; i < Personnes.length; i++) {

            System.out.println("-------------------");

            Personnes[i].afficherInfos();
        }
     // Creation du cours
        Cours cours = new Cours("Java POO", ens1);

        // Inscription des etudiants
        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);

        // Afficher le meilleur etudiant
        cours.afficherMeilleurEtudiant();
    }
}

