// Bagian 7-4 - Soal 6: superclass Vehicle
// Catatan: kode asli soal ini berupa isian rumpang pada dokumen sumber yang tidak
// ikut terunduh (hanya berupa gambar di dokumen asli), jadi class disusun ulang
// mengikuti pola hierarki yang diminta: Vehicle <- Car, Vehicle <- Bicycle, Car <- Convertible.
public class Vehicle {

    private String name;
    private int speed;

    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public String toString() {
        return name + " bergerak dengan kecepatan " + speed + " mph";
    }
}
