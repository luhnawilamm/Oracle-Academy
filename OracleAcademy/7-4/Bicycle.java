// Bagian 7-4 - Soal 6: subclass Bicycle dari Vehicle
public class Bicycle extends Vehicle {

    private int jumlahGear;

    public Bicycle(String name, int speed, int jumlahGear) {
        super(name, speed);
        this.jumlahGear = jumlahGear;
    }

    public int getJumlahGear() {
        return jumlahGear;
    }

    public String toString() {
        return super.toString() + " (sepeda, " + jumlahGear + " gear)";
    }
}
