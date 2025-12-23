import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount in INR: ");
        double inr = sc.nextDouble();

        System.out.println("1. INR to USD");
        System.out.println("2. INR to EUR");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("USD: " + (inr * 0.012));
        } 
        else if (choice == 2) {
            System.out.println("EUR: " + (inr * 0.011));
        } 
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
