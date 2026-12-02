public static void Cafeteria {
Scanner scanner = new Scanner(System.in);

    IO.println("Vous entrez dans la Cafeteria, et avancez vers les distributeurs ")

    boolean fin_choix = false;
    while fin_choix = false {           // boucle qui répéte jusqu'a ce qu'il veuille sortir du store

        IO.println("\n" +
                        "\n Voici les choix : " +
                        "\n |----------------------------------------------------------|" +
                        "\n | A1 | Clé USB    | (soigne 25 Pv)            | 50 pièces  |" +
                        "\n |----------------------------------------------------------|" +
                        "\n | A2 | Disque Dur | (soigne 100 Pv)           | 150 pièces |" +
                        "\n |----------------------------------------------------------|" +
                        "\n | A3 | USB Killer | (dégats x2 prochain tour) | 100 pièces |" +
                        "\n |----------------------------------------------------------|" +
                        "\n [--------------- Tapper retour pour sortir ----------------]" +
                        "\n" +
                        "\n Vous avez " + getPieces() +" pieces
                "\n Faites votre choix : ");

            String choix = scanner.nextString();

            IO.println("Faites votre choix : ");

        boolean choix_valide = false;
        while choix_valide = false {            // boucle qui redemande tant que le choix est pas valide
            switch (choix)
            case A1
                if ( getPieces() > 150 ){
                    inventaire.add("Cle_USB");
                    getPieces() -= 150;
                    choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent pour cette Item")
                }
                break:
            case A2
                if ( getPieces() > 150 ){
                        inventaire.add("Disque_Dur");
                        getPieces() -= 150;
                        choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent pour cette Item")
                }
                break;
            case A3
                if (getPieces() > 100 ){
                inventaire.add("USB_Killer");
                getPieces() -= 100;
                choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent pour cette Item")
                }
                break;
            case retour
                IO.println("Vous ressortez de la Cafeteria")
                fin_choix = true;
                choix_valide = true;
                break;
        }
    }
}



public static void MyDil {
Scanner scanner = new Scanner(System.in);

    IO.println("Vous entrez dans Le MyDil, et Ivan vous acceuill, il vous montrer tout son attirail")

    boolean fin_choix = false;
    while fin_choix = false {           // boucle qui répéte jusqu'a ce qu'il veuille sortir du store

        IO.println("\n" +
                           "\n Voici les choix : " +
                           "\n |----------------------------------------------------------------------|" +
                           "\n | B1 | ChatGPT    | ×1.25  dégâts et PV max   | 25 pièces + 1 relique  |" +
                           "\n |----------------------------------------------------------------------|" +
                           "\n | B2 | Gemini     | ×1.7  dégâts et PV max    | 30 pièces + 1 relique  |" +
                           "\n |----------------------------------------------------------------------|" +
                           "\n | B3 | Claude     | ×2  dégâts et PV max      | 50 pièces + 2 relique  |" +
                           "\n |----------------------------------------------------------------------|" +
                           "\n [----------------------- Tapper retour pour sortir --------------------]" +
                           "\n" +
                           "\n Vous avez " + getPieces() +" pieces
                           "\n Faites votre choix : ");

            String choix = scanner.nextString();

            IO.println("Faites votre choix : ");

        boolean choix_valide = false;
        while choix_valide = false {            // boucle qui redemande tant que le choix est pas valide
            switch (choix)
            case A1
                if ( getPieces() > 25 && getRelique() ){
                // TODO
                getPieces() -= 150;
                choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent pour cette Item")
                }
                break:
            case A2
                if ( getPieces() > 150 ){
                //TODO
                getPieces() -= 150;
                choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent pour cette Item")
                }
                break;
            case A3
                if (getPieces() > 100 ){
                inventaire.add("USB_Killer");
                getPieces() -= 100;
                choix_valide = true;
                }
                else{
                    IO.println("Tu n'as pas assez d'argent pour cette Item")
                }
                break;
            case retour
                IO.println("Vous ressortez de la Cafeteria")
                fin_choix = true;
                choix_valide = true;
                break;
        }
    }
}

