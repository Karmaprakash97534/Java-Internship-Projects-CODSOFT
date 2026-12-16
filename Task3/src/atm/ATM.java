package atm;


import java.util.Scanner;

public class ATM {

    private BankAccount account;
    private Scanner sc;

    public ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Available Balance: Rs. "
                + account.checkBalance());
    }

    // Deposit money
    public void deposit(double amount) {
        account.deposit(amount);
        checkBalance();
    }

    // Withdraw money
    public void withdraw(double amount) {
        account.withdraw(amount);
        checkBalance();
    }

    // ATM user interface
    public void start() {

        int choice = 0;

        System.out.println("================================");
        System.out.println("       WELCOME TO ATM");
        System.out.println("================================");

        while (choice != 4) {

            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");

                    if (sc.hasNextDouble()) {
                        double depositAmount = sc.nextDouble();
                        deposit(depositAmount);
                    } else {
                        System.out.println("Please enter a valid amount!");
                        sc.next();
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");

                    if (sc.hasNextDouble()) {
                        double withdrawAmount = sc.nextDouble();
                        withdraw(withdrawAmount);
                    } else {
                        System.out.println("Please enter a valid amount!");
                        sc.next();
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);

        ATM atm = new ATM(account);

        atm.start();
    }
}
