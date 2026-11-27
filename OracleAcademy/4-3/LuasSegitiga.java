// Bagian 4-3 - Soal 1: menghitung luas segitiga  A = (1/2) x b x h
import java.util.Locale;
import java.util.Scanner;

public class LuasSegitiga {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);   // desimal ditulis dengan titik, contoh 10.5

        System.out.print("Masukkan alas segitiga  : ");
        double b = in.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double h = in.nextDouble();

        double A = (1.0 / 2.0) * b * h;

        System.out.println("Luas segitiga = " + A);

        in.close();
    }
}
