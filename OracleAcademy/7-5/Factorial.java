// Bagian 7-5 - Soal 3: override method toString() untuk menampilkan faktorial
public class Factorial {

    public int num = 10;

    // method getFactorial dari soal (variable factorial diinisialisasi dan loop diperbaiki)
    int getFactorial() {
        int factorial = 1;
        for (int i = num; i > 0; i--) {
            factorial *= i;
        }
        return factorial;
    }

    // menampilkan: Factorial: 10! = 1 * 2 * 3 * ... * 10 = 3628800
    public String toString() {
        StringBuilder hasil = new StringBuilder();

        hasil.append("Factorial: ").append(num).append("! = ");

        for (int i = 1; i <= num; i++) {
            hasil.append(i);
            if (i < num) {
                hasil.append(" * ");
            }
        }

        hasil.append(" = ").append(getFactorial());

        return hasil.toString();
    }

    public static void main(String[] args) {
        Factorial faktorial = new Factorial();
        System.out.println(faktorial);
    }
}
