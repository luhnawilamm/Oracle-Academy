// Bagian 7-4 - Soal 5: subclass Guitar dari StringInstrument
public class Guitar extends StringInstrument {

    private String type;   // contoh: acoustic atau electric

    public Guitar(String name, double price, boolean onSale, int numberOfStrings, String type) {
        super(name, price, onSale, numberOfStrings);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String toString() {
        return super.toString() + " tipe " + type;
    }
}
