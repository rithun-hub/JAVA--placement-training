class Notification {

    public void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

// Email Notification
class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

// SMS Notification
class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

// Push Notification
class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationSystem {

    // Common method accepting parent-class reference
    static void notifyUser(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        notifyUser(n, "Welcome to our organization!");

        n = new SMSNotification();
        notifyUser(n, "Your OTP is 123456.");

        n = new PushNotification();
        notifyUser(n, "You have a new notification.");
    }
}