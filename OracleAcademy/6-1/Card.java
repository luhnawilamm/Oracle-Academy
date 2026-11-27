// Bagian 6-1 - Soal 7: object Card (satu kartu remi)
public class Card {

    String suit;
    String name;
    int points;

    Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(name);
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }

    public String getSuit(int num) {
        if (num == 1) return "Spades";
        if (num == 2) return "Hearts";
        if (num == 3) return "Diamonds";
        if (num == 4) return "Clubs";
        return "Unknown";
    }

    public String getName(int num) {
        if (num == 1) return "Ace";
        if (num == 2) return "Two";
        if (num == 3) return "Three";
        if (num == 4) return "Four";
        if (num == 5) return "Five";
        if (num == 6) return "Six";
        if (num == 7) return "Seven";
        if (num == 8) return "Eight";
        if (num == 9) return "Nine";
        if (num == 10) return "Ten";
        if (num == 11) return "Jack";
        if (num == 12) return "Queen";
        if (num == 13) return "King";
        return "Joker";
    }

    public int getPoints(String name) {
        if (name.equals("Ace")) return 11;   // 7c: Ace dihitung 11 di awal
        if (name.equals("Two")) return 2;
        if (name.equals("Three")) return 3;
        if (name.equals("Four")) return 4;
        if (name.equals("Five")) return 5;
        if (name.equals("Six")) return 6;
        if (name.equals("Seven")) return 7;
        if (name.equals("Eight")) return 8;
        if (name.equals("Nine")) return 9;
        return 10; // Ten, Jack, Queen, King
    }

    public int getPoints() {
        return points;
    }

    public boolean isAce() {
        return name.equals("Ace");
    }
}
