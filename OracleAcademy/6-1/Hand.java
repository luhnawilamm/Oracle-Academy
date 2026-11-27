// Bagian 6-1 - Soal 7b/7c: object Hand berisi maksimal 5 referensi Card
public class Hand {

    Card[] cards = new Card[5];
    int jumlahKartu = 0;

    public void add(Card kartu) {
        if (jumlahKartu < 5) {
            cards[jumlahKartu] = kartu;
            jumlahKartu++;
        }
    }

    public int getJumlahKartu() {
        return jumlahKartu;
    }

    // 7c: Ace dihitung 11 di awal, jika total lebih dari 21 Ace dihitung 1
    public int getPoints() {
        int total = 0;
        int jumlahAce = 0;

        for (int i = 0; i < jumlahKartu; i++) {
            total += cards[i].getPoints();
            if (cards[i].isAce()) {
                jumlahAce++;
            }
        }

        while (total > 21 && jumlahAce > 0) {
            total -= 10;
            jumlahAce--;
        }

        return total;
    }

    public void print() {
        for (int i = 0; i < jumlahKartu; i++) {
            System.out.println("  " + cards[i]);
        }
    }
}
