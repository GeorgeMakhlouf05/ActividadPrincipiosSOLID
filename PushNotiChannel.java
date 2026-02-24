public class PushNotiChannel implements Channel {

    private String appName;

    public PushNotiChannel(String appName) {
        this.appName = appName;
    }

    @Override
    public void send(Notification notification) {
        System.out.println("Push notification sent to "
                + notification.getRecipient()
                + ": " + notification.getMessage());
    }
}//SRP AND LSP