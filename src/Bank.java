import java.util.ArrayList;

public class Bank {
    private String code;
    private String name;
    private ArrayList<BankAccount> accounts;


    public Bank(String code, String name) {
        this.code = code;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account) {
        accounts.add(account);
    }


    public double getTotalBalance() {
        double sum = 0;
        for (int i = 0; i < accounts.size(); i++){
            sum += accounts.get(i).getBalance();
        }
        return sum;
    }
    public int getClientCount() {
        return accounts.size();
    }


}
