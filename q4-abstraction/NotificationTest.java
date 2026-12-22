// Name: Michael Onyekachi Ejere | ID: 22443926 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Reminder. ".repeat(20)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results have been released on the portal."));
        service.add(new PushNotification("tok_abc12345", "Quiz tomorrow"));
        service.add(new SmsNotification("12345", "This one has a bad number"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
