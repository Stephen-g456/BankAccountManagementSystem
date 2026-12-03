public class BankAccountManagementSystem {

    public static void main(String[] args) {
        BankService service = new BankService();

        while (true) {
            System.out.println("\n=== Bank Account Management System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            int choice = InputUtils.getInt("Choose an option: ");

            switch (choice) {
                case 1:
                    handleCreateAccount(service);
                    break;
                case 2:
                    handleDeposit(service);
                    break;
                case 3:
                    handleWithdraw(service);
                    break;
                case 4:
                    handleCheckBalance(service);
                    break;
                case 5:
                    System.out.println("Thank you for using our banking system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }

    private static void handleCreateAccount(BankService service) {
        int type = InputUtils.getInt("Account Type (1 = Savings, 2 = Current): ");
        if (type != 1 && type != 2) {
            System.out.println("Invalid account type.");
            return;
        }

        String accNo = InputUtils.getString("Enter Account Number: ");
        String name = InputUtils.getString("Enter Account Holder Name: ");
        double initialDeposit = InputUtils.getDouble("Enter Initial Deposit: ");

        BankAccount created = (type == 1)
                ? service.createSavingsAccount(accNo, name, initialDeposit)
                : service.createCurrentAccount(accNo, name, initialDeposit);

        if (created != null) {
            System.out.println("Account created successfully for " + created.getAccountHolderName() + "!");
        }
    }

    private static void handleDeposit(BankService service) {
        String accNo = InputUtils.getString("Enter Account Number: ");
        double amount = InputUtils.getDouble("Enter Deposit Amount: ");

        if (service.deposit(accNo, amount)) {
            System.out.println("Deposit successful! New balance: $" + service.getBalance(accNo));
        } else {
            System.out.println("Deposit failed. Check account number or deposit amount.");
        }
    }

    private static void handleWithdraw(BankService service) {
        String accNo = InputUtils.getString("Enter Account Number: ");
        double amount = InputUtils.getDouble("Enter Withdrawal Amount: ");

        if (service.withdraw(accNo, amount)) {
            System.out.println("Withdrawal successful! New balance: $" + service.getBalance(accNo));
        } else {
            System.out.println("Withdrawal failed. Check account number, amount, or account limits.");
        }
    }

    private static void handleCheckBalance(BankService service) {
        String accNo = InputUtils.getString("Enter Account Number: ");
        Double balance = service.getBalance(accNo);

        if (balance != null) {
            System.out.println("Current balance: $" + balance);
        } else {
            System.out.println("Account not found.");
        }
    }
}