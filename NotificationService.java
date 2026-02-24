public class NotificationService {

    private Channel channel;

    public NotificationService(Channel channel) {
        this.channel = channel;
    }

    public void send(Notification notification) {
        channel.send(notification);
    }
}//DIP