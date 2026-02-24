
public class VoiceChannel implements Channel {
    private String provider;
    private boolean active;
    private String countryCode;

    public VoiceChannel(String provider, String countryCode) {
        this.provider = provider;
        this.countryCode = countryCode;
        this.active = true;
    }

    public void send(Notification notification) {
        System.out.println("Sending voice call to " 
            + notification.getRecipient() + ": "
            + notification.getMessage());
    }
}