public class BankAccount {
    private int accountNumber;
    private double balance;
    private Human owner;


    public BankAccount(int accountNumber, double balance, Human owner) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isInDebt() {
        return balance < 0;
    }
    
}
