package cash_dispenser;

public class Main {
    public static void main(String[] args) {
        Cashdispenser dispenser = Cashdispenser.getInstance();
        Cashdispenser dispenser2 = Cashdispenser.getInstance();
        System.out.println(dispenser == dispenser2); // Should print truegb 
        dispenser.dispenseCash(2800);
    }
}
