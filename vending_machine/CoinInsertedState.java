public class CoinInsertedState implements VendingState {
    VendingMachine machine;
    public CoinInsertedState(VendingMachine machine)
    {
        this.machine = machine;
    }
    public void coinInserted(int amount)
    {
        if (amount <= 0) {
            System.out.println("Please insert coins first");
            return;
        }
        int balance = machine.getBalance();
        machine.setBalance(balance + amount);
        System.out.println("Amount"+machine.getBalance());
        
    }

    public void productSelect(String name)
    {
        System.out.println("hiiii");
        ProductSelectState productSelectState = new ProductSelectState(machine);
        machine.setNextState(productSelectState);
        productSelectState.productSelect(name);
    }

    public void dispensing()
    {
        System.out.println("Please select product first");
    }

    public void cancel() {
        machine.reset();
    }
}
