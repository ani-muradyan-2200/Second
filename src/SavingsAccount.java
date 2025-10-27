public class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void displayinfo() {

    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("💵 Խնայողական հաշվում մուտքագրվեց " + amount + " դրամ։");
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("⚠️ Գումարը չի կարող լինել մեծ, քան առկա մնացորդը։");
        } else {
            balance -= amount;
            System.out.println("💸 Խնայողական հաշվից հանվեց " + amount + " դրամ։");
        }
    }

    @Override
    public void transfer(BankAccount toAccount, double amount) {
        if (amount > balance) {
            System.out.println("🚫 Փոխանցումը հնարավոր չէ։ Առկա մնացորդը բավարար չէ։");
        } else {
            this.balance -= amount;
            toAccount.deposit(amount);
            System.out.println("🔁 Փոխանցվեց " + amount + " դրամ " + toAccount.getOwnerName() + "-ին։");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("🏦 Խնայողական հաշիվ — " + getOwnerName() +
                " | Համար: " + getAccountNumber() +
                " | Մնացորդ: " + balance + " դրամ");
    }
}

