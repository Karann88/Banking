import java.util.Random;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class BankAccount {

    private long account_number;
    private String account_holder_name;
    private String account_type;
    private double balance;

    private LocalDateTime openingDateTime;
    private LocalDateTime closingDateTime;
    private boolean isClosed = false;

    public BankAccount(String account_holder_name, String account_type, double balance) {
        this.account_holder_name = account_holder_name;
        this.account_type = account_type;
//        this.balance = balance;  // this will give me negative amount
//        this.balance = 0.0;  // Initial balance must be zero
        if (balance > 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
        this.account_number = generateAccountNumber();
        this.openingDateTime = LocalDateTime.now();
    }

    public long generateAccountNumber() {
        Random random = new Random();
        return 1000000000L + random.nextInt(900000000);
    }

    public long getAccountNumber() {
        return account_number;
    }

    public double getBalance() {
        return balance;
    }

    public LocalDateTime getOpenedAt() {
        return openingDateTime;
    }

    public void closeAccount() {
        this.closingDateTime = LocalDateTime.now();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
//            System.out.println("Invalid deposit amount.");
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        System.out.println("Deposit Successful. Updated Balance: ₹" + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
//            System.out.println("Invalid withdrawal amount.");
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
//            System.out.println("Insufficient Balance.");
            throw new ArithmeticException("Insufficient balance.");
        }
        balance -= amount;
        System.out.println("Withdrawal Successful. Remaining Balance: ₹" + balance);
    }

    public void displayAccountDetails() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("Account Holder : " + account_holder_name);
        System.out.println("Account Type : " + account_type);
        System.out.println("Account Number : " + account_number);
        System.out.println("Balance : ₹" + balance);
        System.out.println("Opened At : " + openingDateTime.format(formatter));


        if (closingDateTime != null) {
            System.out.println("Closed At : " + closingDateTime.format(formatter));
        }
    }

}