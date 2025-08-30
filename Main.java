import java.util.Scanner;
import java.lang.Math;

public class Main {

    public static long factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean Calculation = true;

        System.out.println("Advance Calculator!");

        while (Calculation) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exponentiation");
            System.out.println("6. Trigonometric Functions (sin, cos, tan)");
            System.out.println("7. Logarithm");
            System.out.println("8. Factorial");
            System.out.println("9. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter 1st number: ");
                    double add1 = scanner.nextDouble();
                    System.out.print("Enter 2nd number: ");
                    double add2 = scanner.nextDouble();
                    System.out.println("Result: " + (add1 + add2));
                    break;

                case 2:
                    System.out.print("Enter 1st number: ");
                    double sub1 = scanner.nextDouble();
                    System.out.print("Enter 2nd number: ");
                    double sub2 = scanner.nextDouble();
                    System.out.println("Result: " + (sub1 - sub2));
                    break;

                case 3:
                    System.out.print("Enter 1st number: ");
                    double mul1 = scanner.nextDouble();
                    System.out.print("Enter 2nd number: ");
                    double mul2 = scanner.nextDouble();
                    System.out.println("Result: " + (mul1 * mul2));
                    break;

                case 4:
                    System.out.print("Enter 1st numbers: ");
                    double div1 = scanner.nextDouble();
                    System.out.print("Enter 2nd number: ");
                    double div2 = scanner.nextDouble();
                    if (div2 != 0) {
                        System.out.println("Result: " + (div1 / div2));
                    } else {
                        System.out.println("Error: Division by zero Error!");
                    }
                    break;

                case 5:
                    System.out.print("Enter base: ");
                    double base = scanner.nextDouble();
                    System.out.print("Enter exponent: ");
                    double exponent = scanner.nextDouble();
                    System.out.println("Result: " + Math.pow(base, exponent));
                    break;

                case 6:
                    System.out.print("Enter angle in degrees: ");
                    double angle = scanner.nextDouble();
                    double radians = Math.toRadians(angle);
                    System.out.println("sin(" + angle + ") = " + Math.sin(radians));
                    System.out.println("cos(" + angle + ") = " + Math.cos(radians));
                    System.out.println("tan(" + angle + ") = " + Math.tan(radians));
                    break;

                case 7:
                    System.out.print("Enter a number: ");
                    double num = scanner.nextDouble();
                    if (num > 0) {
                        System.out.println("Natural Logarithm (ln): " + Math.log(num));
                        System.out.println("Logarithm base 10 (log10): " + Math.log10(num));
                    } else {
                        System.out.println("Error: Logarithm of non-positive numbers is undefined.");
                    }
                    break;

                case 8:
                    System.out.print("Enter a non-negative integer: ");
                    int n = scanner.nextInt();
                    if (n >= 0) {
                        System.out.println("Factorial of " + n + " is " + factorial(n));
                    } else {
                        System.out.println("Error: Factorial of negative numbers is undefined.");
                    }
                    break;

                case 9:
                    Calculation = false;
                    System.out.println("Thank you for using the Advanced Calculator.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
