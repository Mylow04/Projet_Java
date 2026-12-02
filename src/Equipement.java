// Équipement : multiplie les dégâts ET les PV (un seul équipé à la fois)
public class Equipement {
    private final String nom;
    private final double multiplicateur;
    private final int prix;
    private final int nb_reliques;


    public Equipement(String nom, double multiplicateur, int prix,int nbReliques) {
        this.nom = nom;
        this.multiplicateur = multiplicateur;
        this.prix = prix;
        this.nb_reliques = nbReliques;
    }

    public String getNom() {
        return nom;
    }

    public double getMultiplicateur() {
        return multiplicateur;
    }

    public int getPrix() {
        return prix;
    }

    public int getNbReliques() {
        return nb_reliques;
    }
}
