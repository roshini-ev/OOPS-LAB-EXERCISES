import java.util.Scanner;

/**
 * Question 01: Sum of Natural Numbers from 1 to N
 * Reads an integer N from standard input and prints the sum from 1 to N.
 * Displays an error message if N is negative.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input: N cannot be negative.");
        } else {
            int sum = 0;
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
            System.out.println("Sum from 1 to " + n + " is: " + sum);
        }

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name:VIVAKA ROSHINI.P");
        System.out.println("Reg no:2117250020520");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
        sc.close();
    }
}
