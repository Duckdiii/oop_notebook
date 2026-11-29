public class Lesson031 {
    record Slot(int start, int end) {
        Slot {
            if (start >= end) {
                throw new IllegalArgumentException("Empty or reversed slot");
            }
        }

        boolean overlaps(Slot other) {
            return start < other.end && other.start < end;
        }
    }

    public static void main(String[] args) {
        var first = new Slot(9, 10);
        check(!first.overlaps(new Slot(10, 11)));
        check(first.overlaps(new Slot(8, 11)));
        rejects(IllegalArgumentException.class, () -> new Slot(10, 10));
        System.out.println("Lesson 031: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 031 check failed");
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
