import java.util.Scanner;

// Combat au tour par tour : le joueur attaque, puis tous les ennemis vivants ripostent
public class Combat {

    // Retourne true si le joueur gagne, false s'il meurt
    public static boolean lancer(Joueur joueur, Ennemi[] ennemis) {
        Scanner scanner = new Scanner(System.in);
        Attaque attaque1 = joueur.getClasse().getAttaque1();
        Attaque attaque2 = joueur.getClasse().getAttaque2();

        while (joueur.estVivant() && ennemisRestants(ennemis)) { // boucle tant que vivant ou ennemis encore la
            // Affichage de l'état du combat
            System.out.println("\n--- Nouveau tour ---");
            System.out.println(joueur);
            for (Ennemi e : ennemis) {
                if (e.estVivant()) {
                    System.out.println("  " + e);
                }
            }

            int choix = 0; // remis à 0 à chaque tour

            while (choix != 1 && choix != 2) { // boucle pour si mauvais choix rentrer
                // Tour du joueur
                System.out.println("1. " + attaque1.getNom() + " (" + attaque1.getDegats() + " dégâts, 1 cible)");
                System.out.println("2. " + attaque2.getNom() + " (" + attaque2.getDegats() + " dégâts, tous les ennemis)");
                System.out.print("Choisissez votre attaque : ");
                choix = scanner.nextInt();

                //ajouter le choix des items


                if (choix == 1) {
                    Ennemi cible = premierVivant(ennemis); // maybe remplacer par choix du joueur sur qui attaquer
                    cible.subirDegats(attaque1.getDegats());
                    System.out.println(attaque1.getNom());
                    System.out.println(cible.getNom() + " : -" + attaque1.getDegats() + " PV");
                } else if (choix == 2) {
                    for (Ennemi e : ennemis) {
                        if (e.estVivant()) {
                            e.subirDegats(attaque2.getDegats());
                            System.out.println(attaque2.getNom());
                            System.out.println(e.getNom() + " : -" + attaque2.getDegats() + " PV");
                        }
                    }
                } else {
                    System.out.println("Choix invalide");
                }
            }

            // Tour des ennemis
            for (Ennemi e : ennemis) { //choisir qu'un seul miniboss
                if (e.estVivant() && joueur.estVivant()) {
                    joueur.subirDegats(e.getDegats());
                    System.out.println(e.getAttaque().getNom());
                    System.out.println(e.getNom() + " t'attaque : -" + e.getDegats() + " PV");
                }
            }
        }

        if (joueur.estVivant()) {
            System.out.println("\nVictoire ! Vous avez vaincue tout vos ennemis");
            return true;
        }
        System.out.println("\nGame Over...");
        return false;
    }

    private static boolean ennemisRestants(Ennemi[] ennemis) {
        for (Ennemi e : ennemis) {
            if (e.estVivant()) {
                return true;
            }
        }
        return false;
    }

    private static Ennemi premierVivant(Ennemi[] ennemis) {
        for (Ennemi e : ennemis) {
            if (e.estVivant()) {
                return e;
            }
        }
        return null;
    }
}