// Bagian 4-2 - Soal 4/5: object class Student
public class Student {

    private String fName;
    private String lName;
    private String stuId;
    private String stuStatus;

    public Student(String fName, String lName, String stuId, String stuStatus) {
        this.fName = fName;
        this.lName = lName;
        this.stuId = stuId;
        this.stuStatus = stuStatus;
    }

    public String getfName() {
        return fName;
    }

    public String getlName() {
        return lName;
    }

    public String getStuId() {
        return stuId;
    }

    public String getStuStatus() {
        return stuStatus;
    }

    public void setfName(String fName) {
        this.fName = fName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    public void setStuId(String stuId) {
        this.stuId = stuId;
    }

    public void setStuStatus(String stuStatus) {
        this.stuStatus = stuStatus;
    }
}
