
public class Teacher {
    private String name;
    private String teacherID;
    private String subject;
    private String email;
    private String password;

    public Teacher(String name, String teacherID, String subject,
                   String email, String password) {
        this.name = name;
        this.teacherID = teacherID;
        this.subject = subject;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getTeacherID() {
        return teacherID;
    }

    public String getSubject() {
        return subject;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void displayInfo() {
        System.out.println("\n--- Teacher Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Teacher ID: " + teacherID);
        System.out.println("Subject: " + subject);
        System.out.println("Email: " + email);
    }
}
