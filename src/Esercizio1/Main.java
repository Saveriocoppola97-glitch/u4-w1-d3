package Esercizio1;
public class Main {

    public static void main(String[] args) {

        // StringaPariDispari
        String parola1 = "Ciao";
        String parola2 = "Java";

        System.out.println("La stringa \"" + parola1 + "\" ha numero di caratteri pari? "
                + Esercizio1.stringaPariDispari(parola1));

        System.out.println("La stringa \"" + parola2 + "\" ha numero di caratteri pari? "
                + Esercizio1.stringaPariDispari(parola2));

        // Anno Bisestile
        int anno1 = 2024;
        int anno2 = 1900;
        int anno3 = 2000;

        System.out.println("L'anno " + anno1 + " è bisestile? "
                + Esercizio1.annoBisestile(anno1));

        System.out.println("L'anno " + anno2 + " è bisestile? "
                + Esercizio1.annoBisestile(anno2));

        System.out.println("L'anno " + anno3 + " è bisestile? "
                + Esercizio1.annoBisestile(anno3));
    }
}