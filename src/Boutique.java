public static void Cafeteria {
Scanner scanner = new Scanner(System.in);

    IO.println("Vous entrez dans la Cafeteria, et avancez vers les distributeurs ")

    boolean fin_choix = false
    while fin_choix = false {

        IO.println("\n" +
                        "\n Voici les choix : " +
                        "\n -----------------------------------------------------------" +
                        "\n | A1 | Clé USB    | (soigne 25 Pv)            | 50 pièces  |" +
                        "\n -----------------------------------------------------------" +
                        "\n | A2 | Disque Dur | (soigne 100 Pv)           | 150 pièces |" +
                        "\n -----------------------------------------------------------" +
                        "\n | A3 | USB Killer | (dégats x2 prochain tour) | 100 pièces |" +
                        "\n -----------------------------------------------------------" +
                        "\n [--------------- Tapper retour pour sortir ----------------]" +
                        "\n" +
                        "\n Vous avez " + getPieces() +" pieces
                "\n Faites votre choix : ");

            String choix = scanner.nextString();

            IO.println("Faites votre choix : ");

        boolean choix_valide = false;
        while choix_valide = false {
            switch (choix)
            case A1
                if ( getPieces() > 150 ){
                    /* Inventaire */ .add("Cle_USB");
                    getPieces() -= 150;
                    choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent")
                }
                break:
            case A2
                if ( getPieces() > 150 ){
                        /* Inventaire */ .add("Disque_Dur");
                        getPieces() -= 150;
                        choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent")
                }
                break;
            case A3
                if (getPieces() > 100 ){
                /* Inventaire */ .add("USB_Killer");
                getPieces() -= 100;
                choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent")
                }
                break;
            case retour
                IO.println("Vous ressortez de la Cafeteria")
                choix_valide = true;
                break;
        }







    }
}

public static void MyDil {

}

