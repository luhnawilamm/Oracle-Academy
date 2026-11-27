// Bagian 7-1 - Soal 1: class Shape sederhana (bangun datar dua dimensi)
public class Shape {

    private int numSides;
    private boolean regular;

    // constructor tanpa parameter
    public Shape() {
        this.numSides = 0;
        this.regular = false;
    }

    // constructor dengan parameter
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    public int getNumSides() {
        return numSides;
    }

    public void setNumSides(int numSides) {
        this.numSides = numSides;
    }

    public boolean isRegular() {
        return regular;
    }

    public void setRegular(boolean regular) {
        this.regular = regular;
    }

    public static void main(String[] args) {
        Shape bentuk1 = new Shape();
        System.out.println("Bentuk 1: jumlah sisi = " + bentuk1.getNumSides()
                + ", beraturan = " + bentuk1.isRegular());

        Shape bentuk2 = new Shape(3, true);
        System.out.println("Bentuk 2: jumlah sisi = " + bentuk2.getNumSides()
                + ", beraturan = " + bentuk2.isRegular());
    }
}
