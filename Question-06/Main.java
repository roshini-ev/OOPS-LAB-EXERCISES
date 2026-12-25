import java.util.Scanner;

interface Bank {
    void initialBalance(double a);
    void withdraw(double a);
    void deposit(double a);
    double getBalance();
}

class Operations implements Bank {
    private double balance = 0.0;

    @Override
    public void initialBalance(double a) {
        if (a < 0) {
            this.balance = 0.0;
        } else {
            this.balance = a;
        }
    }

    @Override
    public void withdraw(double a) {
        if (a > 0 && balance >= a) {
            balance -= a;
            System.out.println("withdrawal successful");
        } else if (a > balance) {
            System.out.println("Withdrawal fails with Insufficient balance");
        } else {
            System.out.println("Invalid withdrawal amount");
        }
    }

    @Override
    public void deposit(double a) {
        if (a > 0) {
            balance += a;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }
}

/**
 * Question 06: Bank Account Operations (Interface Implementation)
 * Interactive menu-driven banking application supporting deposit, withdrawal, and balance check.
 */
public class Main {
    public static void main(String[] args) {
        Bank bankAccount = new Operations();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Initial Balance: ");
        double initial = sc.nextDouble();
        bankAccount.initialBalance(initial);

        while (true) {
            System.out.print("1 for Deposit, 2 for Withdraw, 3 for Balance, 4 for Exit: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Deposit Amount: ");
                double dep = sc.nextDouble();
                bankAccount.deposit(dep);
                System.out.printf("Balance = %.2f\n", bankAccount.getBalance());
            } else if (choice == 2) {
                System.out.print("Enter Withdrawal Amount: ");
                double wth = sc.nextDouble();
                bankAccount.withdraw(wth);
                System.out.printf("Balance = %.2f\n", bankAccount.getBalance());
            } else if (choice == 3) {
                System.out.printf("Balance = %.2f\n", bankAccount.getBalance());
            } else if (choice == 4) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
        System.out.println("----------------------------");
        System.out.println("Name: Vivaka Roshini P");
        System.out.println("Reg. no: 2117250020520");
        System.out.println("----------------------------");
    }
}
