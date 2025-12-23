import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];
        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter student name: ");
            names[i] = sc.next();

            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        System.out.println("\n--- Student Details ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(names[i] + " : " + marks[i]);
        }

        sc.close();
    }
}
