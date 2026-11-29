public class Lesson008 {
    static final class BookCopy {
        private final String titleId;
        private final String copyId;
        private boolean borrowed;

        BookCopy(String titleId, String copyId) {
            this.titleId = titleId;
            this.copyId = copyId;
        }

        void borrow() {
            if (borrowed) {
                throw new IllegalStateException("Already borrowed");
            }
            borrowed = true;
        }
    }

    public static void main(String[] args) {
        var first = new BookCopy("BOOK-1", "COPY-A");
        var second = new BookCopy("BOOK-1", "COPY-B");
        first.borrow();
        check(first.titleId.equals(second.titleId) && !first.copyId.equals(second.copyId));
        check(first.borrowed && !second.borrowed);
        rejects(IllegalStateException.class, first::borrow);
        System.out.println("Lesson 008: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 008 check failed");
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
