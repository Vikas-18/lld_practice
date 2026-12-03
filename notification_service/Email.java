public class Email implements NotificationObserver {
    
    public void notify(String message)
    {
        System.out.println("Email:"+ message);
    }
}
