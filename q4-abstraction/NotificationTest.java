// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your mobile money transaction was successful."
        );

        Notification email = new EmailNotification(
                "abdul@example.com",
                "Your assignment submission has been received."
        );

        Notification push = new PushNotification(
                "tok_1234567890",
                "You have received a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        );

        Notification longSms = new SmsNotification(
                "0201234567",
                "This is a very long SMS message designed to demonstrate that messages exceeding one hundred and sixty characters are charged for multiple SMS parts. Each part costs five pesewas."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal Notification Cost: GHS %.2f%n", totalCost);

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-27 09:00");

    }
}