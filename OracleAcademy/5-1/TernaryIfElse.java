// Bagian 5-1 - Soal 1: pernyataan if/else menggunakan operator ternary
public class TernaryIfElse {

    public static void main(String[] args) {

        int x = 5;

        // bentuk if/else biasa
        boolean hasil;
        if (x <= 7) {
            hasil = true;
        } else {
            hasil = false;
        }
        System.out.println("if/else biasa : " + hasil);

        // bentuk operator ternary: (kondisi) ? nilaiJikaBenar : nilaiJikaSalah
        boolean hasilTernary = (x <= 7) ? true : false;
        System.out.println("operator ternary: " + hasilTernary);
    }
}
