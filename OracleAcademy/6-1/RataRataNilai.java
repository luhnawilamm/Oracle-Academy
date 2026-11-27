// Bagian 6-1 - Soal 5: menerima 5 nilai tes, menyimpannya dalam array, lalu menghitung rata-rata
import java.util.Scanner;

public class RataRataNilai {

    public static void main(String[] args) {

        final int JUMLAH_TES = 5;

        Scanner in = new Scanner(System.in);
        int[] nilai = new int[JUMLAH_TES];

        for (int i = 0; i < JUMLAH_TES; i++) {
            System.out.print("Masukkan nilai tes ke-" + (i + 1) + " (0-100): ");
            nilai[i] = in.nextInt();
        }

        int total = 0;
        for (int i = 0; i < JUMLAH_TES; i++) {
            total += nilai[i];
        }

        double rataRata = (double) total / JUMLAH_TES;

        System.out.println("Total nilai   : " + total);
        System.out.println("Rata-rata     : " + rataRata);

        in.close();
    }
}
