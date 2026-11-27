// Bagian 7-4 - Soal 6: subclass Car dari Vehicle
public class Car extends Vehicle {

    private int jumlahRoda;

    public Car(String name, int speed, int jumlahRoda) {
        super(name, speed);
        this.jumlahRoda = jumlahRoda;
    }

    public int getJumlahRoda() {
        return jumlahRoda;
    }

    public String toString() {
        return super.toString() + " (mobil, " + jumlahRoda + " roda)";
    }
}
