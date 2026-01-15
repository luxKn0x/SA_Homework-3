interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SMSNotificationDecorator implements Notification {
    private final Notification wrapped;

    public SMSNotificationDecorator(Notification wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void send(String message) {
        wrapped.send(message);
        System.out.println("SMS sent: " + message);
    }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        Notification notification =
                new SMSNotificationDecorator(new EmailNotification());

        notification.send("Hello!");
    }
}
