// Bagian 5-1 - Soal 7: menghitung jumlah ember cat dan kombinasi ember termurah
import java.util.Locale;
import java.util.Scanner;

public class EmberCat {

    public static void main(String[] args) {

        final double LUAS_EMBER_5L = 1500;  // kaki persegi
        final double LUAS_EMBER_1L = 300;   // kaki persegi
        final double HARGA_EMBER_5L = 15;   // dolar
        final double HARGA_EMBER_1L = 4;    // dolar

        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);   // desimal ditulis dengan titik, contoh 10.5

        System.out.print("Tinggi ruangan (kaki) : ");
        double tinggi = in.nextDouble();
        System.out.print("Panjang ruangan (kaki): ");
        double panjang = in.nextDouble();
        System.out.print("Lebar ruangan (kaki)  : ");
        double lebar = in.nextDouble();

        // dinding (4 sisi) + langit-langit, lantai tidak dicat
        double luas = 2 * (tinggi * panjang) + 2 * (tinggi * lebar) + (panjang * lebar);

        // jumlah ember minimum yang dibutuhkan: 5 liter dulu, sisanya 1 liter
        int ember5Minimum = (int) Math.floor(luas / LUAS_EMBER_5L);
        double sisa = luas - (ember5Minimum * LUAS_EMBER_5L);
        int ember1Minimum = (int) Math.ceil(sisa / LUAS_EMBER_1L);

        // kombinasi termurah: coba semua jumlah ember 1 liter yang mungkin
        int maksEmber1 = (int) Math.ceil(luas / LUAS_EMBER_1L);
        int terbaik5 = 0;
        int terbaik1 = 0;
        double biayaTermurah = Double.MAX_VALUE;

        for (int ember1 = 0; ember1 <= maksEmber1; ember1++) {
            double sisaLuas = luas - (ember1 * LUAS_EMBER_1L);
            int ember5 = sisaLuas > 0 ? (int) Math.ceil(sisaLuas / LUAS_EMBER_5L) : 0;
            double biaya = (ember5 * HARGA_EMBER_5L) + (ember1 * HARGA_EMBER_1L);
            if (biaya < biayaTermurah) {
                biayaTermurah = biaya;
                terbaik5 = ember5;
                terbaik1 = ember1;
            }
        }

        System.out.println();
        System.out.println("Luas yang harus dicat: " + luas + " kaki persegi");
        System.out.println("Jumlah ember yang dibutuhkan : "
                + ember5Minimum + " ember 5 liter + " + ember1Minimum + " ember 1 liter");
        System.out.println("Jumlah ember optimal yang harus dibeli : "
                + terbaik5 + " ember 5 liter + " + terbaik1 + " ember 1 liter");
        System.out.println("Total biaya: $" + biayaTermurah);

        in.close();
    }
}
