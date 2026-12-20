//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//NotificationManagementSystem
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");


        Notification notification= new SMS();
        NotificationService notificationService= new NotificationService(notification);
        notificationService.send("SMS");
        Notification notificationEmail= new Email();
        NotificationService notificationService1= new NotificationService(notificationEmail);
        notificationService1.send("Email");
        Notification notificationWA= new WhatsApp();
        NotificationService notificationService2= new NotificationService(notificationWA);
        notificationService2.send("Whatsapp");
        Notification notificationSlack= new Slack();
        NotificationService notificationService3= new NotificationService(notificationSlack);
        notificationService3.send("Slack");



    }
}


// email sms whatsapp is concrete class which implements
// we need to have interface Notification which has sendNotification
// Notification service is where we call sendnotficition without knowing what channel is used
