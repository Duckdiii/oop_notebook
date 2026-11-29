public class Lesson069 {
    record Formatter(String prefix) {
        Formatter {
            if (prefix == null || prefix.isBlank()) {
                throw new IllegalArgumentException("Missing prefix");
            }
        }

        String format(String value) {
            return prefix + value;
        }
    }

    public static void main(String[] args) {
        check(new Formatter("INV-").format("123").equals("INV-123"));
        rejects(IllegalArgumentException.class, () -> new Formatter(" "));
        System.out.println("Lesson 069: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 069 check failed");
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
