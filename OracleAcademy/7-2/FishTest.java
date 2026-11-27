// Bagian 7-2 - Soal 6, 7, 8, dan 9: dua ikan, method nicestFish, dan versi variable argument
public class FishTest {

    public static void main(String[] args) {

        // Soal 6: inisialisasi 2 ikan
        Fish ikan1 = new Fish("AngelFish", 5);  // sangat ramah
        ikan1.setName("Amber");

        Fish ikan2 = new Fish("Guppy", 3);      // netral
        ikan2.setName("James");

        System.out.println(ikan1);
        System.out.println(ikan2);

        // Soal 7: membandingkan dua ikan
        Fish palingRamah = nicestFish(ikan1, ikan2);
        System.out.println();
        System.out.println("Pasangan paling ramah: " + palingRamah.getName());

        // Soal 8 dan 9: versi variable argument
        Fish ikan3 = new Fish("Goldfish", 4);
        ikan3.setName("Bubbles");

        Fish palingRamahSemua = nicestFish(ikan1, ikan2, ikan3);
        System.out.println("Paling ramah dari tiga ikan: " + palingRamahSemua.getName());
    }

    // Soal 7: menerima dua ikan, mengembalikan yang lebih ramah
    static Fish nicestFish(Fish fishA, Fish fishB) {
        if (fishA.getFriendliness() >= fishB.getFriendliness()) {
            return fishA;
        }
        return fishB;
    }

    // Soal 8: variable argument method, menerima jumlah ikan yang bervariasi
    static Fish nicestFish(Fish... daftarIkan) {
        Fish temp = daftarIkan[0];

        for (int i = 0; i < daftarIkan.length; i++) {
            if (daftarIkan[i].getFriendliness() > temp.getFriendliness()) {
                temp = daftarIkan[i];
            }
        }

        return temp;
    }
}

/*
   Soal 9: method nicestFish() mengembalikan ikan Amber karena keramahannya 5,
            lebih tinggi daripada James yang hanya 3.

   Soal 10: access modifier terbaik
     a. Data pada class Employee (nama, alamat, gaji, nomor telepon) sebaiknya
        private, dengan method getter/setter public (encapsulation), karena data
        tersebut bersifat pribadi dan tidak boleh diubah langsung dari luar class.
     b. Method penjumlahan pada class BasicMath yang juga dipakai class Algebra
        harus public, supaya bisa dipanggil dari class lain.
*/
