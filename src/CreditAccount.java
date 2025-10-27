public class CreditAccount extends BankAccount {
    private double creditLimit = -5000;

    public CreditAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void displayinfo() {

    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("💰 Վարկային հաշվում մուտքագրվեց " + amount + " դրամ։");
    }

    @Override
    public void withdraw(double amount) {
        if ((balance - amount) < creditLimit) {
            System.out.println("🚫 Չեք կարող անցնել " + creditLimit + " սահմանը։");
        } else {
            balance -= amount;
            System.out.println("💳 Վարկային հաշվից հանվեց " + amount + " դրամ։");
        }
    }

    @Override
    public void transfer(BankAccount toAccount, double amount) {
        if ((balance - amount) < creditLimit) {
            System.out.println("🚫 Փոխանցումը հնարավոր չէ։ Վարկային սահմանը կգերազանցվի։");
        } else {
            this.balance -= amount;
            toAccount.deposit(amount);
            System.out.println("🔁 Վարկային հաշվից փոխանցվեց " + amount + " դրամ " + toAccount.getOwnerName() + "-ին։");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("🏦 Վարկային հաշիվ — " + getOwnerName() +
                " | Համար: " + getAccountNumber() +
                " | Մնացորդ: " + balance + " դրամ");
    }
}
