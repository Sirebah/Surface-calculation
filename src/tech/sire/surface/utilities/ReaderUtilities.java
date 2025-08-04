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

    public List<Integer> readData(int choice) throws IOException {

        List<Integer> coordinates = new ArrayList<>();
        if (choice == 1) {
            System.out.println("Entrer 4 coordonnees pour le Cercle");
            coordinates = readCoordinate(4);

        }

        else if (choice == 2) {
            System.out.println("Entrer 6 coordonnees pour le Triangle");
            coordinates = readCoordinate(6);
        }
        else if (choice == 3) {
            System.out.println("Entrer 8 coordonnees pour le Carée");
            coordinates = readCoordinate(8);

        }
        else if (choice == 4) {
            System.out.println("Entrer 9 coordonnees pour le le Rectangle");
            coordinates = readCoordinate(8);
        }
        else if (choice == 0) {
            System.out.println("Bye bye !!");
        }
        else {
            System.out.println("Choix incorrect");
        }


        return coordinates;
    }

    private List<Integer> readCoordinate(int size) throws IOException {
        List<Integer> coordinates = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int index = 0;
        while (index < size) {
            System.out.println("Coordinate "+(index+1));

            String coordinateAsString = reader.readLine();
            if (!coordinateAsString.isEmpty()) {
                coordinates.add(Integer.parseInt(coordinateAsString)) ;
            }

            index += 1;
        }
        return coordinates;
    }

    public int readChoice() throws IOException {
        displayInstructions();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        return Integer.parseInt(reader.readLine());
    }

    private void displayInstructions() {
        System.out.println("Bienvenue Dans cette App de calcul de Surface");
        System.out.println("Choisissez une figure Géometrique");
        System.out.println("1-Cercle");
        System.out.println("2-Triangle");
        System.out.println("3-Carré");
        System.out.println("4-Rectangle");
        System.out.println("5-Pour afficher la surface");
        System.out.println("0-Exit");



    }


}
