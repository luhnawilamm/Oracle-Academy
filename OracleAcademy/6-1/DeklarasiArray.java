// Bagian 6-1 - Soal 1 dan 2: deklarasi array satu dan dua dimensi
public class DeklarasiArray {

    public static void main(String[] args) {

        // deklarasi umum pada lembar praktik
        int[] score = new int[9];          // array 1 dimensi berisi 9 nilai
        float[][] price = new float[10][3]; // array 2 dimensi 10 baris x 3 kolom

        // Soal 1: array 2 dimensi bertipe long bernama matrix, 4 baris x 3 kolom, semua nilai 5
        long[][] matrix = new long[4][3];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = 5;
            }
        }

        // Soal 2: array byte 1 dimensi bernama values berukuran 10, semua entri berisi 1
        byte[] values = new byte[10];
        for (int i = 0; i < values.length; i++) {
            values[i] = 1;
        }

        System.out.println("Isi matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Isi values:");
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + " ");
        }
        System.out.println();
    }
}
