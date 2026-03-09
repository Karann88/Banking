import java.util.*;

public class BankSystem {

//    static ArrayList<BankAccount> accounts = new ArrayList<>();
//
//    public static BankAccount findAccount(long accountNumber) {
//        for (BankAccount acc : accounts) {
//            if (acc.getAccountNumber() == accountNumber) {
//                return acc;
//            }
//        }
    /// /        return null;
//        throw new NoSuchElementException("Account not found.");
//    }

    static Map<Long, BankAccount> accounts = new HashMap<>();

    public static BankAccount findAccount(long accountNumber) {

        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            throw new NoSuchElementException("Account not found.");
        }
        return account;
    }

    public static void transferMoney(long fromAcc, long toAcc, double amount) {

        BankAccount sender = findAccount(fromAcc);
        BankAccount receiver = findAccount(toAcc);

//        if (sender == null || receiver == null) {
//            System.out.println("Invalid Account Number.");
//            return;
//        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive.");
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient Balance for transfer.");
            throw new ArithmeticException("Insufficient Balance for transfer.");
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        System.out.println("Transfer Successful.");
    }

    private static void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        accounts.values()
                .stream()
                .sorted(Comparator.comparing(BankAccount::getOpenedAt))
                .forEach(BankAccount::displayAccountDetails);
    }

    public static void closeAccount(long accNo) {

        BankAccount account = findAccount(accNo);
        account.closeAccount();
        accounts.remove(accNo);

        System.out.println("Account closed successfully.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("1. Create Account");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Transfer Money");
                System.out.println("5. Check Balance");
                System.out.println("6. List of All accounts (Sorted by Date)");
                System.out.println("7. Close Account");
                System.out.println("8. Exit");

                System.out.print("Select Option: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Account Type (Savings/Current): ");
                        String type = sc.nextLine();

                        System.out.print("Enter Initial Deposit: ");
                        double deposit = sc.nextDouble();

                        BankAccount account = new BankAccount(name, type, deposit);
                        accounts.put(account.getAccountNumber(), account);

                        System.out.println("Account Created Successfully.");
                        System.out.println("Account Number: " + account.getAccountNumber());
                        System.out.println("Balance: ₹" + account.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        long accNo = sc.nextLong();

                        BankAccount acc = findAccount(accNo);

//                    if (acc != null) {
//                        System.out.print("Enter Amount to Deposit: ");
//                        double amount = sc.nextDouble();
//                        acc.deposit(amount);
//                    } else {
//                        System.out.println("Account Not Found.");
//                    }

                        System.out.print("Enter Deposit Amount: ");
                        double amount = sc.nextDouble();

                        acc.deposit(amount);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextLong();

                        acc = findAccount(accNo);

                        System.out.print("Enter Withdrawal Amount: ");
                        amount = sc.nextDouble();

                        acc.withdraw(amount);
                        break;

                    case 4:
                        System.out.print("Enter Sender Account Number: ");
                        long sender = sc.nextLong();

                        System.out.print("Enter Receiver Account Number: ");
                        long receiver = sc.nextLong();

                        System.out.print("Enter Transfer Amount: ");
                        amount = sc.nextDouble();

                        transferMoney(sender, receiver, amount);
                        break;

                    case 5:
                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextLong();

                        acc = findAccount(accNo);
                        acc.displayAccountDetails();
                        break;

                    case 6:
                        listAllAccounts();
                        break;

                    case 7:
                        System.out.print("Enter Account Number to Close: ");
                        accNo = sc.nextLong();

                        closeAccount(accNo);
                        break;

                    case 8:
                        System.out.println("System Exit.");

                    default:
                        System.out.println("Invalid");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input type.");
                sc.nextLine();
            }
        }
    }
}