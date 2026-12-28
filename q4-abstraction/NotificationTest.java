
public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        SmsNotification sms1 = new SmsNotification(
                "0241234567",
                "Hello student, your lecture starts at 9am."
        );

        EmailNotification email = new EmailNotification(
                "ama@gmail.com",
                "Your examination timetable is ready."
        );

        PushNotification push = new PushNotification(
                "tok_123456789",
                "You have a new notification."
        );

        SmsNotification invalidSms = new SmsNotification(
                "12345",
                "This is an invalid phone number."
        );

        SmsNotification longSms = new SmsNotification(
                "0201234567",
                "Hello student, this is a very long message sent "
                        + "to demonstrate how the SMS notification system "
                        + "charges for messages that contain more than "
                        + "160 characters. The message continues here "
                        + "to make sure it is longer than 160 characters."
        );

        service.add(sms1);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("SENDING NOTIFICATIONS");

        double totalCost = service.sendAll();

        System.out.println("\nTotal Notification Cost: GHS " + totalCost);

        System.out.println("\nSCHEDULING NOTIFICATIONS");

        service.scheduleAll("2026-12-30 09:00");
    }
}

