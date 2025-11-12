import java.util.Scanner;

public class Main {
    // BANKING PROGRAM

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println();
            System.out.println("-------- BANKING PROGRAM --------");
            System.out.println("1: Show Balance");
            System.out.println("2: Deposit");
            System.out.println("3: Withdraw");
            System.out.println("4: Exit");
            System.out.println();

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> {
                    isRunning = false;
                    System.out.println("Thank you for using our bank!");
                }
                default -> System.out.println("Invalid Choice.... Try again!");
            }
        }
    }

    static void showBalance(double balance) {
        System.out.printf("Current Balance: %.2f\n", balance);
    }

    static double deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        if (amount <= 0) {
            System.out.println("Amount cannot be zero or negative!");
            return 0;
        } else {
            System.out.printf("Successfully deposited: %.2f\n", amount);
            return amount;
        }
    }

    static double withdraw(double balance) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Amount cannot be negative or zero!");
            return 0;
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
            return 0;
        } else {
            System.out.printf("Successfully withdrawn: %.2f\n", amount);
            return amount;
        }
    }
}