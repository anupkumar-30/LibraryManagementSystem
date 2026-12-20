public class SMS implements Notification{
    @Override
    public void sendNotification(String msg) {
        System.out.println("Sending SMS "+msg);
    }
}
