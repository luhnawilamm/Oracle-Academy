// Bagian 7-3 - Soal 1 sampai 4: static variable, static nested class Engine, dan toString
public class Vehicle {

    // static variable
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // instance variable
    private String chassisNo;
    private String model;

    public Vehicle(String model) {
        numVehicles = numVehicles + 1;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;             // memakai this
        System.out.println("Vehicle manufactured");
    }

    // Soal 4: Engine menjadi static nested class yang extends Vehicle
    public static class Engine extends Vehicle {

        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        public Engine(String model) {
            super(model);
        }

        public static String getMake() {
            return MAKE;
        }

        public static int getCapacity() {
            return CAPACITY;
        }
    }

    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // Soal 2: mengubah static variable lewat sebuah instance
    public void setMake(String make) {
        MAKE = make;
    }

    public static String getMake() {
        return MAKE;
    }

    // Soal 1k dan 3g: menampilkan make, model, chassis, serta make dan kapasitas mesin
    public String toString() {
        String hasil = "";
        hasil += "The vehicle is manufactured by: " + MAKE + "\n";
        hasil += "The model type is " + model + "\n";
        hasil += "The chassis number is " + chassisNo + "\n";
        hasil += "The engine is manufactured by: " + Engine.getMake() + "\n";
        hasil += "The engine capacity is " + Engine.getCapacity() + "cc";
        return hasil;
    }
}
