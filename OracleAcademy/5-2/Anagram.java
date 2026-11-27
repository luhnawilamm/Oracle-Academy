// Bagian 5-2 - Soal 4: menentukan apakah satu string adalah anagram dari string lain
import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("String pertama: ");
        String pertama = in.nextLine();

        System.out.print("String kedua  : ");
        String kedua = in.nextLine();

        if (adalahAnagram(pertama, kedua)) {
            System.out.println("Kedua string adalah ANAGRAM.");
        } else {
            System.out.println("Kedua string BUKAN anagram.");
        }

        in.close();
    }

    // mengabaikan spasi dan tanda baca, serta membedakan huruf besar/kecil
    static boolean adalahAnagram(String a, String b) {
        return urutkanHuruf(a).equals(urutkanHuruf(b));
    }

    static String urutkanHuruf(String teks) {
        String hurufSaja = teks.replaceAll("[^a-zA-Z]", "").toLowerCase();
        char[] karakter = hurufSaja.toCharArray();
        Arrays.sort(karakter);
        return new String(karakter);
    }
}
