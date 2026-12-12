public class Main {
    public static void main(String[] args) {
        Product chips = new Product("chips", 10, 5);
        Product coke = new Product("coke", 50, 10);
        Inventory inventory = new Inventory();
        inventory.addProduct(coke);
        inventory.addProduct(chips);
        VendingMachine vendingMachine = new VendingMachine(inventory); 

        vendingMachine.coinInserted(10);
        vendingMachine.selectProduct("cokaa");
    }
}
