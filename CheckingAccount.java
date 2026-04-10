public class CheckingAccount extends BankAccount {

    public static final double FEE = 0.15;   // 15 cents

    public CheckingAccount(String name, double amount) {
        super(name, amount);

        // change account number to end with -10
        String newNumber = super.getAccountNumber() + "-10";
        setAccountNumber(newNumber);
    }

    // override withdraw to add check clearing fee
    public boolean withdraw(double amount) {
        return super.withdraw(amount + FEE);
    }
}