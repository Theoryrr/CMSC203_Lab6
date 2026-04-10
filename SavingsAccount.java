public class SavingsAccount extends BankAccount {

    private double rate = 0.025;     // 2.5% annual
    private int savingsNumber = 0;   // starts at 0
    private String accountNumber;    // hides superclass accountNumber

    public SavingsAccount(String name, double amount) {
        super(name, amount);
        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
    }

    public void postInterest() {
        double monthlyInterest = getBalance() * rate / 12;
        deposit(monthlyInterest);
    }

    // override to return the hidden accountNumber
    public String getAccountNumber() {
        return accountNumber;
    }

    // copy constructor (new savings account for same person)
    public SavingsAccount(SavingsAccount oldAccount, double amount) {
        super(oldAccount, amount);
        savingsNumber = oldAccount.savingsNumber + 1;
        accountNumber = super.getAccountNumber() + "-" + savingsNumber;
    }
}