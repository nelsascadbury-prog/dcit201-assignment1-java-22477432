// Name: Nelsa Cadbury
// Student ID: 22477432
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Please register your courses. ".repeat(7)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are ready to view on the portal."));
        service.add(new PushNotification("tok_abc123456", "Quiz tomorrow"));
        service.add(new EmailNotification("wrong-address", "Hello"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-10 09:00");
    }
}
