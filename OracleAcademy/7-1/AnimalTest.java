// Bagian 7-1 - Soal 3: membuat dua instance Animal dan mencetak kecepatannya
public class AnimalTest {

    public static void main(String[] args) {

        // memakai constructor tanpa parameter
        Animal animal1 = new Animal();

        // memakai constructor dengan parameter
        Animal animal2 = new Animal(120, 6, 10);

        System.out.println("Animal #1 memiliki kecepatan " + animal1.getSpeed() + " mph.");
        System.out.println("Animal #2 memiliki kecepatan " + animal2.getSpeed() + " mph.");
    }
}
