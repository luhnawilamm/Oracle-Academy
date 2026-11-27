// Bagian 7-4 - Soal 6: subclass Convertible dari Car
public class Convertible extends Car {

    private boolean atapTerbuka;

    public Convertible(String name, int speed, int jumlahRoda, boolean atapTerbuka) {
        super(name, speed, jumlahRoda);
        this.atapTerbuka = atapTerbuka;
    }

    public boolean isAtapTerbuka() {
        return atapTerbuka;
    }

    public String toString() {
        return super.toString() + " - atap " + (atapTerbuka ? "terbuka" : "tertutup");
    }
}
