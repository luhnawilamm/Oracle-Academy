// Bagian 7-4 - Soal 3: menguji class Student (ubah jurusan dan hitung IP dari array nilai)
import java.util.Date;

public class StudentTest {

    public static void main(String[] args) {

        Student mahasiswa = new Student("Andi", "Budi", "Santoso", new Date(),
                "2024001", "Ilmu Komputer", "Sarjana", 2028);

        System.out.println(mahasiswa);
        System.out.println();

        // administrator mengubah jurusan
        mahasiswa.ubahJurusan("Matematika");
        System.out.println("Setelah jurusan diubah:");
        System.out.println(mahasiswa);
        System.out.println();

        // menghitung IP dari array nilai
        String[] nilai = {"A", "A-", "B+", "B", "C"};
        double ip = mahasiswa.hitungIp(nilai);

        System.out.println("Nilai: " + String.join(", ", nilai));
        System.out.println("IP mahasiswa: " + ip);
    }
}
