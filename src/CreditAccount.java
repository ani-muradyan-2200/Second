public class CreditAccount extends BankAccount {
    private double creditLimit = -5000;

    public CreditAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void displayinfo() {
        
    }

    @Override
    public void displayInfo() {
        System.out.println("💳 Վարկային հաշվի տվյալներ:");
        System.out.println("Հաշվի համար: " + getAccountNumber());
        System.out.println("Տիրոջ անուն: " + getOwnerName());
        System.out.println("Մնացորդ: " + getBalance() + " դրամ");
        System.out.println("Վարկային սահմանաչափ: " + creditLimit + " դրամ");
        System.out.println("------------------------------");
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("💰 Վարկային հաշվում մուտքագրվեց " + amount + " դրամ:");
    }

    @Override
    public void withdraw(double amount) {
        if ((balance - amount) < creditLimit) {
            System.out.println("⛔ Դուք կարող եք անցնել առավելագույնը " + creditLimit + " սահմանաչափը:");
        } else {
            balance -= amount;
            System.out.println("💸 Վարկային հաշվից հանվեց " + amount + " դրամ:");
        }
    }

    @Override
    public void transfer(BankAccount toAccount, double amount) {

    }
}
