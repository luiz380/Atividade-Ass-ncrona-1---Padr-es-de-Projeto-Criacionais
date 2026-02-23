import notification.EmailNotificationCreator;
import notification.NotificationCreator;
import notification.SmsNotificationCreator;

public class Main {
    public static void main(String[] args) {
        NotificationCreator emailCreator = new EmailNotificationCreator();
        emailCreator.notify("luiz@email.com", "Seu código foi aprovado!");

        NotificationCreator smsCreator = new SmsNotificationCreator();
        smsCreator.notify("+55 81 99999-0000", "Seu pedido saiu para entrega.");
    }
}