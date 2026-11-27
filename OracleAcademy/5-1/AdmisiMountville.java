// Bagian 5-1 - Soal 5: seleksi penerimaan mahasiswa Mountville University
import java.util.Locale;
import java.util.Scanner;

public class AdmisiMountville {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);   // desimal ditulis dengan titik, contoh 10.5

        System.out.print("Apakah Anda valedictorian atau salutatorian? (y/n): ");
        String jawab = in.next();
        boolean valedictorian = jawab.equalsIgnoreCase("y");

        System.out.print("Jumlah siswa di sekolah Anda: ");
        int jumlahSiswa = in.nextInt();

        System.out.print("Nilai GPA Anda: ");
        double gpa = in.nextDouble();

        System.out.print("Skor SAT Anda: ");
        int sat = in.nextInt();

        boolean diterima = false;

        if (valedictorian && jumlahSiswa >= 1400) {
            diterima = true;
        } else if (gpa >= 4.0 && sat >= 1100) {
            diterima = true;
        } else if (gpa >= 3.5 && sat >= 1300) {
            diterima = true;
        } else if (gpa >= 3.0 && sat >= 1500) {
            diterima = true;
        }

        if (diterima) {
            System.out.println("Selamat! Anda DITERIMA di Mountville University.");
        } else {
            System.out.println("Maaf, Anda TIDAK diterima di Mountville University.");
        }

        in.close();
    }
}
