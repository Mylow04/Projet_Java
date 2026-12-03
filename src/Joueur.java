import java.util.ArrayList;

public class Joueur extends Personnage {
    private Classe classe;
    private int pieces;
    private int reliques;
    private Equipement equipement;   // null = rien d'équipé
    private boolean boostActif;      // USB Killer actif que pendant un tour
    private ArrayList<Item> inventaire = new ArrayList<>();


    public Joueur(String pseudo, Classe classe) {
        super(pseudo, classe.getPv());   // recup de Personnage (nom + pv de la classe)
        this.classe = classe;
        this.pieces = 0;                 // il commence sans argent
        this.reliques = 0;               // sans reliques
        this.equipement = null;          // sans équipement
        this.boostActif = false;         // sans boost
    }

    // Pour les Combats

    // Calcule les dégâts que le joueur inflige à un ennemi
    public int calculerDegats(Attaque attaque, Ennemi cible) {
        double degats = attaque.getDegats();   // dégâts de base de l'attaque

        if (equipement != null) {
            degats = degats * equipement.getMultiplicateur();   // bonus de l'équipement
        }
        if (boostActif) {
            degats = degats * 2;                                // bonus du boost : x2
        }
        if (classe == cible.getClasseForte()) {
            degats = degats * 2;                                // bonus x2 si la classe correspond à celle de l'ennemi
        }
        return (int) degats;   // on renvoie un nb entier (flemme de gerer les virgules)
    }

    // Attaque un ennemi : calcule les dégâts infligés
    public void attaquer(Attaque attaque, Ennemi cible) {
        int degats = calculerDegats(attaque, cible);
        cible.subirDegats(degats);   // méthode héritée de Personnage
        boostActif = false;          // le boost ne dure qu'une attaque donc on le stop
    }

    //pour les items

    // Compte combien de fois l'item est dans l'inventaire
    public int getQuantiteItem(Item item) {
        int quantite = 0;
        for (Item i : inventaire) {   // on parcourt tout l'inventaire
            if (i == item) {
                quantite++;           // +1 à chaque fois qu'on le retrouve
            }
        }
        return quantite;
    }

    // Achète un item : renvoie true si l'achat a marché, false sinon
    public boolean acheterItem(Item item) {
        if (pieces < item.getPrix()) {
            IO.println(Couleur.RED +"Vous n'avez pas asser d'argent !" + Couleur.RESET);
            return false;   // pas assez d'argent
        }
        if ( getQuantiteItem(item) + 1 > item.getQuantiteMax()){
            IO.println(Couleur.ORANGE +"Vous ne pouvez pas avoir plus d'exemplaire de cette item à la fois" + Couleur.RESET);
            return false;  // limite atteinte
        }

        pieces = pieces - item.getPrix();   // paiment
        inventaire.add(item);               // ajoute l'item à l'inventaire
        return true;
    }

    // Utilise un item : renvoie true si ça a marché, false sinon
    public boolean utiliserItem(Item item) {
        if (getQuantiteItem(item) == 0) {
            return false;   // il n'en a pas
        }
        switch (item.getType()) {
            case SOIN:
                soigner(item.getValeur());   // rend des PV (méthode héritée de Personnage)
                break;
            case BOOST_X2:
                boostActif = true;           // active le boost pour la prochaine attaque
                break;
        }
        inventaire.remove(item);   // retire un seul exemplaire
        return true;
    }

    //pour l'équipement

    // Achète un équipement : le nouveau remplace l'ancien
    public boolean acheterEquipement(Equipement e) {
        if (pieces < e.getPrix() || reliques < e.getNbReliques()) {
            return false;   // pas assez d'argent ou de reliques
        }
        pieces = pieces - e.getPrix();                         // paie
        reliques = reliques - e.getNbReliques();

        double ancienMulti = 1.0;        // 1 = aucun équipement
        if (equipement != null) {
            ancienMulti = equipement.getMultiplicateur();
        }

        pv = (int) (pv / ancienMulti * e.getMultiplicateur()); // les PV en cours augmentent selon l'équipement
        pvMax = (int) (classe.getPv() * e.getMultiplicateur()); // les PV max augmentent selon l'équipement

        equipement = e;                                        // remplace l'ancien

        return true;
    }


    // Ajoute des pièces après victoire combats
    public void gagnerPieces(int montant) {
        pieces = pieces + montant;
    }

    // Ajoute des reliques après victoire combats
    public void gagnerReliques(int montant) {
        reliques = reliques + montant;
    }


    public Classe getClasse() {
        return classe;
    }

    public int getPieces() {
        return pieces;
    }

    public int getRelique() {
        return reliques;
    }

    public ArrayList<Item> getInventaire() {
        return inventaire;
    }

    public Equipement getEquipement() {
        return equipement;
    }
}