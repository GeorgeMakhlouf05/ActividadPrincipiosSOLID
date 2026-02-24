public class EmailChannel implements Channel {
    private String smtpServer;
    private int port;
    private boolean connected;

    public EmailChannel(String smtpServer, int port) {
        this.smtpServer = smtpServer;
        this.port = port;
        this.connected = true;
    }

    public void send(Notification notification) {
        System.out.println("Sending EMAIL to " 
            + notification.getRecipient() + ": "
            + notification.getMessage());
    }
}