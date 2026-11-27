// Bagian 4-2 - Soal 5: driver class yang membuat object Student dan mencetaknya ke layar
public class StudentDriver {

    public static void main(String[] args) {

        Student student1 = new Student("Lisa", "Palombo", "123456789", "Active");

        System.out.println("Student Name: " + student1.getfName() + " " + student1.getlName());
        System.out.println("Student ID: " + student1.getStuId());
        System.out.println("Student Status: " + student1.getStuStatus());
    }
}
