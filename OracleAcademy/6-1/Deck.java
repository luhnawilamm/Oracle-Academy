// Bagian 6-1 - Soal 7a: object Deck (52 kartu) dengan method shuffle
public class Deck {

    Card[] cardArray = new Card[52];

    Deck() { // constructor
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;

        for (int i = 1; i <= suits; i++) {
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++) {
            System.out.println(cardArray[i]);
        }
    }

    // Soal 7a: mengacak urutan kartu dalam deck
    public void shuffle() {
        for (int i = cardArray.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            Card temp = cardArray[i];
            cardArray[i] = cardArray[j];
            cardArray[j] = temp;
        }
    }

    // mengambil kartu paling atas dari deck
    public Card draw() {
        for (int i = 0; i < cardArray.length; i++) {
            if (cardArray[i] != null) {
                Card kartu = cardArray[i];
                cardArray[i] = null;
                return kartu;
            }
        }
        return null;
    }
}
