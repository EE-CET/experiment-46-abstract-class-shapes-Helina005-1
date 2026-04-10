// Abstract base class
abstract class Shape {
    // Abstract method (empty method body)
    abstract void numberOfSides();
}

// Subclass for Rectangle
class Rectangle extends Shape {
    @Override
    void numberOfSides() {
        System.out.println("Rectangle has 4 sides");
    }
}

// Subclass for Triangle
class Triangle extends Shape {
    @Override
    void numberOfSides() {
        System.out.println("Triangle has 3 sides");
    }
}

// Subclass for Hexagon
class Hexagon extends Shape {
    @Override
    void numberOfSides() {
        System.out.println("Hexagon has 6 sides");
    }
}

// Main class to execute the program
public class AbstractShapes {
    public static void main(String[] args) {
        // Create objects of each shape and call their methods
        Shape rectangle = new Rectangle();
        rectangle.numberOfSides();

        Shape triangle = new Triangle();
        triangle.numberOfSides();

        Shape hexagon = new Hexagon();
        hexagon.numberOfSides();
    }
}