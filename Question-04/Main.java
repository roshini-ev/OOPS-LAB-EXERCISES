import java.util.Scanner;

/**
 * Question 04: Car Management System
 * Creates an array of Car objects, allows modifying a selected car, and displays car status.
 */
public class Main {
    String model;
    String color;

    public void start() {
        System.out.println(model + "(" + color + ") has started.");
    }

    public void stop() {
        System.out.println(model + "(" + color + ") has stopped.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of cars:");
        int n = sc.nextInt();
        sc.nextLine();

        Main[] cars = new Main[n];

        for (int i = 0; i < n; i++) {
            cars[i] = new Main();

            System.out.println("Enter model for car " + (i + 1) + ":");
            cars[i].model = sc.nextLine();
            if (cars[i].model.isEmpty()) {
                cars[i].model = "";
            }

            System.out.println("Enter color for car " + (i + 1) + ":");
            cars[i].color = sc.nextLine();
            if (cars[i].color.isEmpty()) {
                cars[i].color = "";
            }
        }

        System.out.println("\nDo you want to modify a car? (yes/no)");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            System.out.println("Enter car number:");
            int carNumber = sc.nextInt();
            sc.nextLine();

            int index = carNumber - 1;

            if (index >= 0 && index < n) {
                System.out.println("Enter new model:");
                cars[index].model = sc.nextLine();

                System.out.println("Enter new color:");
                cars[index].color = sc.nextLine();

                cars[index].start();
            } else {
                System.out.println("Invalid car number.");
            }
        }

        System.out.println("\nCar status:");
        for (int i = 0; i < n; i++) {
            cars[i].start();
            cars[i].start();
            cars[i].stop();
        }

        System.out.println("----------------------------");
        System.out.println("Name: VIVAKA ROSHINI P");
        System.out.println("Reg. no: 2117250020520");
        System.out.println("----------------------------");

        sc.close();
    }
}
