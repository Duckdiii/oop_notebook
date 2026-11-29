public class Lesson001 {
    record Rectangle(int width, int height) {
        Rectangle {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Sides must be positive");
            }
        }

        int area() {
            return Math.multiplyExact(width, height);
        }
    }

    public static void main(String[] args) {
        check(new Rectangle(2, 3).area() == 6);
        check(new Rectangle(3, 4).area() == 12);
        rejects(IllegalArgumentException.class, () -> new Rectangle(0, 3));
        System.out.println("Lesson 001: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 001 check failed");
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
