public class WhatsApp implements Notification{
    @Override
    public void sendNotification(String msg) {
        System.out.println("Sending WhatsApp  "+msg);
    }
}
