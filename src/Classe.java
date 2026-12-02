// Les 3 personnages jouables : PV + 2 attaques (classique et splash)
public enum Classe {
    BTS_DEV(150,
            new Attaque("Syntax Error", 25, false),
            new Attaque("Boucle Infinie", 12, true)),
    BTS_INFRA(150,
            new Attaque("Coupure de switch", 25, false),
            new Attaque("Boucle Infinie", 12, true)),
    NON_BTS(100,
            new Attaque("Lancer de clé USB", 20, false),
            new Attaque("Cri de panique", 10, true));

    private final int pv;
    private final Attaque attaque1;
    private final Attaque attaque2;

    Classe(int pv, Attaque attaque1, Attaque attaque2) {
        this.pv = pv;
        this.attaque1 = attaque1;
        this.attaque2 = attaque2;
    }

    public int getPv() {
        return pv;
    }

    public Attaque getAttaque1() {
        return attaque1;
    }

    public Attaque getAttaque2() {
        return attaque2;
    }
}
