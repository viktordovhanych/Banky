import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Human zakaznik1 = new Human("Petr", "Novak", 23);
        Human zakaznik2 = new Human("Libor", "Pasek", 28);
        Human zakaznik3 = new Human("Ondra", "Kantor", 19);
        BankAccount ucet1 = new BankAccount(1234, 2200, zakaznik1);
        BankAccount ucet2 = new BankAccount(2345, 20, zakaznik2);
        BankAccount ucet3 = new BankAccount(3456, 24200, zakaznik3);
        ucet1.isInDebt();
        Bank ceskaBanka = new Bank("001","Ceska Banka");
        Bank raiffaisenBanka = new Bank("002","Raiffaisen Banka");
        ceskaBanka.addAccount(ucet1);
        ceskaBanka.addAccount(ucet2);
        raiffaisenBanka.addAccount(ucet3);
        System.out.println("Česka Banka total: "+ceskaBanka.getTotalBalance() + "\n" + " Počet klientů: "+ceskaBanka.getClientCount());
        System.out.println("Raiffaisen Banka total: "+raiffaisenBanka.getTotalBalance() + "\n" +" Počet klientů: "+raiffaisenBanka.getClientCount());

    }
}