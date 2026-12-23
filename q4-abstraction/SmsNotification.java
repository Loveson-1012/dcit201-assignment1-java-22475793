// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 4 - Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null || recipient.length() != 10 ||
                recipient.charAt(0) != '0') {
            return false;
        }

        for (int i = 0; i < recipient.length(); i++) {
            if (!Character.isDigit(recipient.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        if (!isValidRecipient()) {
            return 0;
        }
        int characters = getMessage().length();
        int units = (characters + 159) / 160;
        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "FAILED: Cannot schedule invalid SMS recipient";
        }
        return "Scheduled SMS for " + getRecipient() + " at " + dateTime;
    }
}
