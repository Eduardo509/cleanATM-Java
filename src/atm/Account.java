package atm;

import java.util.ArrayList;

public class Account {
    private static int nextAccountNumber = 1;

    private int accountNumber;
    private double balance;
    private int password;
    private ArrayList<Transaction> historical = new ArrayList<>();

    public Transaction addTransaction(double amount, TransactionType type) {
        Transaction transaction = new Transaction(amount,type);
        historical.add(transaction);
        return transaction;

    }

    public Account(int password) {
        this.accountNumber = nextAccountNumber++;
        this.balance = 0;
        this.password = password;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean authenticate(int pass) {
        return this.password == pass;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction(amount,TransactionType.DEPOSIT);
            System.out.println("Deposit successful");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            addTransaction(amount,TransactionType.WITHDRAW);
            return true;
        }
        return false;
    }

    public boolean transfer(Account destination, double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            destination.balance += amount;

            this.addTransaction(amount, TransactionType.TRANSFER_SENT);
            destination.addTransaction(amount,TransactionType.TRANSFER_RECEIVED);
            System.out.println("Transfer successful");
            return true;
        }
        return false;
    }

    public void showHistorical(){
        for (Transaction tra : historical){
            tra.printTransaction();
        }
    }
}