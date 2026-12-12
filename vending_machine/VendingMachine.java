public class VendingMachine {
    private VendingState state;
    private int balance=0;
    private Inventory inventory;
    public VendingMachine(Inventory inventory) {
        this.state = new IdleState(this);
        this.inventory = inventory;
        System.out.println("Vending Machine is created");
    }

    public void setNextState(VendingState state)
    {
        this.state = state;
    }

    public Product geProduct(String name)
    {
        return inventory.getProduct(name);
    }
   

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }


    public void coinInserted(int amount) {
        state.coinInserted(amount);
    }

    public void selectProduct(String name) {
        state.productSelect(name);
    }

    public void cancel() {
        state.cancel();
    }

    public void reset()
    {
        this.balance = 0;
        state = new IdleState(this);
    }


}
