package cash_dispenser;

public class FiveHundredHandler extends CashHandler {
    
    @Override
    public void dispense(int amount) {
        if(amount >= 500) {
            int numOfNotes = amount / 500;
            int remainingAmount = amount % 500;
            System.out.println("Dispensing " + numOfNotes + " notes of 500");
            forwardToNextHandler(remainingAmount);
        } else {
            forwardToNextHandler(amount);
        }
    }
    
}
