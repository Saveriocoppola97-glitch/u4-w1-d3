package esercizio2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Inserisci un numero da 0 a 3: ");
        int numero = input.nextInt();

        String risultato = Esercizio2.numeroInLettere(numero);

        System.out.println(risultato);

        input.close();
    }
}