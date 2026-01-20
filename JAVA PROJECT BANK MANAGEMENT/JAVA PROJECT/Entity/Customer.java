package Entity;

public class Customer implements BankService {
    private String name;
    private String password;
    private String gender;
    private String address;
    private String accountNumber;
    private String accountType;
    private double balance;

    public Customer() {
        this.balance = 0.0;
    }

    public Customer(String name, String password, String gender, String address, 
                    String accountNumber, String accountType, double balance) {
        this.name = name;
        this.password = password;
        this.gender = gender;
        this.address = address;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    // Bank operations
    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    public String getAccountInfo() {
        return "Name: " + name + "\nAccount Number: " + accountNumber + 
               "\nAccount Type: " + accountType + "\nCurrent Balance: " + balance;
    }

    @Override
    public double checkBalance() {
        return balance;
    }
}
