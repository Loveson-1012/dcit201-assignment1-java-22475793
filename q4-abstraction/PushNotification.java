// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 4 - Abstraction

public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null &&
                recipient.length() >= 12 &&
                recipient.startsWith("tok_");
    }

    @Override
    public double getCost() {
        return 0;
    }
}
