import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int total = 0;

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int mark;
            // Input validation loop
            do {
                System.out.print("Enter marks for subject " + i + " (0-100): ");
                mark = sc.nextInt();
                if (mark < 0 || mark > 100) {
                    System.out.println("Invalid marks! Please enter a value between 0 and 100.");
                }
            } while (mark < 0 || mark > 100);

            total += mark;
        }

        double average = (double) total / n;

        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average Percentage: " + String.format("%.2f", average));

        // Grade calculation
        if (average >= 90)
            System.out.println("Grade: A");
        else if (average >= 75)
            System.out.println("Grade: B");
        else if (average >= 60)
            System.out.println("Grade: C");
        else if (average >= 40)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");

        sc.close();
    }
}
