// Bagian 6-1 - Soal 6: menu operasi matriks (jumlah, kurang, kali) menggunakan method
import java.util.Scanner;

public class MatriksMenu {

    static final int BARIS = 3;
    static final int KOLOM = 3;

    static int[][] matriksA = new int[BARIS][KOLOM];
    static int[][] matriksB = new int[BARIS][KOLOM];

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = in.nextInt();

            switch (pilihan) {
                case 1:
                    matriksA = bacaMatriks("A");
                    break;
                case 2:
                    matriksB = bacaMatriks("B");
                    break;
                case 3:
                    System.out.println("Hasil A + B:");
                    tampilkanMatriks(tambah(matriksA, matriksB));
                    break;
                case 4:
                    System.out.println("Hasil A - B:");
                    tampilkanMatriks(kurang(matriksA, matriksB));
                    break;
                case 5:
                    System.out.println("Hasil A * B:");
                    tampilkanMatriks(kali(matriksA, matriksB));
                    break;
                case 6:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

            System.out.println();

        } while (pilihan != 6);
    }

    static void tampilkanMenu() {
        System.out.println("a. Masukkan Matriks A");
        System.out.println("b. Masukkan Matriks B");
        System.out.println("c. Tampilkan A + B");
        System.out.println("d. Tampilkan A - B");
        System.out.println("e. Tampilkan A * B");
        System.out.println("f. Keluar");
    }

    static int[][] bacaMatriks(String nama) {
        int[][] matriks = new int[BARIS][KOLOM];
        System.out.println("Masukkan elemen matriks " + nama + " (" + BARIS + "x" + KOLOM + "):");
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                matriks[i][j] = in.nextInt();
            }
        }
        return matriks;
    }

    static int[][] tambah(int[][] a, int[][] b) {
        int[][] hasil = new int[BARIS][KOLOM];
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }

    static int[][] kurang(int[][] a, int[][] b) {
        int[][] hasil = new int[BARIS][KOLOM];
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                hasil[i][j] = a[i][j] - b[i][j];
            }
        }
        return hasil;
    }

    static int[][] kali(int[][] a, int[][] b) {
        int[][] hasil = new int[BARIS][KOLOM];
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                int jumlah = 0;
                for (int k = 0; k < KOLOM; k++) {
                    jumlah += a[i][k] * b[k][j];
                }
                hasil[i][j] = jumlah;
            }
        }
        return hasil;
    }

    static void tampilkanMatriks(int[][] matriks) {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println();
        }
    }
}
