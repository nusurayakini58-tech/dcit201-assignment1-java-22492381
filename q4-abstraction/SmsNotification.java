// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    private String scheduledDateTime;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int characters = getMessage().length();
        int parts = (int) Math.ceil(characters / 160.0);
        return parts * 0.05;
    }

    @Override
    public void schedule(String dateTime) {
        scheduledDateTime = dateTime;
        System.out.println("SMS scheduled for " + dateTime
                + " to " + getRecipient());
    }
}