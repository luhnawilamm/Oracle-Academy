// Bagian 5-2 - Soal 1: menguraikan pesan rahasia dari 10 angka
import java.util.Scanner;

public class PesanRahasia {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        StringBuilder pesan = new StringBuilder();

        for (int i = 1; i <= 10; i++) {

            char huruf = '?';

            // ulangi meminta input selama angkanya belum terpecahkan
            while (huruf == '?') {

                System.out.print("Masukkan angka ke-" + i + ": ");
                int angka = in.nextInt();

                switch (angka) {
                    case 1: huruf = 'D'; break;
                    case 2: huruf = 'W'; break;
                    case 3: huruf = 'E'; break;
                    case 4: huruf = 'L'; break;
                    case 5: huruf = 'H'; break;
                    case 6: huruf = 'O'; break;
                    case 7: huruf = 'R'; break;
                    default:
                        System.out.println("Angka " + angka + " belum terpecahkan, masukkan angka lain.");
                }
            }

            pesan.append(huruf);
        }

        System.out.println("Pesan yang terurai: " + pesan);

        in.close();
    }
}
