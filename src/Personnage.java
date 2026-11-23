// Classe mère de Joueur et Ennemi
public abstract class Personnage {
    protected String nom;
    protected int pv;
    protected int pvMax;

    public Personnage(String nom, int pvMax) {
        this.nom = nom;
        this.pvMax = pvMax;
        this.pv = pvMax;
    }

    public void subirDegats(int degats) {
        pv = Math.max(0, pv - degats);
    }

    public void soigner(int montant) {
        pv = Math.min(pvMax, pv + montant);
    }

    public boolean estVivant() {
        return pv > 0;
    }

    public String getNom() {
        return nom;
    }

    public int getPv() {
        return pv;
    }
    public int getPvMax() {
        return pvMax;
    }

    @Override
    public String toString() {
        return nom + " (" + pv + "/" + pvMax + " PV)";
    }
}