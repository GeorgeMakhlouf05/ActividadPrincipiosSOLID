public class PushNotiChannel implements Channel {
    private String smtpServer;
    private int port;
    private boolean connected;

    public PushNotiChannel(String smtpServer, int port) {
        this.smtpServer = smtpServer;
        this.port = port;
        this.connected = true;
    }

    public void send(Notification notification) {
        System.out.println("Sending push notification to " 
            + notification.getRecipient() + ": "
            + notification.getMessage());
    }
}