
package ecole;

public class Etudiant extends Personne {

    private String matricule;
    private double[] notes;
    private int nbNotes;

    // Constructeur
    public Etudiant(String nom, String prenom,
                    String email, String matricule) {

        super(nom, prenom, email);

        this.matricule = matricule;
        this.notes = new double[10];
        this.nbNotes = 0;
    }

    // Ajouter une note
    public void ajouterNote(double note) {

        if (note >= 0 && note <= 20 && nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;
        }
    }

    // Calculer la moyenne
    public double calculerMoyenne() {

        if (nbNotes == 0) {
            return 0;
        }

        double somme = 0;

        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }

        return somme / nbNotes;
    }

    // Redefinition de getRole
    @Override
    public String getRole() {
        return "Etudiant";
    }

    // Redefinition de afficherInfos
    @Override
    public void afficherInfos() {

        super.afficherInfos();

        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne : " + calculerMoyenne());
    }
}

