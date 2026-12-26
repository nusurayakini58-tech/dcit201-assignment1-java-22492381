// Name: ABDUL NUSURA YAKINI
// Student ID: 22492381
// Question 4: Abstraction

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {

        if (!isValidRecipient()) {
            return "Failed: Invalid recipient for " + getChannel();
        }

        String displayedMessage;

        if (message.length() > 30) {
            displayedMessage = message.substring(0, 30) + "...";
        } else {
            displayedMessage = message;
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + displayedMessage
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}