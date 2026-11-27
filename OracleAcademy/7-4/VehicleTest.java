// Bagian 7-4 - Soal 6: menguji hierarki Vehicle, Car, Bicycle, dan Convertible
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle kendaraan = new Vehicle("Kendaraan umum", 40);
        Car mobil = new Car("Toyota Avanza", 80, 4);
        Bicycle sepeda = new Bicycle("Polygon", 15, 21);
        Convertible convertible = new Convertible("Mazda MX-5", 120, 4, true);

        System.out.println(kendaraan);
        System.out.println(mobil);
        System.out.println(sepeda);
        System.out.println(convertible);

        System.out.println();
        System.out.println("Cek pewarisan (semua objek juga bertipe Vehicle):");
        Vehicle[] daftar = {kendaraan, mobil, sepeda, convertible};
        for (int i = 0; i < daftar.length; i++) {
            System.out.println("  " + daftar[i].getName() + " -> " + daftar[i].getSpeed() + " mph");
        }
    }
}
