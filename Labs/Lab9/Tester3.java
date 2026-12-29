
import java.util.Scanner;

class Shape {
    String name;
    double perimeter;
    double area;

    double getArea() {
        return this.area;
    }

    double getPerimeter() {
        return this.perimeter;
    }

    void setArea(double area) {
        this.area = area;
    }

    void setPerimeter(double perimeter) {
        this.perimeter = perimeter;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.printf("Perimeter: %.2f%n", perimeter);
        System.out.printf("Area: %.2f%n", area);
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.name = "Rectangle";
        this.length = length;
        this.width = width;

        setPerimeter(2 * length + 2 * width);
        setArea(length * width);
    }
}

class Square extends Shape {
    double length;

    Square(double length) {
        this.name = "Square";
        this.length = length;

        setPerimeter(4 * length);
        setArea(Math.pow(length, 2));
    }
}

class Circle extends Shape {
    double diameter;

    Circle(double diameter) {
        this.name = "Circle";
        this.diameter = diameter;

        setPerimeter(Math.PI * diameter);
        setArea(Math.PI * Math.pow(diameter / 2, 2));
    }
}

public class Tester3 {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        System.out.println("Length:");
        double length = input.nextDouble();

        System.out.println("Width:");
        double width = input.nextDouble();

        Rectangle rectangle = new Rectangle(length, width);
        rectangle.display();

        System.out.println("Square Length:");
        double side = input.nextDouble();

        Square square = new Square(side);
        square.display();

        System.out.println("Diameter:");
        double diameter = input.nextDouble();

        Circle circle = new Circle(diameter);
        circle.display();

        input.close();
    }
}
