public class main {
    
    public static void main(String[] args) {
        NotificationSubject subject = new NotificationSubject();
        Email email = new Email();
        Sms sms = new Sms();
        subject.addObserver(email);
        subject.addObserver(sms);
        subject.notifyObservers("Hello, this is a notification!");
    }
}
