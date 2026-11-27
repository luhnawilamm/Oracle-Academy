// Bagian 4-3 - Soal 3: jumlah bus (kapasitas 45, harus penuh) dan jumlah orang yang naik van
import java.util.Scanner;

public class BusDanVan {

    public static void main(String[] args) {

        final int KAPASITAS_BUS = 45;

        Scanner in = new Scanner(System.in);

        System.out.print("Jumlah orang yang mendaftar: ");
        int pendaftar = in.nextInt();

        int bus = pendaftar / KAPASITAS_BUS;
        int van = pendaftar % KAPASITAS_BUS;

        System.out.println("Jumlah bus yang diperlukan : " + bus);
        System.out.println("Jumlah orang yang naik van: " + van);

        in.close();
    }
}
