public class IdleState implements VendingState{
    VendingMachine machine;
    public  IdleState(VendingMachine machine)
    {
        this.machine = machine;
    }
    public void coinInserted(int amount) {
        if(amount<=0)
        {
            System.out.println("Please insert coins first");
            return;
        }
        int balance = machine.getBalance();
        machine.setBalance(balance+amount);
        System.out.println("Amount inserted " + machine.getBalance());
        machine.setNextState(new CoinInsertedState(machine));
    }

    public void productSelect(String name) {
        System.out.println("Please insert coins first");
    }

    

    public void dispensing() {
        System.out.println("nothing to dispense yet");
    }

    public void cancel() {
        System.out.println("Nothing to cancel");
    }
}
