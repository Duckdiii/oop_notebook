public class Lesson074 {
    static final class TrackedResource implements AutoCloseable {
        private int closes;

        void consume() {
            throw new IllegalStateException("Read failed");
        }

        public void close() {
            closes++;
        }
    }

    static void use(TrackedResource resource) {
        try (resource) {
            resource.consume();
        }
    }

    public static void main(String[] args) {
        var resource = new TrackedResource();
        rejects(IllegalStateException.class, () -> use(resource));
        check(resource.closes == 1);
        System.out.println("Lesson 074: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 074 check failed");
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
