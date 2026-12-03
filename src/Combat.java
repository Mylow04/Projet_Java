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

            // Tour du joueur item (facultatif) puis attaque (on redemande tant que le choix est invalide)
            boolean reponseValide = false;
            if (joueur.getInventaire().toArray().length > 0){
                while (!reponseValide) {
                    System.out.print("Voulez-vous utiliser un item ? (o/n) ");
                    String choixItem = scanner.nextLine().trim();

                    switch (choixItem) {
                        case "o":
                            if (joueur.getInventaire().isEmpty()) {
                                IO.println("Votre inventaire est vide, vous ne pouvez rien faire. Courage :)");
                            } else {
                                Item item = choisirItem(scanner, joueur, joueur.getInventaire().stream().distinct().toArray(Item[]::new));                            if (item != null) {   // null = le joueur a tapé 0
                                    System.out.println("Vous utilisez : " + item.getNom());
                                    joueur.utiliserItem(item);
                                    System.out.println(Couleur.BLUE + joueur + Couleur.RESET);
                                }
                            }
                            reponseValide = true;
                            break;
                        case "n":
                            reponseValide = true;
                            break;
                        default:
                            System.out.println("Choix invalide");
                    }
                }
            }



            boolean choixValide = false;
            while (!choixValide) {
                System.out.println("1. " + attaque1.getNom() + " (" + attaque1.getDegats() + " dégâts, 1 cible)");
                System.out.println("2. " + attaque2.getNom() + " (" + attaque2.getDegats() + " dégâts, tous les ennemis)");
                System.out.print("Choisissez votre attaque : ");
                String choix = scanner.nextLine().trim();

                switch (choix) {
                    case "1":
                        Ennemi cible = choisirCible(scanner, ennemis);
                        afficherCoup(joueur, attaque1, cible);
                        joueur.attaquer(attaque1, cible);
                        choixValide = true;
                        break;
                    case "2":
                        for (Ennemi e : ennemis) {
                            if (e.estVivant()) {
                                afficherCoup(joueur, attaque2, e);
                                joueur.attaquer(attaque2, e);
                            }
                        }
                        choixValide = true;
                        break;
                    default:
                        System.out.println("Choix invalide");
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

    // Affiche les items et retourne celui choisi (null si le joueur annule)
    private static Item choisirItem(Scanner scanner, Joueur joueur, Item[] items) {
        while (true) {
            System.out.println("Vous avez dans vos poches :");
            for (int i = 0; i < items.length; i++) {
                Item item = items[i];
                System.out.println((i + 1) + ". " + joueur.getQuantiteItem(item) + " / " + item.getQuantiteMax() + " " + item.getNom());
            }
            System.out.println("  0. Annuler");
            System.out.print("Quel item utiliser ? ");
            String choix = scanner.nextLine().trim();

            if (choix.equals("0")) {
                return null;
            }
            for (int i = 0; i < items.length; i++) {
                // on n'accepte que les items qu'il reste
                if (choix.equals(String.valueOf(i + 1)) && joueur.getQuantiteItem(items[i]) > 0) {
                    return items[i];
                }
            }
            System.out.println("Choix invalide");
        }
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
            System.out.print("Quel ennemi attaquer ? ");
            String choix = scanner.nextLine().trim();

            for (int i = 0; i < ennemis.length; i++) {
                if (ennemis[i].estVivant() && choix.equals(String.valueOf(i + 1))) {
                    return ennemis[i];
                }
            }
            System.out.println("Choix invalide");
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
