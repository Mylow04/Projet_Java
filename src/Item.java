public class Item {
    private final String nom;
    private final TypeItem type;
    private final int valeur;       // PV rendus (pour un soin)
    private final int prix;         // en pièces
    private final int quantiteMax;  // nombre max qu'on peut porter

    public Item(String nom, TypeItem type, int valeur, int prix, int quantiteMax) {
        this.nom = nom;
        this.type = type;
        this.valeur = valeur;
        this.prix = prix;
        this.quantiteMax = quantiteMax;
    }

    public String getNom() {
        return nom;
    }
    public TypeItem getType() {
        return type;
    }
    public int getValeur() {
        return valeur;
    }
    public int getPrix() {
        return prix;
    }
    public int getQuantiteMax() {
        return quantiteMax;
    }
}