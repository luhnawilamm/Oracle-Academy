// Bagian 7-4 - Soal 5: subclass StringInstrument dari Instrument
public class StringInstrument extends Instrument {

    private int numberOfStrings;

    public StringInstrument(String name, double price, int numberOfStrings) {
        super(name, price);
        this.numberOfStrings = numberOfStrings;
    }

    public StringInstrument(String name, double price, boolean onSale, int numberOfStrings) {
        super(name, price, onSale);
        this.numberOfStrings = numberOfStrings;
    }

    public int getNumberOfStrings() {
        return numberOfStrings;
    }

    public void setNumberOfStrings(int numberOfStrings) {
        this.numberOfStrings = numberOfStrings;
    }

    public String toString() {
        return super.toString() + " (" + numberOfStrings + " senar)";
    }
}
