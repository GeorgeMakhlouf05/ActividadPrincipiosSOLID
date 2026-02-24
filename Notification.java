public class Notification {
    //SRP

    private String title;
    private String message;
    private String recipient;

    public Notification(String title, String message, String recipient) {
        this.title = title;
        this.message = message;
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getRecipient() {
        return recipient;
    }
}