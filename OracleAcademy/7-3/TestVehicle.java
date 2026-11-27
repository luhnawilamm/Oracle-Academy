// Bagian 7-3 - driver class TestVehicle
public class TestVehicle {

    public static void main(String[] args) {

        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1);
        System.out.println();

        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2);
        System.out.println();

        // Soal 2: static variable diubah lewat vehicle2, tetapi berubah untuk semua instance
        vehicle2.setMake("Seer");
        System.out.println(vehicle1);
        System.out.println();
        System.out.println(vehicle2);
        System.out.println();

        // Soal 4: membuat object Engine (static nested class) bernama vehicle3
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");

        System.out.println("Vehicle number " + vehicle3.getChassisNo()
                + " is a " + vehicle3.getModel()
                + " model and has an engine capacity of "
                + Vehicle.Engine.getCapacity() + "cc");
        System.out.println();

        // Soal 1m: total mobil yang diproduksi
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);
    }
}
