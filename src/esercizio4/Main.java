package esercizio4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci i secondi per iniziare il countdown: ");
        int secondi = input.nextInt();

        String risultato = Esercizio4.countdown(secondi);

        System.out.println("\n--- REPORT ---");
        System.out.println(risultato);

        input.close();
    }
}