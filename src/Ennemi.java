public class Ennemi extends Personnage{
    private final int degats;          // une seule attaque tjrs même dégats
    private final Classe classeFaible; // par rapport au boss le joueur est faible donc le boss met dégats x1.5
    private final Classe classeForte;  // par rapport au boss donc le boss se prend x2 de dégats
    private final boolean boss;   // boss ou pas boss
    private final int recompense; // ce que tu gagne quand il meurt

    public Ennemi(String nom, int pv, int degats, Classe classeFaible, Classe classeForte,
                  boolean boss, int recompense) {
        super(nom, pv);
        this.degats = degats;
        this.classeFaible = classeFaible;
        this.classeForte = classeForte;
        this.boss = boss;
        this.recompense = recompense;
    }

    public void attaquer(Joueur joueur) {
        double d = degats;
        if (joueur.getClasse() == classeFaible){
            d *= 1.5;
        }
        joueur.subirDegats((int) d);
    }

    public Classe getClasseFaible() {
        return classeFaible;
    }

    public Classe getClasseForte() {
        return classeForte;
    }

    public boolean isBoss() {
        return boss;
    }

    public int getRecompense() {
        return recompense;
    }

    public int getDegats() {
        return degats;
    }
}