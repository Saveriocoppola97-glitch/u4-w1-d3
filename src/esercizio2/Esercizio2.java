package esercizio2;

public class Esercizio2 {

    public static String numeroInLettere(int numero) {

        switch (numero) {

            case 0:
                return "zero";

            case 1:
                return "uno";

            case 2:
                return "due";

            case 3:
                return "tre";

            default:
                return " numero non valido, deve essere tra 0 e 3";
        }
    }
}