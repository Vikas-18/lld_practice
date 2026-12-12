package cash_dispenser;

public class ThousandHandler extends CashHandler {
    
    @Override
    public void dispense(int amount) {
        if (amount >= 1000) {
            int numOfThousandNotes = amount / 1000;
            System.out.println("Dispensing " + numOfThousandNotes + "  notes of 1000.");
            int remainingAmount = amount % 1000;
            forwardToNextHandler(remainingAmount);
        } else {
            forwardToNextHandler(amount);
        }
    }
    
}
