// Name: Okyere Priscilla Oduraa Akosua
// Student ID: 22475793
// Question: 4 - Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Exam timetable has been published."));
        service.add(new EmailNotification("priscilla@ug.edu.gh",
                "Please check the faculty notice."));
        service.add(new PushNotification("tok_ugstudent123",
                "A new assignment has been posted."));
        service.add(new SmsNotification("123",
                "This SMS should fail."));
        service.add(new SmsNotification("0557654321",
                "This is a deliberately long SMS message to test the one hundred sixty character cost rule. It should continue beyond the first one hundred sixty characters so that the SMS is charged for two units."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-30 09:00");
    }
}
