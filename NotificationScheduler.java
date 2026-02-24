public class NotificationScheduler {

    private Notification notification;
    private String time;

    public NotificationScheduler(Notification notification, String time) {
        this.notification = notification;
        this.time = time;
    }

    public void schedule(Channel channel) {
        System.out.println("Scheduled at: " + time);
        channel.send(notification);
    }
}//SRP