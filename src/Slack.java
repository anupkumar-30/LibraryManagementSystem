public class Slack implements Notification{
    @Override
    public void sendNotification(String msg) {
        System.out.println("Sending Slack "+msg);
    }
}

