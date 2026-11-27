// Bagian 4-1 - Soal 3: versi GalToLit yang meminta input jumlah galon dari pengguna
import java.util.Locale;
import java.util.Scanner;

public class GalToLitInput {

    public static void main(String[] args) {

        // declare variables
        double gallons = 0;
        double liters = 0;

        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);   // desimal ditulis dengan titik, contoh 10.5

        // minta pengguna memasukkan jumlah galon
        System.out.print("Masukkan jumlah galon: ");
        gallons = in.nextDouble();

        // add your calculation here
        liters = gallons * 3.785;

        // output the result to user
        System.out.println(gallons + " gallons equals " + liters + " liters");

        in.close();
    }
}
