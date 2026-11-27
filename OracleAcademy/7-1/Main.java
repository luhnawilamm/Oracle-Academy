// Bagian 7-1 - Soal 7 dan 8: dua kartu acak, tampilkan total poin, tawarkan kartu tambahan
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        Card[] hand = new Card[5];
        int jumlahKartu = 0;

        // Soal 7: dua kartu acak
        for (int i = 0; i < 2; i++) {
            int suitNumber = (int) (Math.random() * 4.0 + 1);
            int faceNumber = (int) (Math.random() * 13.0 + 1);
            hand[jumlahKartu] = new Card(suitNumber, faceNumber);
            jumlahKartu++;
        }

        System.out.println("Kartu Anda:");
        tampilkanHand(hand, jumlahKartu);

        // Soal 8a: total nilai poin kedua kartu
        System.out.println("Total poin: " + hitungPoin(hand, jumlahKartu));

        // Soal 8b dan 8c: terus tawarkan kartu sampai 5 kartu atau poin melebihi 21
        boolean lanjut = true;
        while (lanjut && jumlahKartu < 5 && hitungPoin(hand, jumlahKartu) <= 21) {

            System.out.print("Ingin kartu lagi? (y/n): ");
            String jawab = in.next();

            if (jawab.equalsIgnoreCase("y")) {
                int suitNumber = (int) (Math.random() * 4.0 + 1);
                int faceNumber = (int) (Math.random() * 13.0 + 1);
                hand[jumlahKartu] = new Card(suitNumber, faceNumber);
                jumlahKartu++;

                System.out.println("Kartu Anda sekarang:");
                tampilkanHand(hand, jumlahKartu);
                System.out.println("Total poin " + jumlahKartu + " kartu: " + hitungPoin(hand, jumlahKartu));
            } else {
                lanjut = false;
            }
        }

        System.out.println("Total akhir: " + hitungPoin(hand, jumlahKartu) + " poin dari " + jumlahKartu + " kartu.");

        in.close();
    }

    static void tampilkanHand(Card[] hand, int jumlahKartu) {
        for (int i = 0; i < jumlahKartu; i++) {
            System.out.println("  " + hand[i]);
        }
    }

    static int hitungPoin(Card[] hand, int jumlahKartu) {
        int total = 0;
        for (int i = 0; i < jumlahKartu; i++) {
            total += hand[i].getPoints();
        }
        return total;
    }
}
