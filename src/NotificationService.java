public class NotificationService {
    private  final Notification notification;

    public NotificationService(Notification notification) {
        this.notification = notification;
    }

    public  void send(String msg){
                notification.sendNotification(msg);
        }
}
