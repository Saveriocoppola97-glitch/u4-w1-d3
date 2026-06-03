package esercizio3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String testo;

        while (true) {
            System.out.print("Inserisci una stringa ('q' per terminare): ");
            testo = input.nextLine();

            if (testo.equals("q")) {
                System.out.println("Programma chiuso.");
                break;
            }
            String risultato = Esercizio3.separaCaratteri(testo);
            System.out.println("Risultato: " + risultato);
        }

        input.close();
    }
}