public class Ennemi extends Personnage {
    private final String nomAttaque;
    private final int degats;          // une seule attaque, toujours les mêmes dégâts
    private final Classe classeFaible; // le joueur de cette classe reçoit x1.5
    private final Classe classeForte;  // le joueur de cette classe inflige x2
    private final boolean boss;
    private final int recompense;

    public Ennemi(String nom, int pv, String nomAttaque, int degats, Classe classeFaible,
                  Classe classeForte, boolean boss, int recompense) {
        super(nom, pv);
        this.nomAttaque = nomAttaque;
        this.degats = degats;
        this.classeFaible = classeFaible;
        this.classeForte = classeForte;
        this.boss = boss;
        this.recompense = recompense;
    }

    // Renvoie les dégâts réellement infligés (malus x1.5 si la classe est faible)
    public int attaquer(Joueur joueur) {
        double d = degats;
        if (joueur.getClasse() == classeFaible) {
            d *= 1.5;
        }
        int total = (int) d;
        joueur.subirDegats(total);
        return total;
    }

    public String getNomAttaque() { return nomAttaque; }
    public Classe getClasseFaible() { return classeFaible; }
    public Classe getClasseForte() { return classeForte; }
    public boolean isBoss() { return boss; }
    public int getRecompense() { return recompense; }
    public int getDegats() { return degats; }
}
