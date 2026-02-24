public class EmailChannel implements Channel {

    private String smtpServer;

    public EmailChannel(String smtpServer) {
        this.smtpServer = smtpServer;
    }

    @Override
    public void send(Notification notification) {
        System.out.println("Email sent to "
                + notification.getRecipient()
                + ": " + notification.getMessage());
    }
} //SRP AND LSP