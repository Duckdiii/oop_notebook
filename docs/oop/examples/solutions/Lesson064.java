import java.util.Objects;

public class Lesson064 {
    interface Logger {
        Logger NONE = message -> {};

        void info(String message);
    }

    record Checkout(String shippingMethod, Logger logger) {
        Checkout {
            if (shippingMethod == null || shippingMethod.isBlank()) {
                throw new IllegalArgumentException("Shipping method is required");
            }
            Objects.requireNonNull(logger);
        }

        String finish() {
            logger.info("Shipping selected");
            return shippingMethod;
        }
    }

    public static void main(String[] args) {
        check(new Checkout("pickup", Logger.NONE).finish().equals("pickup"));
        rejects(IllegalArgumentException.class, () -> new Checkout(null, Logger.NONE));
        System.out.println("Lesson 064: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 064 check failed");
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
