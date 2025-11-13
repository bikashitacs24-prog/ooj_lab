import java.util.Scanner;

// Abstract class Shape
abstract class Shape {
    int dim1, dim2;

    Shape(int a, int b) {
        dim1 = a;
        dim2 = b;
    }

    // Abstract method to print area
    abstract void printArea();
}

// Rectangle class
class Rectangle extends Shape {
    Rectangle(int a, int b) {
        super(a, b);
    }

    void printArea() {
        double area = dim1 * dim2;
        System.out.println("Area of Rectangle: " + area);
    }
}

// Triangle class
class Triangle extends Shape {
    Triangle(int a, int b) {
        super(a, b);
    }

    void printArea() {
        double area = 0.5 * dim1 * dim2;
        System.out.println("Area of Triangle: " + area);
    }
}

// Circle class
class Circle extends Shape {
    Circle(int radius) {
        super(radius, 0); // second parameter unused
    }

    void printArea() {
        double area = 3.14 * dim1 * dim1;
        System.out.println("Area of Circle: " + area);
    }
}

// Main class to test the program
public class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter dimensions for rectangle:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Enter dimensions for triangle:");
        int c = sc.nextInt();
        int d = sc.nextInt();
        System.out.println("Enter radius for circle:");
        int r = sc.nextInt();
        sc.close();
        Rectangle rect = new Rectangle(a,b);
        Triangle tri = new Triangle(c,d);
        Circle cir = new Circle(r);

        rect.printArea();
        tri.printArea();
        cir.printArea();
    }
}

