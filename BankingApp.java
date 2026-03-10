import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Account {
    private static int nextId = 1;

    private int id;
    private String holderName;
    private double balance;

    public Account(String holderName, double initialDeposit) {
        this.id = nextId++;
        this.holderName = holderName;
        this.balance = initialDeposit;
    }

    public int getId() {
        return id;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ". New balance: " + balance);
    }

    @Override
    public String toString() {
        return "Account ID: " + id +
               ", Holder: " + holderName +
               ", Balance: " + balance;
    }
}

public class BankingApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> viewAccount();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> transfer();
                case 6 -> listAccounts();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Banking Management System ===");
        System.out.println("1. Create Account");
        System.out.println("2. View Account");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. List All Accounts");
        System.out.println("0. Exit");
    }

    private static void createAccount() {
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();
        double initialDeposit = readDouble("Enter initial deposit: ");

        Account account = new Account(name, initialDeposit);
        accounts.add(account);
        System.out.println("Account created: " + account);
    }

    private static void viewAccount() {
        int id = readInt("Enter account ID: ");
        Account account = findAccountById(id);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println(account);
        }
    }

    private static void deposit() {
        int id = readInt("Enter account ID: ");
        Account account = findAccountById(id);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = readDouble("Enter amount to deposit: ");
        account.deposit(amount);
    }

    private static void withdraw() {
        int id = readInt("Enter account ID: ");
        Account account = findAccountById(id);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = readDouble("Enter amount to withdraw: ");
        account.withdraw(amount);
    }

    private static void transfer() {
        int fromId = readInt("Enter FROM account ID: ");
        Account fromAccount = findAccountById(fromId);
        if (fromAccount == null) {
            System.out.println("From-account not found.");
            return;
        }

        int toId = readInt("Enter TO account ID: ");
        Account toAccount = findAccountById(toId);
        if (toAccount == null) {
            System.out.println("To-account not found.");
            return;
        }

        double amount = readDouble("Enter amount to transfer: ");
        if (amount <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }
        if (amount > fromAccount.getBalance()) {
            System.out.println("Insufficient funds in FROM account.");
            return;
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
        System.out.println("Transferred " + amount + " from ID " + fromId + " to ID " + toId);
    }

    private static void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("\n--- All Accounts ---");
        for (Account a : accounts) {
            System.out.println(a);
        }
    }

    private static Account findAccountById(int id) {
        for (Account a : accounts) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
