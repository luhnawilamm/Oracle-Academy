// Bagian 7-1 - Soal 5 dan 6: tiga instance Student, lalu menambah kredit dan poin mutu Ari Samala
public class StudentTest {

    public static void main(String[] args) {

        // Soal 5
        Student mary = new Student("Mary Jones", 14, 46);
        Student john = new Student("John Stiner", 60, 173);
        Student ari = new Student("Ari Samala", 31, 69);

        System.out.println("== Sebelum ditambah ==");
        System.out.println(mary);
        System.out.println(john);
        System.out.println(ari);

        // Soal 6: Ari Samala mendapat 13 kredit dan 52 poin mutu
        ari.tambahKelas(13, 52);

        System.out.println();
        System.out.println("== Setelah Ari Samala ditambah 13 kredit dan 52 poin mutu ==");
        System.out.println(ari);
    }
}
