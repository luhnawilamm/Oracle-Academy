// Bagian 5-1 - Soal 6: tulis ulang program pembebasan ujian akhir dengan hanya SATU pernyataan if
import java.util.Locale;
import java.util.Scanner;

public class FinalExam {

    public static void main(String[] args) {

        double average;
        int daysAbsent;
        boolean exempt = false;

        Scanner reader = new Scanner(System.in);
        reader.useLocale(Locale.US);   // desimal ditulis dengan titik, contoh 10.5

        System.out.println("This program will determine if you can get out of the final exam.");
        System.out.println("Please answer the following questions.");
        System.out.println("What is your average in the class?");
        average = reader.nextDouble();
        System.out.println("How class lectures have you missed?");
        daysAbsent = reader.nextInt();

        // dua kondisi sebelumnya digabung menjadi satu pernyataan if
        if ((average >= 90 && daysAbsent <= 3) || (average >= 80 && daysAbsent <= 0)) {
            exempt = true;
        }

        if (exempt) {
            System.out.println("Congratulations! You are exempt from the final exam.");
        } else {
            System.out.println("You are not exempt from the final exam.");
        }

        reader.close();
    }
}
