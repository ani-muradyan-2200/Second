import java.util.ArrayList;

public class BankSystem {
    public static void main(String[] args) {

        BankAccount acc1 = new SavingsAccount("SA001", "Ani Muradyan", 20000);
        BankAccount acc2 = new CreditAccount("CA001", "Karen Hakobyan", 1000);
        BankAccount acc3 = new SavingsAccount("SA002", "Lilit Grigoryan", 5000);

        ArrayList<BankAccount> accounts = new ArrayList<>();
        accounts.add(acc1);
        accounts.add(acc2);
        accounts.add(acc3);

        System.out.println("====== 💼 Հաշիվների սկզբնական վիճակը ======");
        for (BankAccount acc : accounts) {
            acc.displayInfo();
        }

        System.out.println("\n====== ⚙️ Գործարքներ ======");
        acc1.deposit(3000);
        acc2.withdraw(4000);
        acc3.deposit(1000);

        System.out.println("\n====== 🔄 Փոխանցումներ ======");
        acc1.transfer(acc3, 7000); // Անիից Լիլիթին
        acc2.transfer(acc1, 2000); // Կարենից Անիին (վարկային)

        System.out.println("\n====== 📊 Վերջնական վիճակը ======");
        for (BankAccount acc : accounts) {
            acc.displayInfo();
        }
    }
}
