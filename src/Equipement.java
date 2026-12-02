// Équipement : multiplie les dégâts ET les PV (un seul équipé à la fois)
public class Equipement {
    private final String nom;
    private final double multiplicateur;
    private final int prix_pieces;
    private final int nb_reliques;


    public Equipement(String nom, double multiplicateur, int prix) {
        this.nom = nom;
        this.multiplicateur = multiplicateur;
        this.prix = prix;
        this.nb_reliques = nb_reliques;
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
    public int getNb_reliques() {
        return nb_reliques;
    }
}