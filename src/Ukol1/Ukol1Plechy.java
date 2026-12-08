package Ukol1;
import java.util.ArrayList;

public class Ukol1Plechy {
    public static void main(String[] args) {
        ArrayList<String> plechy = new ArrayList<>();
    // je jich 7 na 6 indexech
        plechy.add("Perníčky");
        plechy.add("Připálené");
        plechy.add("Rohlíčky");
        plechy.add("Vosí hnízda");
        plechy.add("Mňam Mňam") ;
        plechy.add("Zkušební várka");
        plechy.add("Připálené");

        plechy.add(1, "Linecké");
        plechy.set(plechy.size() - 1, "Kokosky");
        plechy.removeIf("Připálené"::equals);
        int plechySize = plechy.size();
        System.out.println("Seznam plechů: " + plechy);
        System.out.println("Počet plechů: " + plechySize);
    }
}
