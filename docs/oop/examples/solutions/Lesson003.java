public class Lesson003 {
    record Circle(double radius) {
        Circle {
            if (!Double.isFinite(radius) || radius <= 0) {
                throw new IllegalArgumentException("Invalid radius");
            }
        }

        double area() {
            return Math.PI * radius * radius;
        }
    }

    public static void main(String[] args) {
        check(Math.abs(new Circle(2).area() - 12.566370614359172) < 1e-10);
        rejects(IllegalArgumentException.class, () -> new Circle(Double.POSITIVE_INFINITY));
        rejects(IllegalArgumentException.class, () -> new Circle(-2));
        System.out.println("Lesson 003: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 003 check failed");
        }
    }

    private static void rejects(Class<? extends RuntimeException> expected, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException error) {
            if (expected.isInstance(error)) {
                return;
            }
            throw error;
        }
        throw new AssertionError("Expected " + expected.getSimpleName());
    }
}
