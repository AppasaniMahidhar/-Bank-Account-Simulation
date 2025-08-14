import java.util.*;

class Account {
    private String holder;
    private String number;
    private double balance;
    private List<String> history = new ArrayList<>();

    public Account(String holder, String number, double initialBalance) {
        this.holder = holder;
        this.number = number;
        this.balance = initialBalance;
        history.add("Account created with balance: ₹" + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            history.add("Deposited ₹" + amount + " | Balance: ₹" + balance);
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            history.add("Withdrew ₹" + amount + " | Balance: ₹" + balance);
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    public void showBalance() {
        System.out.println("Current balance: ₹" + balance);
    }

    public void showHistory() {
        System.out.println("Transaction History:");
        history.forEach(System.out::println);
    }
}

public class BankAccountSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter Initial Deposit: ₹");
        double balance = sc.nextDouble();

        Account account = new Account(name, accNo, balance);

        int choice;
        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Deposit Amount: ₹");
                    account.deposit(sc.nextDouble());
                }
                case 2 -> {
                    System.out.print("Enter Withdrawal Amount: ₹");
                    account.withdraw(sc.nextDouble());
                }
                case 3 -> account.showBalance();
                case 4 -> account.showHistory();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
