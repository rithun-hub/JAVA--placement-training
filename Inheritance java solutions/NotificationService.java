class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    Notification(Notification obj) {
        this.recipient = obj.recipient;
        this.message = obj.message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification obj) {
        super(obj);
        this.subject = obj.subject;
        this.attachment = obj.attachment;
    }

    @Override
    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification obj) {
        super(obj);
        this.phoneNumber = obj.phoneNumber;
        this.characterLimit = obj.characterLimit;
    }

    @Override
    void send() {
        System.out.println("\nSMS NOTIFICATION");

        if (message.length() > characterLimit) {
            message = message.substring(0, characterLimit);
        }

        super.send();
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Character Limit: " + characterLimit);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification obj) {
        super(obj);
        this.deviceId = obj.deviceId;
        this.priority = obj.priority;
    }

    @Override
    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification(
            "Arun",
            "Your order has been successfully delivered. Thank you for shopping with us!",
            "Order Update",
            true
        );

        SMSNotification sms = new SMSNotification(
            "Arun",
            "Your order has been successfully delivered. Thank you for shopping with us!",
            "9876543210",
            30
        );

        PushNotification push = new PushNotification(
            "Arun",
            "Your order has been successfully delivered. Thank you for shopping with us!",
            "DEVICE123",
            "High"
        );

        email.send();
        sms.send();
        push.send();

        // Copy previous email notification
        EmailNotification emailCopy = new EmailNotification(email);

        System.out.println("\nCOPIED EMAIL NOTIFICATION");
        emailCopy.send();
    }
}