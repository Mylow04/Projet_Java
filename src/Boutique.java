import java.util.Scanner;

public class Boutique {
    static Scanner scanner = new Scanner(System.in);

    // Items de la cafétéria (nom, type, valeur, prix en pièces, quantité max)
    public static final Item CLE_USB    = new Item("Clé USB", TypeItem.SOIN, 25, 50, 3);
    public static final Item DISQUE_DUR = new Item("Disque Dur", TypeItem.SOIN, 100, 150, 1);
    public static final Item USB_KILLER = new Item("USB Killer", TypeItem.BOOST_X2, 0, 100, 3);
    public static final Item[] ITEMS = {CLE_USB, DISQUE_DUR, USB_KILLER};

    // Équipements du MyDil (nom, multiplicateur, pièces, reliques)
    public static final Equipement CHATGPT = new Equipement("ChatGPT", 1.25, 25, 1);
    public static final Equipement GEMINI  = new Equipement("Gemini", 1.70, 30, 1);
    public static final Equipement CLAUDE  = new Equipement("Claude", 2.0, 50, 2);

    public static void cafeteria(Joueur joueur) {
        System.out.println("Vous entrez dans la Cafeteria, et avancez vers les distributeurs");

        boolean sortie = false;
        while (!sortie) {
            System.out.println("\n Voici les choix : " +
                    "\n |----------------------------------------------------------|" +
                    "\n | A1 | Clé USB    | (soigne 25 Pv)            | 50 pièces  |" +
                    "\n |----------------------------------------------------------|" +
                    "\n | A2 | Disque Dur | (soigne 100 Pv)           | 150 pièces |" +
                    "\n |----------------------------------------------------------|" +
                    "\n | A3 | USB Killer | (dégats x2 prochain tour) | 100 pièces |" +
                    "\n |----------------------------------------------------------|" +
                    "\n [--------------- Tapez retour pour sortir -----------------]" +
                    "\n\n Vous avez " + joueur.getPieces() + " pièces !" +
                    "\n Faites votre choix : ");

            String choix = scanner.nextLine();

            switch (choix) {
                case "A1":
                    acheterItem(joueur, CLE_USB);
                    break;
                case "A2":
                    acheterItem(joueur, DISQUE_DUR);
                    break;
                case "A3":
                    acheterItem(joueur, USB_KILLER);
                    break;
                case "RETOUR":
                    System.out.println("Vous ressortez de la Cafeteria");
                    sortie = true;
                    break;
                default:
                    System.out.println("Choix invalide");
                    break;
            }
        }
    }

    public static void myDil(Joueur joueur) {
        System.out.println("Vous entrez dans Le MyDil, et Ivan vous accueil, il vous montre tout son attirail");

        boolean sortie = false;
        while (!sortie) {
            System.out.println("\n Voici les choix : " +
                    "\n |----------------------------------------------------------------------|" +
                    "\n | B1 | ChatGPT    | ×1.25  dégâts et PV max   | 25 pièces + 1 relique  |" +
                    "\n |----------------------------------------------------------------------|" +
                    "\n | B2 | Gemini     | ×1.7   dégâts et PV max   | 30 pièces + 1 relique  |" +
                    "\n |----------------------------------------------------------------------|" +
                    "\n | B3 | Claude     | ×2     dégâts et PV max   | 50 pièces + 2 reliques |" +
                    "\n |----------------------------------------------------------------------|" +
                    "\n [----------------------- Tapez retour pour sortir ---------------------]" +
                    "\n\n Vous avez " + joueur.getPieces() + " pièces et " + joueur.getRelique() + " reliques !" +
                    "\n Faites votre choix : ");

            String choix = scanner.nextLine();

            switch (choix) {
                case "B1":
                    acheterEquipement(joueur, CHATGPT);
                    break;
                case "B2":
                    acheterEquipement(joueur, GEMINI);
                    break;
                case "B3":
                    acheterEquipement(joueur, CLAUDE);
                    break;
                case "RETOUR":
                    System.out.println("Vous ressortez du MyDil");
                    sortie = true;
                    break;
                default:
                    System.out.println("Choix invalide");
                    break;
            }
        }
    }

    private static void acheterItem(Joueur joueur, Item item) {
        if (joueur.acheterItem(item)) {
            System.out.println("Tu as acheté : " + item.getNom());
        } else {
            System.out.println("Impossible : pas assez de pièces ou stock maximum atteint (" + item.getQuantiteMax() + ").");
        }
    }

    private static void acheterEquipement(Joueur joueur, Equipement e) {
        if (joueur.acheterEquipement(e)) {
            System.out.println("Tu équipes " + e.getNom() + " ! PV max : " + joueur.getPvMax());
        } else {
            System.out.println("Pas assez de pièces ou de reliques pour cet équipement.");
        }
    }
}
