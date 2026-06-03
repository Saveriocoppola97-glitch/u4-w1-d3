package Esercizio1;

public class Esercizio1 {

    // Lunghezza della stringa è pari
    public static boolean stringaPariDispari(String testo) {
        return testo.length() % 2 == 0;
    }

    // Anno è bisestile
    public static boolean annoBisestile(int anno) {

        if (anno % 4 == 0) {

            if (anno % 100 == 0) {
                return anno % 400 == 0;
            }
            return true;
        }
        return false;
    }
}