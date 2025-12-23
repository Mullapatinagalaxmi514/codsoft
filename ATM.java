import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();
                balance += amount;
                System.out.println("Deposited successfully.");
            } 
            else if (choice == 2) {
                System.out.print("Enter withdraw amount: ");
                double amount = sc.nextDouble();
                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdraw successful.");
                } else {
                    System.out.println("Insufficient balance.");
                }
            } 
            else if (choice == 3) {
                System.out.println("Current balance: " + balance);
            } 
            else if (choice == 4) {
                System.out.println("Thank you for using ATM.");
                break;
            } 
            else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }
}
