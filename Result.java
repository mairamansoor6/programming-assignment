
public class Result {
    private String rollNo;
    private String subject;
    private double marks;
    private double totalMarks;

    public Result(String rollNo, String subject,
                  double marks, double totalMarks) {
        this.rollNo = rollNo;
        this.subject = subject;
        this.marks = marks;
        this.totalMarks = totalMarks;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public double getMarks() {
        return marks;
    }

    public double getTotalMarks() {
        return totalMarks;
    }

    public String getGrade() {
        double percentage = (marks / totalMarks) * 100;

        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "Fail";
    }

    public void displayResult() {
        System.out.println("Subject: " + subject
                + " | Marks: " + marks + "/" + totalMarks
                + " | Grade: " + getGrade());
    }
}
