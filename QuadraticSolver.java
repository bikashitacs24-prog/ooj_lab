import java.util.Scanner;

public class QuadraticSolver{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read coefficients
        System.out.print("Enter coefficient a: ");
        double a = input.nextDouble();

        System.out.print("Enter coefficient b: ");
        double b = input.nextDouble();

        System.out.print("Enter coefficient c: ");
        double c = input.nextDouble();

        // Check if a is zero (not a quadratic equation)
        if (a == 0) {
            System.out.println("This is not a quadratic equation (a cannot be zero).");
        } else {
            // Calculate discriminant
            double discriminant = b * b - 4 * a * c;

            if (discriminant > 0) {
                // Two distinct real roots
                double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                System.out.println("Two real solutions:");
                System.out.println("x1 = " + root1);
                System.out.println("x2 = " + root2);
            } else if (discriminant == 0) {
                // One real root (double root)
                double root = -b / (2 * a);
                System.out.println("One real solution:");
                System.out.println("x = " + root);
            } else {
                // No real roots
                System.out.println("There are no real solutions.");
            }
        }

        input.close();
    }
}
