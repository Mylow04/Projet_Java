import java.util.Scanner;

public class Boutique {
    static Scanner scanner = new Scanner(System.in);
    // Items de la cafétéria (nom, type, valeur, prix en pièces, quantité max)
    public static final Item CLE_USB    = new Item("Clé USB", TypeItem.SOIN, 25, 50, 3);
    public static final Item DISQUE_DUR = new Item("Disque Dur", TypeItem.SOIN, 100, 150, 1);
    public static final Item USB_KILLER = new Item("USB Killer", TypeItem.BOOST_X2, 0, 100, 3);

    // Équipements du MyDil (nom, multiplicateur, pièces, reliques)
    public static final Equipement CHATGPT = new Equipement("ChatGPT", 1.25, 25, 1);
    public static final Equipement GEMINI  = new Equipement("Gemini", 1.70, 30, 1);
    public static final Equipement CLAUDE  = new Equipement("Claude", 2.0, 50, 2);

    public static void cafeteria(Joueur joueur) {
        IO.println("Vous entrez dans la Cafeteria, et avancez vers les distributeurs");

        boolean sortie = false;
        while (!sortie) {
            IO.println("\n Voici les choix : " +
                    "\n |----------------------------------------------------------|" +
                    "\n | A1 | Clé USB    | (soigne 25 Pv)            | 50 pièces  |" +
                    "\n |----------------------------------------------------------|" +
                    "\n | A2 | Disque Dur | (soigne 100 Pv)           | 150 pièces |" +
                    "\n |----------------------------------------------------------|" +
                    "\n | A3 | USB Killer | (dégats x2 prochain tour) | 100 pièces |" +
                    "\n |----------------------------------------------------------|" +
                    "\n [--------------- Tapez retour pour sortir -----------------]" +


                    "\n Vous avez " + joueur.getPieces() + " pièces !");

            if (joueur.getInventaire().isEmpty()) {
                IO.println("Votre inventaire est vide");
            } else {
                java.util.ArrayList<Item> dejaAffiches = new java.util.ArrayList<>();
                for (Item item : joueur.getInventaire()) {
                    if (!dejaAffiches.contains(item)) {
                        dejaAffiches.add(item);
                        IO.println("Vous avez " + Couleur.BLUE + joueur.getQuantiteItem(item) + "/" + item.getQuantiteMax() + " " + item.getNom() + Couleur.RESET );
                    }
                }
            }

            IO.println("\n Faites votre choix : ");

            String choix = scanner.nextLine();

            switch (choix) {
                case "A1":
                    joueur.acheterItem(CLE_USB);
                    break;
                case "A2":
                    joueur.acheterItem(DISQUE_DUR);
                    break;
                case "A3":
                    joueur.acheterItem(USB_KILLER);
                    break;
                case "retour":
                    IO.println("Vous ressortez de la Cafeteria");
                    sortie = true;
                    break;
                default:
                    IO.println("Choix invalide");
                    break;
            }
        }
    }


    public static void myDil(Joueur joueur) {
        IO.println("Vous entrez dans Le MyDil, et Ivan vous accueil, il vous montre tout son attirail");

        boolean sortie = false;
        while (!sortie) {
            IO.println("\n Voici les choix : " +
                    "\n |----------------------------------------------------------------------|" +
                    "\n | B1 | ChatGPT    | ×1.25  dégâts et PV max   | 25 pièces + 1 relique  |" +
                    "\n |----------------------------------------------------------------------|" +
                    "\n | B2 | Gemini     | ×1.7   dégâts et PV max   | 30 pièces + 1 relique  |" +
                    "\n |----------------------------------------------------------------------|" +
                    "\n | B3 | Claude     | ×2     dégâts et PV max   | 50 pièces + 2 reliques |" +
                    "\n |----------------------------------------------------------------------|" +
                    "\n [----------------------- Tapez retour pour sortir ---------------------]" +
                    "\n\n Vous avez " + joueur.getPieces() + " pièces et " + joueur.getRelique() + " reliques !");

            if (joueur.getEquipement() == null){
                IO.println("Vous n'avez" + Couleur.BLUE + " aucun " + Couleur.RESET + "équipement actuellement");
            }
            else{
                IO.println("Vous avec " + Couleur.BLUE + joueur.getEquipement().getNom() + Couleur.RESET + " d'équipé actuellement, il vous confère un bonus de" + Couleur.BLUE +" X" + joueur.getEquipement().getMultiplicateur() + Couleur.RESET + " sur vos PV et vos Dégats");
            }
            IO.println("\n Faites votre choix : ");

            String choix = scanner.nextLine();

            switch (choix) {
                case "B1":
                    joueur.acheterEquipement(CHATGPT);
                    break;
                case "B2":
                    joueur.acheterEquipement(GEMINI);
                    break;
                case "B3":
                    joueur.acheterEquipement(CLAUDE);
                    break;
                case "retour":
                    IO.println("Vous ressortez du MyDil");
                    sortie = true;
                    break;
                default:
                    IO.println("Choix invalide");
                    break;
            }
        }
    }
}
