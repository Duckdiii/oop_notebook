public class Lesson015 {
    enum Status { DRAFT, CONFIRMED, CANCELLED }

    static final class Order {
        private Status status = Status.DRAFT;

        void confirm() {
            requireDraft();
            status = Status.CONFIRMED;
        }

        void cancel() {
            requireDraft();
            status = Status.CANCELLED;
        }

        private void requireDraft() {
            if (status != Status.DRAFT) {
                throw new IllegalStateException("Expected a draft");
            }
        }
    }

    public static void main(String[] args) {
        var draft = new Order();
        draft.confirm();
        check(draft.status == Status.CONFIRMED);
        var cancelled = new Order();
        cancelled.cancel();
        rejects(IllegalStateException.class, cancelled::confirm);
        check(cancelled.status == Status.CANCELLED);
        System.out.println("Lesson 015: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 015 check failed");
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
