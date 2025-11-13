import java.util.Scanner;

// Base class
class Account {
    protected String customerName;
    protected String accountNumber;
    protected String accountType;
    protected double balance;

    public Account(String name, String accNo, String type, double initialBalance) {
        customerName = name;
        accountNumber = accNo;
        accountType = type;
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void displayBalance() {
        System.out.println("Account Holder: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Current Balance: Rs." + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: Rs." + amount);
        }
    }
}

// Savings Account
class SavAcct extends Account {
    private double interestRate = 0.05; // 5% annual interest

    public SavAcct(String name, String accNo, double initialBalance) {
        super(name, accNo, "Savings", initialBalance);
    }

    public void computeAndDepositInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest of Rs." + interest + " added. New balance: Rs." + balance);
    }

    // Savings account: no cheque book
    public void chequeBookFacility() {
        System.out.println("Cheque book facility not available for savings account.");
    }
}

// Current Account
class CurAcct extends Account {
    private double minBalance = 1000.0;
    private double serviceCharge = 100.0;

    public CurAcct(String name, String accNo, double initialBalance) {
        super(name, accNo, "Current", initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: Rs." + amount);
            checkMinimumBalance();
        }
    }

    private void checkMinimumBalance() {
        if (balance < minBalance) {
            balance -= serviceCharge;
            System.out.println("Balance below minimum! Service charge of Rs." + serviceCharge + " imposed.");
        }
    }

    public void chequeBookFacility() {
        System.out.println("Cheque book facility available for current account.");
    }
}

// Main class
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter customer name: ");
        String name = sc.nextLine();
        System.out.println("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.println("Enter account type (Savings/Current): ");
        String type = sc.nextLine();

        Account account;

        if (type.equalsIgnoreCase("Savings")) {
            account = new SavAcct(name, accNo, 0);
        } else {
            account = new CurAcct(name, accNo, 0);
        }

        int choice;
        do {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Balance");
            if (account instanceof SavAcct)
                System.out.println("4. Compute Interest");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;
                case 3:
                    account.displayBalance();
                    break;
                case 4:
                    if (account instanceof SavAcct) {
                        ((SavAcct) account).computeAndDepositInterest();
                    } else {
                        System.out.println("Interest not applicable for current account.");
                    }
                    break;
                case 5:
                    System.out.println("Thank you for banking with us!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}

