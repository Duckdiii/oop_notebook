import java.util.Locale;

public class Lesson025 {
    enum Currency {
        VND, USD, EUR;

        static Currency from(String code) {
            return valueOf(code.strip().toUpperCase(Locale.ROOT));
        }
    }

    public static void main(String[] args) {
        check(Currency.from(" vnd ") == Currency.from("VND"));
        check(Currency.from("usd") == Currency.USD);
        rejects(IllegalArgumentException.class, () -> Currency.from("ZZZ"));
        System.out.println("Lesson 025: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 025 check failed");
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
