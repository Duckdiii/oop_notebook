import java.util.List;

public class Lesson044 {
    interface Shape {
        int area();
    }

    static class Rectangle implements Shape {
        int width = 2;
        int height = 2;

        void setWidth(int width) {
            this.width = width;
        }

        public int area() {
            return width * height;
        }
    }

    static final class BrokenSquare extends Rectangle {
        @Override
        void setWidth(int side) {
            super.setWidth(side);
            height = side;
        }
    }

    record Square(int side) implements Shape {
        public int area() {
            return side * side;
        }
    }

    static boolean respectsResizeContract(Rectangle rectangle) {
        int oldHeight = rectangle.height;
        rectangle.setWidth(5);
        return rectangle.width == 5 && rectangle.height == oldHeight;
    }

    public static void main(String[] args) {
        check(respectsResizeContract(new Rectangle()));
        check(!respectsResizeContract(new BrokenSquare()));
        List<Shape> shapes = List.of(new Rectangle(), new Square(3));
        check(shapes.stream().mapToInt(Shape::area).sum() == 13);
        System.out.println("Lesson 044: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 044 check failed");
        }
    }
}
