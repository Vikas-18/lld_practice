package cash_dispenser;

public class Cashdispenser {
    private static Cashdispenser instance;
    public static Cashdispenser getInstance() {
        if (instance == null) {
            instance = new Cashdispenser();
        }
        return instance;
    }
    
    public void dispenseCash(int amount) {
        CashHandler thousandHandler = new ThousandHandler();
        CashHandler fiveHundredHandler = new FiveHundredHandler();
        CashHandler hundredHandler = new HundredHandler();

        // Set up the chain of responsibility
        thousandHandler.setNextHandler(fiveHundredHandler);
        fiveHundredHandler.setNextHandler(hundredHandler);

        // Start the dispensing process
        thousandHandler.dispense(amount);
    }
}
