// Name: Nelsa Cadbury
// Student ID: 22477432
// Question 4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient " + recipient;
        }
        String text = message;
        if (text.length() > 30) {
            text = text.substring(0, 30) + "...";
        }
        return getChannel() + " to " + recipient + ": " + text + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}
