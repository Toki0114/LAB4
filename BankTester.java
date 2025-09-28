package LAB4;

import java.util.Scanner;

public class BankTester {
    private static Bank bank;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        bank = new Bank("IUH Bank", 100);
        scanner = new Scanner(System.in);
 
        int choice;
        do {
            displayMenu();
            choice = getChoice();
            processChoice(choice);
        } while (choice != 7);
        
        scanner.close();
        System.out.println("Thank you for using IUH Bank!");
    }
    
    /**
     * Hiển thị menu chính
     */
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Welcome to IUH Bank");
        System.out.println("=".repeat(50));
        System.out.println("1. Open new account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. The total balance of all bank accounts in the bank");
        System.out.println("6. Print all bank accounts");
        System.out.println("7. Exit");
        System.out.println("=".repeat(50));
    }

    private static int getChoice() {
        System.out.print("Enter your choice: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return -1;
        }
    }
 
    private static void processChoice(int choice) {
        try {
            switch (choice) {
                case 1:
                    openNewAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    showTotalBalance();
                    break;
                case 6:
                    printAllAccounts();
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 
    private static void openNewAccount() {
        System.out.println("\nAdd new account");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();
        
        System.out.print("Enter account name: ");
        String accountName = scanner.nextLine().trim();
        
        System.out.print("Enter balance: ");
        try {
            double balance = Double.parseDouble(scanner.nextLine());
            
            bank.addNew(accountNumber, accountName, balance);
            System.out.println("Account created successfully!");
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid balance format!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 
    private static void deposit() {
        System.out.println("\nDeposit Money");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();
        
        BankAccount account = bank.find(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.print("Enter amount to deposit: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            account.deposit(amount);
            System.out.println("Deposit successful!");
            System.out.println("New balance: " + String.format("%.2f", account.getBalance()));
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
  
    private static void withdraw() {
        System.out.println("\nWithdraw Money");
        
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();
        
        BankAccount account = bank.find(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.print("Enter amount to withdraw: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            account.withdraw(amount);
            System.out.println("Withdrawal successful!");
            System.out.println("New balance: " + String.format("%.2f", account.getBalance()));
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
   
    private static void transfer() {
        System.out.println("\nTransfer Money");
        
        System.out.print("Enter source account number: ");
        String fromAccount = scanner.nextLine().trim();
        
        BankAccount sourceAccount = bank.find(fromAccount);
        if (sourceAccount == null) {
            System.out.println("Source account not found!");
            return;
        }
        
        System.out.print("Enter destination account number: ");
        String toAccount = scanner.nextLine().trim();
        
        BankAccount destAccount = bank.find(toAccount);
        if (destAccount == null) {
            System.out.println("Destination account not found!");
            return;
        }
        
        System.out.print("Enter amount to transfer: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            
            sourceAccount.transfer(destAccount, amount);
            System.out.println("Transfer successful!");
            System.out.println("Source account balance: " + String.format("%.2f", sourceAccount.getBalance()));
            System.out.println("Destination account balance: " + String.format("%.2f", destAccount.getBalance()));
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
  
    private static void showTotalBalance() {
        System.out.println("\nTotal Balance Information");
        System.out.println("Number of accounts: " + bank.getNumberOfAccounts());
        System.out.println("Total balance: " + String.format("%.2f", bank.getTotalBalance()));
    }
   
    private static void printAllAccounts() {
        System.out.println("\nAll Bank Accounts");
        System.out.println("=".repeat(70));
        
        BankAccount[] accounts = bank.getAccounts();
        if (accounts.length == 0) {
            System.out.println("No accounts found!");
        } else {
            System.out.printf("%-15s %-20s %15s%n", "Account Number", "Owner Name", "Balance");
            System.out.println("-".repeat(70));
            
            for (BankAccount account : accounts) {
                System.out.printf("%-15s %-20s %15.2f%n", 
                    account.getAccountNumber(), 
                    account.getOwnerName(), 
                    account.getBalance());
            }
            
            System.out.println("-".repeat(70));
            System.out.println("Total accounts: " + bank.getNumberOfAccounts());
            System.out.println("Total balance: " + String.format("%.2f", bank.getTotalBalance()));
        }
    }
}