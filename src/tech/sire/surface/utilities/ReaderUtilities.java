package tech.sire.surface.utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe pour lire les donnez du clavier
 */

public class ReaderUtilities {

    public List<Integer> readData() throws IOException {

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        int choice = readChoice();
        List<Integer> coordinates = new ArrayList<>();
        if (choice == 1) {
            System.out.println("Entrer 4 points");
            int index = 0;
            while (index < 4) {
                System.out.println("Entrer l'abscisse du cercle "+(index+1)+":");

                String pointAsString = reader.readLine();
                if (!pointAsString.isEmpty()) {
                    coordinates.add(Integer.parseInt(pointAsString)) ;
                }


                index += 1;
            }

        }
        return coordinates;
    }


    private int readChoice() throws IOException {
        displayInstructions();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        return Integer.parseInt(reader.readLine());
    }

    private void displayInstructions() {
        System.out.println("Bienvenue Dans cette App de calcul de Surface");
        System.out.println("Choisissez une figure Géometrique");
        System.out.println("1-Cercle");
        System.out.println("2-Carré/Rectangle");
        System.out.println("3-Triangle");

    }


}
