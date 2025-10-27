import java.util.Scanner;

//Zenbakia bakoitia ala bikoitia zehazte nduen programa//
public class Zenbakia {
    public static String bakoitiaAlaBikoitia(int zenbakia) {
        if (zenbakia % 2 == 0) {
            return "Bikoitia";
        } else {
            return "Bakoitia";
        }
    }

    /**
     * Programa nagusia
     */
    public static void main(String[] args) {
        Scanner irakur_var = new Scanner(System.in);

        System.out.println("=== ZENBAKI BAKOITIA/BIKOITIA ==");
        System.out.print("Sartu zenbaki oso bat: ");
        int zenbakia = irakur_var.nextInt();
         irakur_var.close();
        if (zenbakia >= 0) {
            String emaitza = bakoitiaAlaBikoitia(zenbakia);
            System.out.println(zenbakia + " zenbakia " + emaitza + " da.");
        } else {
            System.out.println("ERROR: Zenbaki oso bat sartu behar duzu!");
        }
    }
}
