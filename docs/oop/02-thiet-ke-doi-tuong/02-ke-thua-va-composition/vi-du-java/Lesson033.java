import java.util.List;

public class Lesson033 {
    interface Shape {
        double area();
    }

    record Circle(double radius) implements Shape {
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    record Rectangle(double width, double height) implements Shape {
        public double area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(2), new Rectangle(2, 3));
        double total = shapes.stream().mapToDouble(Shape::area).sum();
        check(Math.abs(total - (4 * Math.PI + 6)) < 1e-10);
        System.out.println("Lesson 033: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 033 check failed");
        }
    }
}
