package esercizio4;

public class Esercizio4 {

    public static String countdown(int secondiInput) {

        if (secondiInput < 0) {
            secondiInput = -secondiInput;
        }
        // limite massimo 20
        if (secondiInput > 60) {
            secondiInput = 60;
        }
        String report = "";

        for (int i = secondiInput; i >= 1; i--) {

            if (i % 2 == 0) {
                report += "[OK]  " + i + "\n";
            } else {
                report += "[CHECK]  " + i + "\n";
            }

            if (i == 10) {
                report += "SEPARAZIONE STADIO\n";
            }
        }

        return report;
    }
}