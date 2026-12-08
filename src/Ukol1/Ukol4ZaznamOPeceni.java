package Ukol1;

import java.util.Arrays;

public class Ukol4ZaznamOPeceni {
    public static void main(String[] args) {



        String[] zaznam = zaznamOPeceni("Perníčky", 12);

        System.out.println(Arrays.toString(zaznam));
    }

    public static String[] zaznamOPeceni(String druh, int minuty) {
        StringBuffer buffer = new StringBuffer();

        buffer.append(druh);
        buffer.append(" | ");
        buffer.append(minuty);
        buffer.append(" min");

        String puvodniText = buffer.toString();

        buffer.insert(0, "HOTOVO: ");

        buffer.append("!");


        return new String[]{puvodniText, buffer.toString()};
    }
}
