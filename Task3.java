import java.util.Scanner;

// Class to represent a Bank Account
class BankAccount {
    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Successfully deposited: " + amount);
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Successfully withdrawn: " + amount);
        } else if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
        } else {
            System.out.println("❌ Invalid withdrawal amount.");
        }
    }

    // Check Balance method
    public void checkBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }
}

// Class to represent the ATM Machine
class ATM {
    private BankAccount account;

    // Constructor connects ATM with BankAccount
    public ATM(BankAccount account) {
        this.account = account;
    }

    // ATM Menu
    public void start() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    account.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("🚪 Exiting ATM. Thank you!");
                    break;
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}

// Main Class
public class ATMInterface {
    public static void main(String[] args) {
        // Creating a bank account with initial balance of 1000
        BankAccount userAccount = new BankAccount(1000);

        // Connecting ATM with user's account
        ATM atm = new ATM(userAccount);

        // Start ATM interface
        atm.start();
    }
}
