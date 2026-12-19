
public class Attendance {
    private String rollNo;
    private String date;
    private String status;

    public Attendance(String rollNo, String date, String status) {
        this.rollNo = rollNo;
        this.date = date;
        this.status = status;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public void displayAttendance() {
        System.out.println("Roll No: " + rollNo
                + " | Date: " + date
                + " | Status: " + status);
    }
}
