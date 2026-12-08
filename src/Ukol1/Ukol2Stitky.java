package Ukol1;

import java.util.Locale;

public class Ukol2Stitky {
    public static void main(String[] args) {
        vypisDavku(7, "Perníčky", 312.375);
        vypisDavku(42, "Linecke", 87.5);
    }

    public static void vypisDavku(int cislo, String druh, double hmotnost) {
        System.out.printf(
                Locale.US,
                "Plech-%04d | [%-12s] | [%7.2f g]%n",
                cislo, druh, hmotnost
        );
    }
}
