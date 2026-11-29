public class Lesson027 {
    record EmailAddress(String value) {
        EmailAddress {
            int at = value.indexOf('@');
            if (at <= 0 || at == value.length() - 1 || at != value.lastIndexOf('@')
                    || value.codePoints().anyMatch(Character::isWhitespace)) {
                throw new IllegalArgumentException("Invalid email");
            }
        }
    }

    public static void main(String[] args) {
        check(new EmailAddress("a@example.org").equals(new EmailAddress("a@example.org")));
        rejects(IllegalArgumentException.class, () -> new EmailAddress("@example.org"));
        rejects(IllegalArgumentException.class, () -> new EmailAddress("a@"));
        rejects(IllegalArgumentException.class, () -> new EmailAddress("a@b@c"));
        System.out.println("Lesson 027: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 027 check failed");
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
