import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    // présentation et explication
    IO.println(Couleur.GREEN);
    IO.println("Bienvenu à L'Epsi, un Donjon dans lequel se trouve 3 boss, au rez de chausser vous trouverez les stockeurs, au 1er vous trouver les virtualiseur, et pour finir au 2nd le terrible Hysterium");
    IO.println("Pour vous aider dans votre aventure, vous pouvez vous rendre a la cafétéria pour récupérer des soins ou des bosster, ou alors vous rendre au MyDil afin de récupérer de l'équipement");
    IO.println("Tous les combats se déroulent de la meme manière : Le premier a attaquer et choisi au hasard, puis jusqu'a la fin, on alterne entre les deux personnages,");
    IO.println("Lorsqu'il y a deux Ennemi, vous devrais choisir lequel attaquer. Et a chaque tour, l'un des deux sera tiré au sort pour attaquer");
    IO.println("A chaque tour, vous pouvez utiliser un objet de votre inventaire et utiliser une de vos deux attaques");
    IO.println(Couleur.RESET);

    IO.println("Pour commencer veuillez choisir un pseudo : ");
    String pseudo = scanner.nextLine();

    // TEST COMBAT : à remplacer plus tard par la vraie boucle de jeu
    Joueur joueur = new Joueur(pseudo, Classe.BTS_DEV);
    Ennemi[] ennemis = {
            new Ennemi("SQL", 100, "Injection Fatale", 8, Classe.BTS_INFRA, Classe.BTS_DEV, false, 50),
            new Ennemi("NoSQL", 80, "Timeout Cluster", 6, Classe.BTS_INFRA, Classe.BTS_DEV, false, 50)
    };
    Combat.lancer(joueur, ennemis);

    /*
    // boucle de jeu
    boolean enJeu = true;
    while (enJeu && joueur.estVivant()) {}
    */

    IO.println("\nMerci d'avoir jouer à notre jeu ;) ");
}