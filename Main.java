
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Teacher> teachers = new ArrayList<>();
    static ArrayList<Attendance> attendanceList = new ArrayList<>();
    static ArrayList<Result> results = new ArrayList<>();
    static ArrayList<Notice> notices = new ArrayList<>();

    public static void main(String[] args) {

        // Sample accounts for testing
        students.add(new Student(
                "Ali Khan", "S001", "10", "A",
                "student123", "03001234567"));

        teachers.add(new Teacher(
                "Ahmed Khan", "T001", "Mathematics",
                "teacher@school.com", "teacher123"));

        notices.add(new Notice(
                "Welcome",
                "Welcome to the Student Management System.",
                "19-12-2026"));

        System.out.println("==================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        while (true) {
            System.out.println("\n1. Admin Login");
            System.out.println("2. Teacher Login");
            System.out.println("3. Student Login");
            System.out.println("4. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    adminLogin();
                    break;

                case 2:
                    teacherLogin();
                    break;

                case 3:
                    studentLogin();
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Input validation
    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    // ADMIN LOGIN
    static void adminLogin() {

        System.out.println("\n--- ADMIN LOGIN ---");

        String email = readText("Enter email: ");
        String password = readText("Enter password: ");

        if (email.equals("admin@school.com")
                && password.equals("admin123")) {

            System.out.println("\nAdmin login successful!");
            adminDashboard();

        } else {
            System.out.println("Incorrect email or password.");
        }
    }

    // TEACHER LOGIN
    static void teacherLogin() {

        System.out.println("\n--- TEACHER LOGIN ---");

        String id = readText("Enter Teacher ID: ");
        String password = readText("Enter password: ");

        for (Teacher teacher : teachers) {

            if (teacher.getTeacherID().equalsIgnoreCase(id)
                    && teacher.getPassword().equals(password)) {

                System.out.println("\nWelcome " + teacher.getName());
                teacherDashboard(teacher);
                return;
            }
        }

        System.out.println("Invalid teacher ID or password.");
    }

    // STUDENT LOGIN
    static void studentLogin() {

        System.out.println("\n--- STUDENT LOGIN ---");

        String rollNo = readText("Enter Roll Number: ");
        String password = readText("Enter password: ");

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(rollNo)
                    && student.getPassword().equals(password)) {

                System.out.println("\nWelcome " + student.getName());
                studentDashboard(student);
                return;
            }
        }

        System.out.println("Invalid roll number or password.");
    }

    // ADMIN DASHBOARD
    static void adminDashboard() {

        while (true) {

            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Add Teacher");
            System.out.println("6. View Teachers");
            System.out.println("7. Manage Notices");
            System.out.println("8. Dashboard Summary");
            System.out.println("9. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    addTeacher();
                    break;

                case 6:
                    viewTeachers();
                    break;

                case 7:
                    addNotice();
                    break;

                case 8:
                    dashboardSummary();
                    break;

                case 9:
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ADD STUDENT
    static void addStudent() {

        System.out.println("\n--- ADD NEW STUDENT ---");

        String name = readText("Student Name: ");
        String rollNo = readText("Roll Number: ");

        if (findStudent(rollNo) != null) {
            System.out.println("This roll number already exists.");
            return;
        }

        String studentClass = readText("Class: ");
        String section = readText("Section: ");
        String password = readText("Password: ");
        String phone = readText("Phone Number: ");

        Student student = new Student(
                name, rollNo, studentClass,
                section, password, phone);

        students.add(student);

        System.out.println("Student added successfully!");
    }

    // VIEW STUDENTS
    static void viewStudents() {

        System.out.println("\n--- STUDENT LIST ---");

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.displayInfo();
        }
    }

    // SEARCH STUDENT
    static void searchStudent() {

        String rollNo = readText("Enter student Roll Number: ");

        Student student = findStudent(rollNo);

        if (student != null) {
            student.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    // FIND STUDENT
    static Student findStudent(String rollNo) {

        for (Student student : students) {

            if (student.getRollNo().equalsIgnoreCase(rollNo)) {
                return student;
            }
        }

        return null;
    }

    // DELETE STUDENT
    static void deleteStudent() {

        String rollNo = readText("Enter Roll Number to delete: ");

        Student student = findStudent(rollNo);

        if (student != null) {

            students.remove(student);

            attendanceList.removeIf(
                    a -> a.getRollNo().equalsIgnoreCase(rollNo));

            results.removeIf(
                    r -> r.getRollNo().equalsIgnoreCase(rollNo));

            System.out.println("Student deleted successfully!");

        } else {
            System.out.println("Student not found.");
        }
    }

    // ADD TEACHER
    static void addTeacher() {

        System.out.println("\n--- ADD TEACHER ---");

        String name = readText("Teacher Name: ");
        String id = readText("Teacher ID: ");

        for (Teacher teacher : teachers) {
            if (teacher.getTeacherID().equalsIgnoreCase(id)) {
                System.out.println("Teacher ID already exists.");
                return;
            }
        }

        String subject = readText("Subject: ");
        String email = readText("Email: ");
        String password = readText("Password: ");

        teachers.add(new Teacher(
                name, id, subject, email, password));

        System.out.println("Teacher added successfully!");
    }

    // VIEW TEACHERS
    static void viewTeachers() {

        System.out.println("\n--- TEACHER LIST ---");

        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
            return;
        }

        for (Teacher teacher : teachers) {
            teacher.displayInfo();
        }
    }

    // ADD NOTICE
    static void addNotice() {

        System.out.println("\n--- CREATE NOTICE ---");

        String title = readText("Notice Title: ");
        String message = readText("Notice Message: ");
        String date = readText("Date: ");

        notices.add(new Notice(title, message, date));

        System.out.println("Notice published successfully!");
    }

    // DASHBOARD SUMMARY
    static void dashboardSummary() {

        System.out.println("\n--- DASHBOARD SUMMARY ---");

        System.out.println("Total Students: " + students.size());
        System.out.println("Total Teachers: " + teachers.size());
        System.out.println("Attendance Records: " + attendanceList.size());
        System.out.println("Total Results: " + results.size());
        System.out.println("Total Notices: " + notices.size());
    }

    // TEACHER DASHBOARD
    static void teacherDashboard(Teacher teacher) {

        while (true) {

            System.out.println("\n========== TEACHER DASHBOARD ==========");
            System.out.println("1. View My Profile");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. Enter Student Marks");
            System.out.println("5. View Notices");
            System.out.println("6. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    teacher.displayInfo();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    markAttendance();
                    break;

                case 4:
                    enterMarks();
                    break;

                case 5:
                    viewNotices();
                    break;

                case 6:
                    System.out.println("Teacher logged out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // MARK ATTENDANCE
    static void markAttendance() {

        System.out.println("\n--- MARK ATTENDANCE ---");

        String rollNo = readText("Student Roll Number: ");

        if (findStudent(rollNo) == null) {
            System.out.println("Student not found.");
            return;
        }

        String date = readText("Date (DD-MM-YYYY): ");

        System.out.println("1. Present");
        System.out.println("2. Absent");
        System.out.println("3. Leave");

        int choice = readInt("Select attendance status: ");

        String status;

        switch (choice) {
            case 1:
                status = "Present";
                break;
            case 2:
                status = "Absent";
                break;
            case 3:
                status = "Leave";
                break;
            default:
                System.out.println("Invalid attendance choice.");
                return;
        }

        for (Attendance a : attendanceList) {
            if (a.getRollNo().equalsIgnoreCase(rollNo)
                    && a.getDate().equals(date)) {
                System.out.println("Attendance already recorded for this date.");
                return;
            }
        }

        attendanceList.add(new Attendance(rollNo, date, status));

        System.out.println("Attendance marked successfully!");
    }

    // ENTER MARKS
    static void enterMarks() {

        System.out.println("\n--- ENTER STUDENT MARKS ---");

        String rollNo = readText("Student Roll Number: ");

        if (findStudent(rollNo) == null) {
            System.out.println("Student not found.");
            return;
        }

        String subject = readText("Subject: ");

        double total = readInt("Total Marks: ");
        double marks = readInt("Obtained Marks: ");

        if (total <= 0 || marks < 0 || marks > total) {
            System.out.println("Invalid marks. Please try again.");
            return;
        }

        results.add(new Result(rollNo, subject, marks, total));

        System.out.println("Marks entered successfully!");
    }

    // STUDENT DASHBOARD
    static void studentDashboard(Student student) {

        while (true) {

            System.out.println("\n========== STUDENT DASHBOARD ==========");
            System.out.println("1. My Profile");
            System.out.println("2. My Attendance");
            System.out.println("3. My Results");
            System.out.println("4. View Notices");
            System.out.println("5. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    student.displayInfo();
                    break;

                case 2:
                    viewMyAttendance(student);
                    break;

                case 3:
                    viewMyResults(student);
                    break;

                case 4:
                    viewNotices();
                    break;

                case 5:
                    System.out.println("Student logged out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // STUDENT ATTENDANCE
    static void viewMyAttendance(Student student) {

        System.out.println("\n--- MY ATTENDANCE ---");

        int total = 0;
        int present = 0;

        for (Attendance a : attendanceList) {

            if (a.getRollNo().equalsIgnoreCase(student.getRollNo())) {

                a.displayAttendance();
                total++;

                if (a.getStatus().equals("Present")) {
                    present++;
                }
            }
        }

        if (total == 0) {
            System.out.println("No attendance records found.");
            return;
        }

        double percentage = (present * 100.0) / total;

        System.out.printf("Attendance Percentage: %.2f%%\n", percentage);
    }

    // STUDENT RESULTS
    static void viewMyResults(Student student) {

        System.out.println("\n--- MY RESULTS ---");

        boolean found = false;

        for (Result result : results) {

            if (result.getRollNo().equalsIgnoreCase(student.getRollNo())) {
                result.displayResult();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No results available.");
        }
    }

    // VIEW NOTICES
    static void viewNotices() {

        System.out.println("\n--- SCHOOL NOTICE BOARD ---");

        if (notices.isEmpty()) {
            System.out.println("No notices available.");
            return;
        }

        for (Notice notice : notices) {
            notice.displayNotice();
        }
    }
}
