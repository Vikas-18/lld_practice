package cash_dispenser;

public abstract class CashHandler {
    
    CashHandler nextHandler;

    public void setNextHandler(CashHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void dispense(int amount);


    public void forwardToNextHandler(int amount){
        if(nextHandler!=null)
        {
            nextHandler.dispense(amount);
        }
        else
        {
            if(amount > 0)
            {
                System.out.println("No handler available to dispense the amount: " + amount);
            }
        }
    }
}
