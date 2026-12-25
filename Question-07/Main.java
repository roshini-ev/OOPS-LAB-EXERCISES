import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Question 07: Division with Exception Handling
 * Demonstrates try-catch-finally handling InputMismatchException, ArithmeticException, and zero divisor.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int fn = sc.nextInt();
            int sn = sc.nextInt();
            if (sn == 0) {
                System.out.println("Cannot divide by zero");
            } else {
                System.out.println("Result=" + fn / sn);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input");
        } catch (ArithmeticException e) {
            System.out.println("Error:Division by zero is not allowed");
        } finally {
            System.out.println("Program execution completed");
            sc.close();
        }

        System.out.println("----------------------------");
        System.out.println("Name: Vivaka Roshini P");
        System.out.println("Reg. no: 2117250020520");
        System.out.println("----------------------------");
    }
}
