// Bagian 7-2 - Soal 1, 2, 3 dan 5: class Fish dengan dua constructor, nama, jenis, dan keramahan
public class Fish {

    private String name;
    private String typeOfFish;
    private int friendliness;

    // Soal 2: constructor tanpa argument
    public Fish() {
        typeOfFish = "Unknown";
        friendliness = 3;
    }

    // Soal 3: constructor dengan sebuah String t dan integer f
    public Fish(String t, int f) {
        typeOfFish = t;
        friendliness = f;
    }

    // Soal 5: mengembalikan tingkat keramahan ikan
    public int getFriendliness() {
        return friendliness;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTypeOfFish() {
        return typeOfFish;
    }

    public String toString() {
        return (name == null ? "(tanpa nama)" : name) + " - " + typeOfFish
                + ", keramahan: " + friendliness;
    }
}
