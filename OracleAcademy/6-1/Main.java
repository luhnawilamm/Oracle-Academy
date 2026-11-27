// Bagian 6-1 - Soal 7: program blackjack sederhana (player vs dealer)
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        Deck deck = new Deck();

        // 7a: verifikasi deck sudah diacak
        deck.shuffle();

        Hand player = new Hand();
        Hand dealer = new Hand();

        // 7b: bagikan 2 kartu ke pemain
        player.add(deck.draw());
        player.add(deck.draw());

        System.out.println("Kartu Anda:");
        player.print();
        System.out.println("Total poin Anda: " + player.getPoints());

        // 7b: tanyakan apakah pemain ingin kartu lagi (maksimal 5 kartu / 21 poin)
        boolean ambilLagi = true;
        while (ambilLagi && player.getJumlahKartu() < 5 && player.getPoints() < 21) {

            System.out.print("Ingin kartu lagi? (y/n): ");
            String jawab = in.next();

            if (jawab.equalsIgnoreCase("y")) {
                player.add(deck.draw());
                System.out.println("Kartu Anda sekarang:");
                player.print();
                System.out.println("Total poin Anda: " + player.getPoints());
            } else {
                ambilLagi = false;
            }
        }

        System.out.println("Total akhir poin Anda: " + player.getPoints());

        // 7d: dealer mengambil kartu sampai poin 16 atau lebih
        while (dealer.getPoints() < 16) {
            dealer.add(deck.draw());
        }

        System.out.println();
        System.out.println("Kartu Dealer:");
        dealer.print();
        System.out.println("Total poin Dealer: " + dealer.getPoints());

        System.out.println();
        if (player.getPoints() > 21) {
            System.out.println("Anda melebihi 21. Dealer menang.");
        } else if (dealer.getPoints() > 21) {
            System.out.println("Dealer melebihi 21. Anda menang!");
        } else if (player.getPoints() > dealer.getPoints()) {
            System.out.println("Anda menang!");
        } else if (player.getPoints() < dealer.getPoints()) {
            System.out.println("Dealer menang.");
        } else {
            System.out.println("Seri.");
        }

        in.close();
    }
}
