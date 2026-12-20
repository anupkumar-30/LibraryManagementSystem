public class Email implements Notification{
    @Override
    public void sendNotification(String msg) {
        System.out.println("Sending Email "+msg);
    }
}
