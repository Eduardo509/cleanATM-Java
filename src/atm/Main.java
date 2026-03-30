package atm;

public class Main {

   // static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {

        Bank bank = new Bank();

        bank.createAccount(1234);
        bank.createAccount(4567);
        bank.createAccount(4789);


        bank.depositToAccount(1,4000);
        bank.login(1,1234);
        bank.transferFromLoggedAccount(2,350);
        bank.withdrawFromLoggedAccount(100);
        bank.showLoggedHistorical();


        bank.showLoggedBalance();


        System.out.println("Accounts created: " + bank.getAccounts().size());


    }


}