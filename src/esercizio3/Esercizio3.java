package esercizio3;

public class Esercizio3 {

    public static String separaCaratteri(String testo) {

        StringBuilder risultato = new StringBuilder();

        int i = 0;

        while (i < testo.length()) {

            risultato.append(testo.charAt(i));

            if (i < testo.length() - 1) {
                risultato.append(",");
            }

            i++;
        }

        return risultato.toString();
    }
}