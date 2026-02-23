package notification;

/**
 * Creator (fábrica abstrata do Factory Method)
 * O cliente chama o fluxo padrão e não precisa saber qual classe concreta existe.
 */
public abstract class NotificationCreator {

    // Factory Method: cada subclasse decide qual produto criar
    protected abstract Notification createNotification();

    // Fluxo de negócio que usa o produto criado
    public void notify(String recipient, String message) {
        Notification notification = createNotification();
        notification.send(recipient, message);
    }
}