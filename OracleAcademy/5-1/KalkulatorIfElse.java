// Bagian 5-1 - Soal 2: versi tulis ulang dari KalkulatorSwitch menggunakan logika if/else
import java.util.Locale;
import java.util.Scanner;

public class KalkulatorIfElse {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        in.useLocale(Locale.US);   // desimal ditulis dengan titik, contoh 10.5

        System.out.print("Masukkan bilangan pertama : ");
        double a = in.nextDouble();

        System.out.print("Masukkan bilangan kedua   : ");
        double b = in.nextDouble();

        System.out.print("Masukkan operator (*, +, /, %, -): ");
        String operator = in.next();

        double hasil = 0;

        if (operator.equals("*")) {
            hasil = a * b;
        } else if (operator.equals("+")) {
            hasil = a + b;
        } else if (operator.equals("/")) {
            hasil = a / b;
        } else if (operator.equals("%")) {
            hasil = a % b;
        } else if (operator.equals("-")) {
            hasil = a - b;
        } else {
            System.out.println("Operator tidak dikenal: " + operator);
            in.close();
            return;
        }

        System.out.println(a + " " + operator + " " + b + " = " + hasil);

        in.close();
    }
}
