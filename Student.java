
public class Student {
    private String name;
    private String rollNo;
    private String studentClass;
    private String section;
    private String password;
    private String phone;

    public Student(String name, String rollNo, String studentClass,
                   String section, String password, String phone) {
        this.name = name;
        this.rollNo = rollNo;
        this.studentClass = studentClass;
        this.section = section;
        this.password = password;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public String getSection() {
        return section;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displayInfo() {
        System.out.println("\n--- Student Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Class: " + studentClass);
        System.out.println("Section: " + section);
        System.out.println("Phone: " + phone);
    }
}
