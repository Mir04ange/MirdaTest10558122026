package Ukol1;

public class Ukol5KontrolaStitku {
    public static void main(String[] args) {





        System.out.println(zkontrolujStitek("PLECH 7: [ZKOUŠKA] Perníčky"));

        System.out.println(zkontrolujStitek("PLECH 42: Linecké"));
    }

    public static String zkontrolujStitek(String text) {
        StringBuffer buffer = new StringBuffer(text);


        String znacka = "[ZKOUŠKA]";

        int pozice = buffer.indexOf(znacka);

        if (pozice != -1) {



            buffer.delete(pozice, pozice + znacka.length());

            if (pozice < buffer.length() && buffer.charAt(pozice) == ' ') {



                buffer.deleteCharAt(pozice);
            }
        }

        buffer.append(" | ZABALENO");
        return buffer.toString();
    }
}
