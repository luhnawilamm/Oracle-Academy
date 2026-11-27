// Bagian 7-1 - Soal 4: class Student (nama, kredit, IP/GPA, poin mutu)
public class Student {

    private String name;
    private int credits;
    private double gpa;
    private double qualityPoints;

    public Student(String name, int credits, double qualityPoints) {
        this.name = name;
        this.credits = credits;
        this.qualityPoints = qualityPoints;
        this.gpa = hitungGpa();
    }

    // 4a: method yang mengembalikan IP saat ini (poin mutu dibagi kredit)
    public double hitungGpa() {
        if (credits == 0) {
            return 0;
        }
        return qualityPoints / credits;
    }

    // 4b: menerima kredit dan poin mutu, lalu memperbarui kredit, poin mutu, dan IP
    public void tambahKelas(int kredit, double poinMutu) {
        credits += kredit;
        qualityPoints += poinMutu;
        gpa = hitungGpa();
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public double getQualityPoints() {
        return qualityPoints;
    }

    public double getGpa() {
        return gpa;
    }

    public String toString() {
        return name + " - kredit: " + credits
                + ", poin mutu: " + qualityPoints
                + ", IP: " + gpa;
    }
}
