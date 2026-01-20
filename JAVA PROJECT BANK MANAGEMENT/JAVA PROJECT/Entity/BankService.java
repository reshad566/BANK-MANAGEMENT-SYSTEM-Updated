package Entity;

public interface BankService {
    
    public boolean deposit(double amount);
    
    public boolean withdraw(double amount);
    
    public double checkBalance();
    
    public String getAccountInfo();
}
