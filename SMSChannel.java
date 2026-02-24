public class SMSChannel implements Channel {

    private String provider;

    public SMSChannel(String provider) {
        this.provider = provider;
    }

    @Override
    public void send(Notification notification) {
        System.out.println("SMS sent to "
                + notification.getRecipient()
                + ": " + notification.getMessage());
    }
} //SRP AND LSP