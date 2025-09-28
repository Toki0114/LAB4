package LAB4;

public class BankAccount {
    private String accountNumber; 
    private String ownerName;     
    private double balance;        
    
    public BankAccount() {
        this.accountNumber = "0000-0000-0000";
        this.ownerName = "No name";
        this.balance = 0.0;
    }
    
 
    public BankAccount(String accountNumber, String ownerName, double balance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("The account number must not be null");
        }
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("The owner name must not be null");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance must be greater than or equal to 0");
        }
        
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }
     
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        this.balance += amount;
    }
    
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Amount must be greater than 0 and less than or equal to balance");
        }
        this.balance -= amount;
    }

    public double getBalance() {
        return this.balance;
    }
 
    public void transfer(BankAccount other, double amount) {
        if (other == null) {
            throw new IllegalArgumentException("Destination account cannot be null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Amount must be greater than 0 and less than or equal to balance");
        }
        
        this.withdraw(amount);
        other.deposit(amount);
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("The account number must not be null");
        }
        this.accountNumber = accountNumber;
    }
 
    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("The owner name must not be null");
        }
        this.ownerName = ownerName;
    }
 
    public String toString() {
        return String.format("Account Number: %s, Owner: %s, Balance: %.2f", 
                           accountNumber, ownerName, balance);
    }
}