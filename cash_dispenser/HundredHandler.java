package cash_dispenser;

public class HundredHandler extends CashHandler {
    
    @Override
    public void dispense(int amount) {
        if(amount >= 100) {
            int numOfNotes = amount / 100;
            int remainingAmount = amount % 100;
            System.out.println("Dispensing " + numOfNotes + " notes of 100");
            forwardToNextHandler(remainingAmount);
        } else {
            forwardToNextHandler(amount);
        }
    }
    
}
