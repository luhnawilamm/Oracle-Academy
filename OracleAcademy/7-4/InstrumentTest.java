// Bagian 7-4 - Soal 5: menguji hierarki Instrument - StringInstrument - Guitar
public class InstrumentTest {

    public static void main(String[] args) {

        Instrument piano = new Instrument("Piano", 2000);
        StringInstrument biola = new StringInstrument("Biola", 800, 4);
        Guitar gitar = new Guitar("Gitar Akustik", 500, true, 6, "acoustic");

        System.out.println(piano);
        System.out.println(biola);
        System.out.println(gitar);
        System.out.println();

        // gitar sedang onSale, jadi harganya 15% lebih murah dari 500
        System.out.println("Harga gitar (onSale)     : $" + gitar.getPrice());
        System.out.println("Harga gitar untuk karyawan: $" + gitar.getEmployeePrice());
    }
}
