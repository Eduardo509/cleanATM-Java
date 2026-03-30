package atm;

public class Transaction {

    private double amount;
    private TransactionType type;

    public Transaction(double amount, TransactionType type) {
        this.amount = amount;
        this.type = type;
    }

    public void printTransaction(){
        System.out.println("TYPE: " +type + " AMOUNT - " +amount);
    }



}
