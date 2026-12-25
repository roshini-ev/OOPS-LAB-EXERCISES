import java.util.Scanner;

class Shapem {
    double calculateArea() {
        return 0;
    }
}

class Circlem extends Shapem {
    double radius;

    Circlem(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return 3.14 * radius * radius;
    }
}

class Rectanglem extends Shapem {
    int length;
    int width;

    Rectanglem(int length, int width) {
        this.length = length;
        this.width = width;
    }

    int calculateRectangleArea() {
        return length * width;
    }
}

/**
 * Question 05: Shape Area Calculator (Inheritance & Method Overriding)
 * Calculates the area of a Circle and a Rectangle from user-provided dimensions.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Radius: ");
        double radius = sc.nextDouble();
        System.out.print("Length: ");
        int length = sc.nextInt();
        System.out.print("Breadth: ");
        int width = sc.nextInt();

        Circlem circle = new Circlem(radius);
        Rectanglem rectangle = new Rectanglem(length, width);

        System.out.println("Area of Circle = " + circle.calculateArea());
        System.out.println("Area of Rectangle = " + rectangle.calculateRectangleArea());
        System.out.println("--------------------------");
        System.out.println("NAME: VIVAKA ROSHINI P");
        System.out.println("REG. NO.: 2117250020520");
        System.out.println("--------------------------");
        sc.close();
    }
}
