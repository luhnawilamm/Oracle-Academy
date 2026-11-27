// Bagian 7-4 - Soal 5: superclass Instrument
// Catatan: diagram UML asli hanya ada di dokumen sumber, jadi class ini disusun dari
// petunjuk soal: diskon karyawan 25%, dan harga getPrice() 15% lebih murah bila onSale.
public class Instrument {

    private String name;
    private double price;
    private boolean onSale;

    public Instrument(String name, double price) {
        this(name, price, false);
    }

    public Instrument(String name, double price, boolean onSale) {
        this.name = name;
        this.price = price;
        this.onSale = onSale;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        if (onSale) {
            return price * 0.85;    // 15% lebih murah
        }
        return price;
    }

    // diskon karyawan 25% dari harga alat (75% dari harga)
    public double getEmployeePrice() {
        return price * 0.75;
    }

    public void setOnSale(boolean onSale) {
        this.onSale = onSale;
    }

    public String toString() {
        return name + " - harga: $" + getPrice();
    }
}
