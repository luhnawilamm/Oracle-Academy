// Bagian 7-4 - Soal 3: subclass Student dari class Person
import java.util.Date;

public class Student extends Person {

    private String nim;
    private double ip;
    private String jurusan;
    private String gelar;
    private int tahunLulus;

    public Student(String firstName, String middleName, String lastName, Date dateOfBirth,
                   String nim, String jurusan, String gelar, int tahunLulus) {
        super(firstName, middleName, lastName, dateOfBirth);
        this.nim = nim;
        this.jurusan = jurusan;
        this.gelar = gelar;
        this.tahunLulus = tahunLulus;
        this.ip = 0;
    }

    public String getNim() {
        return nim;
    }

    public double getIp() {
        return ip;
    }

    public String getJurusan() {
        return jurusan;
    }

    public String getGelar() {
        return gelar;
    }

    public int getTahunLulus() {
        return tahunLulus;
    }

    // administrator dapat mengubah jurusan seorang mahasiswa
    public void ubahJurusan(String jurusanBaru) {
        this.jurusan = jurusanBaru;
    }

    // menghitung IP dari array nilai, memakai tabel konversi nilai
    public double hitungIp(String[] nilai) {
        double totalPoin = 0;

        for (int i = 0; i < nilai.length; i++) {
            totalPoin += poinNilai(nilai[i]);
        }

        if (nilai.length == 0) {
            ip = 0;
        } else {
            ip = totalPoin / nilai.length;
        }

        return ip;
    }

    private double poinNilai(String nilai) {
        if (nilai.equals("A")) return 4.0;
        if (nilai.equals("A-")) return 3.67;
        if (nilai.equals("B+")) return 3.33;
        if (nilai.equals("B")) return 3.0;
        if (nilai.equals("B-")) return 2.67;
        if (nilai.equals("C+")) return 2.33;
        if (nilai.equals("C")) return 2.0;
        if (nilai.equals("D")) return 1.0;
        if (nilai.equals("F")) return 0.0;
        return 0.0;
    }

    public String toString() {
        return "Nama: " + getName()
                + "\nNIM: " + nim
                + "\nJurusan: " + jurusan
                + "\nGelar: " + gelar
                + "\nTahun lulus: " + tahunLulus
                + "\nIP: " + ip;
    }
}
