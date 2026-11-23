public class Attaque {
    private final String nom;
    private final int degats;
    private final boolean zone; //  true = touche tous les ennemis,  false = 1 cible

    public Attaque(String nom, int degats, boolean zone) {
        this.nom = nom;
        this.degats = degats;
        this.zone = zone;
    }

    public String getNom() {
        return nom;
    }
    public int getDegats() {
        return degats;
    }
    public boolean isZone() {
        return zone;
    }
}