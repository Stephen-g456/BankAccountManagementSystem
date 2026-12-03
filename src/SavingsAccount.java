public class SavingsAccount extends BankAccount{

    public SavingsAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (getBalance() - amount >= 100) {
            setBalance(getBalance() - amount);
        } else {
            System.out.println("Insufficient funds. Minimum balance of $100 required.");
        }
    }
}
