import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    //region variable utile
    boolean boss1 = false;
    boolean boss2 = false;
    boolean boss3 = false;
    String info_boss1 = "| 1 | Etage 1 | Boss 1  (NoSQL et SQL)      | reward : 100 pièces + 1 relique | avantage dev  |";
    String info_boss2 = "| 2 | Etage 2 | Boss 2  (VMware et Docker)  | reward : 100 pièces + 1 relique | avantage infra|";
    String info_nav = "Vous entrez dans l'établissement , où souhaiter vous vous rendre ?";
    //endregion

    // region présentation et explication
    // présentation et explication
    IO.println(Couleur.GREEN);
    IO.println("Bienvenu à L'Epsi, un Donjon dans lequel se trouve 3 boss, au rez de chausser vous trouverez les stockeurs, au 1er vous trouver les virtualiseur, et pour finir au 2nd le terrible Hysterium");
    IO.println("Pour vous aider dans votre aventure, vous pouvez vous rendre a la cafétéria pour récupérer des soins ou des bosster, ou alors vous rendre au MyDil afin de récupérer de l'équipement");
    IO.println("Tous les combats se déroulent de la meme manière : Le premier a attaquer et choisi au hasard, puis jusqu'a la fin, on alterne entre les deux personnages,");
    IO.println("Lorsqu'il y a deux Ennemi, vous devrais choisir lequel attaquer. Et a chaque tour, l'un des deux sera tiré au sort pour attaquer");
    IO.println("A chaque tour, vous pouvez utiliser un objet de votre inventaire et utiliser une de vos deux attaques");
    IO.println(Couleur.RESET);
    //endregion

    IO.print("Pour commencer veuillez choisir un pseudo : ");
    String pseudo = scanner.nextLine();

    Joueur joueur = null;

    boolean classe_valide = false;
    while (!classe_valide) {
        IO.println("Quelle classe souhaitez vous ? 1 - BTS_DEV / 2 - BTS_INFRA/ 3 - NON_BTS ");
        String c = scanner.nextLine();
        switch (c){
            case "1":
                joueur = new Joueur(pseudo ,Classe.BTS_DEV );
                classe_valide = true;
                IO.println("Vous avez intégré la classe BTS_DEV, vous disposez d'un avantage contre les Boss de l'étage 1 mais attention à ceux de l'étage 2");
                break;
            case "2":
                joueur = new Joueur(pseudo ,Classe.BTS_INFRA );
                classe_valide = true;
                IO.println("Vous avez intégrer la classe BTS_INFRA, vous disposez d'un avantage contre les Boss de l'étage 2 mais attention à ceux de l'étage 1");
                break;
            case "3":
                joueur = new Joueur(pseudo ,Classe.NON_BTS );
                joueur.gagnerPieces(30);
                classe_valide = true;
                IO.println("Vous avez intégré la classe NON_BTS, vous disposez d'aucun avantage");
                break;
            default:
                IO.println(" Classe invalide ");
        }
    }

    while (joueur.estVivant() && !boss3 ) {

        boolean choix_valide = false;
        while (!choix_valide) {

            IO.println("\n" + info_nav);
            IO.println("\n Voici les possibilités : " +
                    "\n |---------------------------------------------------------------------------------------------|" +
                    "\n " + info_boss1 +
                    "\n |---------------------------------------------------------------------------------------------|" +
                    "\n " + info_boss2 +
                    "\n |---------------------------------------------------------------------------------------------|" +
                    "\n | 3 | Etage 3 | Boss final ( Hysterium )    | Fin du jeu \uD83C\uDFC6                  | bonne chance ! |" +
                    "\n |---------------------------------------------------------------------------------------------|" +
                    "\n | 4 | Cafette | Acheter des Items pour vous aider pendants vos combats                        |" +
                    "\n | 5 | MyDil   | Acheter des Equipements pour vous rendre plus fort                            |" +
                    "\n |---------------------------------------------------------------------------------------------|" +
                    "\n | 6 | Stat   | Regarder combien de PV il vous reste et consulter votre inventaire             |" +
                    "\n |---------------------------------------------------------------------------------------------|" +
                    "\n Faites votre choix : ");

            String choix = scanner.nextLine();

            switch (choix) {
                case "1":
                    if (boss1){
                        IO.println("Il n'y a plus personne ici !");
                        IO.println("Vous avez déjà vaincu ces Boss choisissez un autre étage");
                        break;
                    }
                    Ennemi[] ennemis1 = {
                            new Ennemi("SQL", 100, "Injection Fatale", 8, Classe.BTS_INFRA, Classe.BTS_DEV, false, 50),
                            new Ennemi("NoSQL", 80, "Timeout Cluster", 6, Classe.BTS_INFRA, Classe.BTS_DEV, false, 50)
                    };
                    if (Combat.lancer(joueur, ennemis1)) {
                        boss1 = true;
                        choix_valide = true;
                        info_boss1 = "| 1 | Etage 1 | Vaincu                       | reward : Déjà récupérer         | avantage dev  |";
                        info_nav = "Ou souhaitez vous aller maintenant ? ";
                    }
                    else {
                        choix_valide = true;
                    }
                    break;
                case "2":
                    if (boss2){
                        IO.println("Il n'y a plus personne ici !");
                        IO.println("Vous avez déjà vaincu ces Boss choisissez un autre étage");
                        break;
                    }
                    Ennemi[] ennemis2 = {
                            new Ennemi("VMware", 120, "Surcharge RAM", 9, Classe.BTS_DEV, Classe.BTS_INFRA, false, 50),
                            new Ennemi("Docker", 100, "Fuite de Conteneur", 7, Classe.BTS_DEV, Classe.BTS_INFRA, false, 50)
                    };
                    if (Combat.lancer(joueur, ennemis2)) {
                        boss2 = true;
                        choix_valide = true;
                        info_boss2 = "| 2 | Etage 2 | Vaincu                       | reward : Déjà récupérer         |  avantage res |";
                        info_nav = "Ou souhaitez vous aller maintenant ? ";
                    }
                    else {
                        choix_valide = true;
                    }
                    break;
                case "3":
                    if (boss1 && boss2) {
                        Ennemi[] ennemis3 = {
                                new Ennemi("Hysterium", 300, "Incision zéro-day", 9, Classe.BTS_DEV, Classe.BTS_INFRA, true, 0)
                        };
                        if (Combat.lancer(joueur, ennemis3)){
                            boss3 = true;
                            choix_valide = true;
                            IO.println("Félicitation vous avez finis le jeu, vous pouvez maintenant mettre 20 à Marylou et Mylo");
                        }
                        else {
                            choix_valide = true;
                        }
                        break;
                    }
                    else {
                        IO.println("Vous n'avez pas visiter les deux premiers étages, revenez plus tard !");
                    }
                    break;
                case "4":
                    Boutique.cafeteria(joueur);
                    break;
                case "5":
                    Boutique.myDil(joueur);
                    break;
                case "6":
                    // PV
                    IO.println("Il vous reste : " + Couleur.BLUE + joueur.getPv() + "/" + joueur.getPvMax() + Couleur.RESET + " PV");

                    // Inventaire
                    if (joueur.getInventaire().isEmpty()) {
                        IO.println("Votre inventaire est "+ Couleur.BLUE + "vide" + Couleur.RESET);
                    } else {
                        for (Item item : joueur.getInventaire()) {
                            IO.println("Vous avez " + Couleur.BLUE + joueur.getQuantiteItem(item) + "/" + item.getQuantiteMax() + " " + item.getNom() + Couleur.RESET );
                        }
                    }

                    //Equipement
                    if (joueur.getEquipement() == null){
                        IO.println("Vous n'avez" + Couleur.BLUE + " aucun " + Couleur.RESET + "équipement actuellement");
                    }
                    else{
                        IO.println("Vous avec " + Couleur.BLUE + joueur.getEquipement().getNom() + Couleur.RESET + " d'équipé actuellement, il vous confère un bonus de" + Couleur.BLUE +" X" + joueur.getEquipement().getMultiplicateur() + Couleur.RESET + " sur vos PV et vos Dégats");
                    }

                    break;
                default:
                    IO.println(" Choix invalide ");
                    break;
            }
        }
    }
    IO.println("\nMerci d'avoir jouer à notre jeu");
}