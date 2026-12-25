import java.util.Scanner;

/**
 * Question 03: Recursive Fibonacci Series and Function Call Counter
 * Prints the first N Fibonacci numbers, the N-th Fibonacci value, and total recursive calls.
 */
public class Main {
    static int count = 0;

    static int fibonacci(int n) {
        count++;
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        // Reset counter to measure calls specifically for the N-th term (0-indexed: n - 1)
        count = 0;
        int value = fibonacci(n - 1);

        System.out.println();
        System.out.println("Fibonacci value = " + value);
        System.out.println("Function Calls = " + count);
        System.out.println("--------------------------");
        System.out.println("Name: Vivaka Roshini P");
        System.out.println("Reg No.:2117250020520");
        System.out.println("--------------------------");
        sc.close();
    }
}
