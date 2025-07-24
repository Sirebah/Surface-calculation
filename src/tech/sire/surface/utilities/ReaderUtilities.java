package tech.sire.surface.utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReaderUtilities {


    public int readChoice() throws IOException {
        displayInstructions();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        return Integer.parseInt(reader.readLine());
    }

    private void displayInstructions() {
        System.out.println("Bienvenue Dans cette App de calcul de Surface");
        System.out.println("Choisissez une figure Géometrique");
        System.out.println("1-Carré/Rectangle");
        System.out.println("2-Carré/Rectangle");
        System.out.println("3-Carré/Rectangle");

    }


}
