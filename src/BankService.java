import java.util.ArrayList;
import java.util.List;

public class BankService {
    private final List<BankAccount> accounts = new ArrayList<>();

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)){
                return acc;
            }
        }
        return null;
    }

    public BankAccount createSavingsAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exists.");
            return null;
        }
        BankAccount acc = new SavingsAccount(accountNumber, accountHolderName, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public BankAccount createCurrentAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        if (findAccount(accountNumber) != null) {
            System.out.println("Account number already exists.");
            return null;
        }
        BankAccount acc = new CurrentAccount(accountNumber, accountHolderName, initialDeposit);
        accounts.add(acc);
        return acc;
    }

    public boolean deposit(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null || amount <= 0) {
            return false;
        } else {
            acc.deposit(amount);
            return true;
        }
    }

    public boolean withdraw(String accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc == null || amount <= 0) {
            return false;
        } else {
            double before = acc.getBalance();
            acc.withdraw(amount);
            return acc.getBalance() != before;
        }
    }

    public Double getBalance(String accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        return (acc == null) ? null : acc.getBalance();
    }
}
