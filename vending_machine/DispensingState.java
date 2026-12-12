public class DispensingState implements VendingState {

    VendingMachine machine;
    public DispensingState(VendingMachine machine)
    {
        this.machine = machine;
    }
    public void coinInserted(int amount) {
        System.out.println("cant add coins in dispense state");
    }

    public void productSelect(String name) {
        System.out.println("cant select product in dispense state");
    }
    public void dispensing() {
        System.out.println("Product dispensed");
    }

    public void cancel() {
        machine.reset();
    }
}