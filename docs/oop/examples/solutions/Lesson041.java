public class Lesson041 {
    interface ShippingPolicy {
        long fee(long weightGrams);
    }

    static long quote(long grams, ShippingPolicy policy) {
        if (grams <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        return policy.fee(grams);
    }

    public static void main(String[] args) {
        ShippingPolicy standard = grams -> 10_000 + 2 * grams;
        ShippingPolicy express = grams -> 20_000 + 5 * grams;
        check(quote(1_000, standard) == 12_000);
        check(quote(1_000, express) == 25_000);
        rejects(IllegalArgumentException.class, () -> quote(0, express));
        System.out.println("Lesson 041: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 041 check failed");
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
