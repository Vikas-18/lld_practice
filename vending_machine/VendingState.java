public interface VendingState {
    
    public void coinInserted(int amount);
    public void productSelect(String name);
    public void dispensing();
    public void cancel();
}
