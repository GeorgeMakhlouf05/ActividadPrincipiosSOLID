public class SMSChannel implements Channel {
    private String provider;
    private boolean active;
    private String countryCode;

    public SMSChannel(String provider, String countryCode) {
        this.provider = provider;
        this.countryCode = countryCode;
        this.active = true;
    }

    public void send(Notification notification) {
        System.out.println("Sending SMS to " 
            + notification.getRecipient() + ": "
            + notification.getMessage());
    }
}