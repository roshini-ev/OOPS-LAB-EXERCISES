import java.util.Scanner;

/**
 * Question 02: Prime Number Checker and Range Finder
 * Accepts either a single integer (checks if prime) or two integers (prints all primes in range).
 */
public class Main {
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            String input = sc.nextLine();
            String[] a = input.trim().split("\\s+");

            if (a.length == 1) {
                int n = Integer.parseInt(a[0]);
                if (isPrime(n)) {
                    System.out.println(n + " is Prime");
                } else {
                    System.out.println(n + " is Not Prime");
                }
            } else if (a.length == 2) {
                int start = Integer.parseInt(a[0]);
                int end = Integer.parseInt(a[1]);
                System.out.print("Prime numbers between " + start + " and " + end + ": ");
                for (int i = start; i <= end; i++) {
                    if (isPrime(i)) {
                        System.out.print(i + " ");
                    }
                }
            } else {
                System.out.println("Invalid input! Please enter a valid integer.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }

        sc.close();
        System.out.println("");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("VIVAKA ROSHINI.P");
        System.out.println("Reg no:2117250020520");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
    }
}
