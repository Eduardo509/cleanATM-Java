package atm;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();
    private Account loggedAccount;

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account createAccount(int pass){
        Account acc = new Account(pass);
        accounts.add(acc);
        return acc;
    }

    public Account findAccount(int accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }

    public boolean login(int accountNumber, int password) {
        Account acc = findAccount(accountNumber);

        if (acc != null && acc.authenticate(password)) {
            loggedAccount = acc;
            return true;
        } else {
            System.out.println("Authenticatin faild");
        }
        return false;
    }

    public void logout() {
        loggedAccount = null;
    }

    public boolean isLoggedIn() {
        return loggedAccount != null;
    }

    public void depositToAccount(int accountNumber, double amount) {
        Account acc = findAccount(accountNumber);

        if (acc != null) {
            acc.deposit(amount);

        } else {
            System.out.println("Account not found");
        }
    }

    public void showLoggedBalance() {
        if (loggedAccount != null) {
            System.out.println("Balance: " + loggedAccount.getBalance());
        } else {
            System.out.println("No account is logged in");
        }
    }

    public void showLoggedHistorical(){
        if(loggedAccount != null){
            loggedAccount.showHistorical();
        }
    }

    public boolean withdrawFromLoggedAccount(double amount) {
        if (loggedAccount == null) {
            return false;
        }

        return loggedAccount.withdraw(amount);
    }

    public void transferFromLoggedAccount(int toAccountNumber, double amount) {
        if (loggedAccount == null) {
            System.out.println("No account is logged in");
            return;
        }

        Account destination = findAccount(toAccountNumber);

        if (destination == null) {
            System.out.println("Destination account not found");
            return;
        }

        if (!loggedAccount.transfer(destination, amount)) {
            System.out.println("Invalid amount or insufficient balance");
            return;
        }
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }
}