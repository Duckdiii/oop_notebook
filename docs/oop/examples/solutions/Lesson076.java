import java.util.Map;

public class Lesson076 {
    record Customer(String id) {}

    static Customer read(Map<String, ?> dto) {
        if (!(dto.get("id") instanceof String id) || id.isBlank()) {
            throw new IllegalArgumentException("Missing or invalid customer ID");
        }
        return new Customer(id);
    }

    public static void main(String[] args) {
        check(read(Map.of("id", "A", "extra", 4)).equals(new Customer("A")));
        rejects(IllegalArgumentException.class, () -> read(Map.of("extra", 4)));
        rejects(IllegalArgumentException.class, () -> read(Map.of("id", 4)));
        System.out.println("Lesson 076: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 076 check failed");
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
