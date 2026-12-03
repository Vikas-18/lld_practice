public class Sms implements NotificationObserver {
    
    public void notify(String message)
    {
        System.out.println("Sms:"+ message);
    }
}