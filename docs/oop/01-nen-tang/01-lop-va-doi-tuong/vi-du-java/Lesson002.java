public class Lesson002 {
    record Student(String id, int score) {
        Student {
            if (id == null || id.isBlank() || score < 0 || score > 10) {
                throw new IllegalArgumentException("Invalid student");
            }
        }
    }

    public static void main(String[] args) {
        check(new Student("S1", 0).score() == 0);
        check(new Student("S2", 10).score() == 10);
        rejects(IllegalArgumentException.class, () -> new Student("S3", -1));
        rejects(IllegalArgumentException.class, () -> new Student("S3", 11));
        rejects(IllegalArgumentException.class, () -> new Student(" ", 5));
        System.out.println("Lesson 002: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 002 check failed");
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
