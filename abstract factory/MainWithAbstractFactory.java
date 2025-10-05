import java.util.Scanner;
interface Shape {
    void draw();
}
interface Color {
    void fill();
}
// classes for shapes
class Circle implements Shape {
    
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Square implements Shape {
    
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

class Rectancle implements Shape {
    
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

// classes for colors
class Red implements Color {
    public void fill() {
        System.out.println("Filling with Red color");
    }
}

class Green implements Color {
    public void fill() {
        System.out.println("Filling with Green color");
    }
}

class Blue implements Color {
    public void fill() {
        System.out.println("Filling with Blue color");
    }
}


abstract class AbstractFactory {
    abstract Shape getShape(String shapeType);
    abstract Color getColor(String colorType);
}

class ShapeFactory extends AbstractFactory {
    public Shape getShape(String shapeType) {
        switch(shapeType.toLowerCase()) {
            case "circle":
                return new Circle();
            case "square":
                return new Square();
            case "rectangle":
                return new Rectancle();
            default:
                return null;    
        }
    }

    public Color getColor(String colorType) {
        return null;
    }
}

class ColorFactory extends AbstractFactory {
    public Shape getShape(String shapeType) {
        return null;
    }

    public Color getColor(String colorType) {
        switch(colorType.toLowerCase()) {
            case "red":
                return new Red();
            case "green":
                return new Green();
            case "blue":
                return new Blue();
            default:
                return null;    
        }
    }
}

class FactoryProducer {
    public static AbstractFactory getFactory(String choice) {
        if(choice.equalsIgnoreCase("shape")) {
            return new ShapeFactory();
        } else if(choice.equalsIgnoreCase("color")) {
            return new ColorFactory();
        }

        return null;
    }
}

public class MainWithAbstractFactory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String shape = sc.nextLine();
        String color = sc.nextLine();
        AbstractFactory shapeFactory = FactoryProducer.getFactory("shape");

        Shape shape1 = shapeFactory.getShape(shape);
        shape1.draw();

        AbstractFactory colorFactory = FactoryProducer.getFactory("color");
        Color color1 = colorFactory.getColor(color);

        color1.fill();
        sc.close();
    }
}
