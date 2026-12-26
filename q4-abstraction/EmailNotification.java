// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    private String scheduledDateTime;

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }

        int atPosition = getRecipient().indexOf('@');

        return atPosition > 0
                && getRecipient().indexOf('.', atPosition) > atPosition + 1
                && getRecipient().indexOf('.', atPosition) < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public void schedule(String dateTime) {
        scheduledDateTime = dateTime;
        System.out.println("Email scheduled for " + dateTime
                + " to " + getRecipient());
    }
}