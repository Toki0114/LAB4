package LAB4;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;                         
    private List<BankAccount> accounts;           
    private int numberOfAccounts;
 
    public Bank() {
        this.name = "Default Bank";
        this.accounts = new ArrayList<>();
        this.numberOfAccounts = 0;
    }
 
    public Bank(String name, int numberOfAccounts) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The bank name must not be null");
        }
        if (numberOfAccounts <= 0) {
            throw new IllegalArgumentException("Number of accounts must be greater than 0");
        }
        
        this.name = name;
        this.accounts = new ArrayList<>();
        this.numberOfAccounts = 0;
    }
 
    public void addNew(String accountNumber, String accountName, double balance) {
        if (find(accountNumber) != null) {
            throw new IllegalArgumentException("Account number already exists");
        }

        BankAccount newAccount = new BankAccount(accountNumber, accountName, balance);
        accounts.add(newAccount);
        numberOfAccounts++;
    }
 
    public BankAccount find(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return null;
        }
        
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }
    

    public double getTotalBalance() {
        double total = 0.0;
        for (BankAccount account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    public int getNumberOfAccounts() {
        return numberOfAccounts;
    }

    public BankAccount[] getAccounts() {
        return accounts.toArray(new BankAccount[0]);
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The bank name must not be null");
        }
        this.name = name;
    }
  
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Bank Name: ").append(name).append("\n");
        sb.append("Number of Accounts: ").append(numberOfAccounts).append("\n");
        sb.append("Total Balance: ").append(String.format("%.2f", getTotalBalance())).append("\n");
        sb.append("Accounts:\n");
        
        for (BankAccount account : accounts) {
            sb.append("  ").append(account.toString()).append("\n");
        }
        
        return sb.toString();
    }
}