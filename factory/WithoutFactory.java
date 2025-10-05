import java.util.Scanner;

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

class Triangle implements Shape {
    public void draw() {
        System.out.println("Drawing a Triangle");
    }
}

public class WithoutFactory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String shapeType = sc.nextLine();
        Shape shape;

        if (shapeType.equalsIgnoreCase("circle")) {
            shape = new Circle();
        } else if (shapeType.equalsIgnoreCase("rectangle")) {
            shape = new Rectangle();
        } else if (shapeType.equalsIgnoreCase("square")) {
            shape = new Square();
        } else {
            shape = null;
        }

        if (shape != null) {
            shape.draw();
        } else {
            System.out.println("Invalid shape type");
        }
    }
}
