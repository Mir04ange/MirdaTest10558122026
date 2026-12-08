package Ukol1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static java.lang.StringTemplate.*;

public class Ukol3StitekKrabice {
    public static void main(String[] args) {
        ArrayList<String> cukrovi = new ArrayList<>(Arrays.asList(
                " Perníčky ", null, " ", "Linecké",
                "Perníčky", " Vosí hnízda "
        ));

        System.out.println(stitek(cukrovi));
    }

    public static String stitek(ArrayList<String> cukrovi) {
        StringBuilder builder = new StringBuilder();
        Set<String> pouziteNazvy = new HashSet<>();

        for (String druh : cukrovi) {
            if (druh == null) {
                continue;
            }

            String ocisteny = druh.trim();

            if (ocisteny.isEmpty() || !pouziteNazvy.add(ocisteny)) {
                continue;
            }

            if (builder.length() > 0) {
                builder.append(" / ");
            }

            builder.append(ocisteny);
        }

        if (builder.length() == 0) {
            return "Krabice je prázdná.";
        }


       // builder.offsetByCodePoints(0, builder.length());

        return "Náplň krabice: " + builder;
    }
}
