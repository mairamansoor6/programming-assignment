
public class Notice {
    private String title;
    private String message;
    private String date;

    public Notice(String title, String message, String date) {
        this.title = title;
        this.message = message;
        this.date = date;
    }

    public void displayNotice() {
        System.out.println("\nTitle: " + title);
        System.out.println("Message: " + message);
        System.out.println("Date: " + date);
        System.out.println("---------------------------");
    }
}
