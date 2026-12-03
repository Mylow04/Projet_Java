import java.util.Random;
import java.util.Scanner;

// Combat au tour par tour : le joueur attaque, puis UN ennemi vivant (tiré au hasard) riposte
public class Combat {
    private static final Random hasard = new Random();

    // Retourne true si le joueur gagne, false s'il meurt
    public static boolean lancer(Joueur joueur, Ennemi[] ennemis) {
        Scanner scanner = new Scanner(System.in);
        Attaque attaque1 = joueur.getClasse().getAttaque1();
        Attaque attaque2 = joueur.getClasse().getAttaque2();

        while (joueur.estVivant() && ennemisRestants(ennemis)) {
            System.out.println("\n--- Nouveau tour ---");
            System.out.println(Couleur.BLUE + joueur + Couleur.RESET);
            for (Ennemi e : ennemis) {
                if (e.estVivant()) {
                    System.out.println(Couleur.PURPLE + " "  + e + Couleur.RESET);
                }
            }

            // Tour du joueur (on redemande tant que le choix est invalide)
            int choix = 0;
            while (choix != 1 && choix != 2) {
                System.out.println("1. " + attaque1.getNom() + " (" + attaque1.getDegats() + " dégâts, 1 cible)");
                System.out.println("2. " + attaque2.getNom() + " (" + attaque2.getDegats() + " dégâts, tous les ennemis)");
                choix = lireEntier(scanner, "Choisissez votre attaque : ");
                if (choix != 1 && choix != 2) {
                    System.out.println("Choix invalide");
                }
            }

            if (choix == 1) {
                Ennemi cible = choisirCible(scanner, ennemis);
                afficherCoup(joueur, attaque1, cible);
                joueur.attaquer(attaque1, cible);
            } else {
                for (Ennemi e : ennemis) {
                    if (e.estVivant()) {
                        afficherCoup(joueur, attaque2, e);
                        joueur.attaquer(attaque2, e);
                    }
                }
            }

            // Tour des ennemis : un seul, tiré au hasard parmi les vivants
            if (ennemisRestants(ennemis)) {
                Ennemi attaquant = ennemiAuHasard(ennemis);
                int degats = attaquant.attaquer(joueur);
                System.out.println(Couleur.BRIGHT_PURPLE + attaquant.getNom() + " vous inflige " + attaquant.getNomAttaque() + " : -" + degats + " PV" + Couleur.RESET);
            }
        }

        if (joueur.estVivant()) {
            for (Ennemi e : ennemis) {
                int recompense = e.getRecompense();
                joueur.gagnerPieces(recompense);
            }
            joueur.gagnerReliques(1);
            System.out.println(Couleur.YELLOW +"\nVictoire ! Vous avez vaincu tous vos ennemis" + Couleur.RESET);
            return true;
        }
        System.out.println( Couleur.RED +"\nGame Over..." + Couleur.RESET);
        return false;
    }

    private static void afficherCoup(Joueur joueur, Attaque attaque, Ennemi cible) {
        int degats = joueur.calculerDegats(attaque, cible);
        System.out.println(Couleur.CYAN + attaque.getNom() + " sur " + cible.getNom() + " : -" + degats + " PV" + Couleur.RESET);
    }

    // Un seul ennemi vivant : pas de choix. Sinon on demande lequel viser.
    private static Ennemi choisirCible(Scanner scanner, Ennemi[] ennemis) {
        if (nombreVivants(ennemis) == 1) {
            return premierVivant(ennemis);
        }
        while (true) {
            for (int i = 0; i < ennemis.length; i++) {
                if (ennemis[i].estVivant()) {
                    System.out.println("  " + (i + 1) + ". " + ennemis[i].getNom());
                }
            }
            int n = lireEntier(scanner, "Quel ennemi attaquer ? ");
            if (n >= 1 && n <= ennemis.length && ennemis[n - 1].estVivant()) {
                return ennemis[n - 1];
            }
            System.out.println("Choix invalide");
        }
    }

    // Lit un entier sans planter si on tape du texte (renvoie -1)
    private static int lireEntier(Scanner scanner, String message) {
        System.out.print(message);
        String ligne = scanner.nextLine().trim();
        try {
            return Integer.parseInt(ligne);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private static Ennemi ennemiAuHasard(Ennemi[] ennemis) {
        int cible = hasard.nextInt(nombreVivants(ennemis));
        for (Ennemi e : ennemis) {
            if (e.estVivant()) {
                if (cible == 0) {
                    return e;
                }
                cible--;
            }
        }
        return null;
    }

    private static int nombreVivants(Ennemi[] ennemis) {
        int n = 0;
        for (Ennemi e : ennemis) {
            if (e.estVivant()) {
                n++;
            }
        }
        return n;
    }

    private static boolean ennemisRestants(Ennemi[] ennemis) {
        return nombreVivants(ennemis) > 0;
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
