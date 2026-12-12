public class ProductSelectState implements VendingState{

    VendingMachine machine;
    public ProductSelectState(VendingMachine machine)
    {
        this.machine = machine;
    }
    public void coinInserted(int amount) {
        if (amount <= 0) {
            System.out.println("Please insert coins first");
            return;
        }
        int balance = machine.getBalance();
        machine.setBalance(balance + amount);
    }

    public void productSelect(String name) {
        if(machine.geProduct(name)!=null)
        {
            machine.setNextState(new DispensingState(machine));
        }
        System.out.print("Product not available");
        return;
    }

    public void dispensing() {
        System.out.println("Please select product first");
    }

    public void cancel()
    {
        machine.reset();
    }
}