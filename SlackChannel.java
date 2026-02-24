public class SlackChannel implements Channel {
    private String smtpServer;
    private int port;
    private boolean connected;

    public SlackChannel(String smtpServer, int port) {
        this.smtpServer = smtpServer;
        this.port = port;
        this.connected = true;
    }

    public void send(Notification notification) {
        System.out.println("Sending slack to " 
            + notification.getRecipient() + ": "
            + notification.getMessage());
    }
}
