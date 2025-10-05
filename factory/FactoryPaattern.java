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

class ShapeFactory {

    public Shape getShape(String shapeType) {
        switch(shapeType.toLowerCase()) {
            case "circle":
                return new Circle();
            case "rectangle":
                return new Rectangle();
            case "square":
                return new Square();
            default:
                return null;        
        }
    }
}
public class FactoryPaattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShapeFactory factory = new ShapeFactory();
        Shape shape;

        String shapeType = sc.nextLine();
        shape = factory.getShape(shapeType);
        
        if (shape != null) {
            shape.draw();
        } else {
            System.out.println("Invalid shape type");
        }
    }
}