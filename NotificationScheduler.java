public class NotificationScheduler {
    private Notification notification;
    private String scheduledTime;
    private boolean scheduled;

    public NotificationScheduler(Notification notification, String time) {
        this.notification = notification;
        this.scheduledTime = time;
        this.scheduled = true;
    }

    public void schedule(Channel channel) {
        System.out.println("Scheduled at " + scheduledTime);
        channel.send(notification);
    }
}