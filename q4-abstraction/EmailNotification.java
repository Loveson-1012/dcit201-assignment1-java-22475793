// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 4 - Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null) {
            return false;
        }

        int at = recipient.indexOf('@');
        int dot = recipient.indexOf('.', at + 1);
        return at > 0 && dot > at + 1 && dot < recipient.length() - 1;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "FAILED: Cannot schedule invalid email recipient";
        }
        return "Scheduled Email for " + getRecipient() + " at " + dateTime;
    }
}
