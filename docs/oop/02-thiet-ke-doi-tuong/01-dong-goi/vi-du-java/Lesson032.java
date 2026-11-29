public class Lesson032 {
    enum Status { DRAFT, CONFIRMED, SHIPPED, CANCELLED }

    static final class Order {
        private Status status = Status.DRAFT;

        void confirm() {
            transition(Status.DRAFT, Status.CONFIRMED);
        }

        void ship() {
            transition(Status.CONFIRMED, Status.SHIPPED);
        }

        void cancel() {
            transition(Status.DRAFT, Status.CANCELLED);
        }

        private void transition(Status expected, Status next) {
            if (status != expected) {
                throw new IllegalStateException("Invalid transition");
            }
            status = next;
        }
    }

    public static void main(String[] args) {
        var order = new Order();
        rejects(IllegalStateException.class, order::ship);
        check(order.status == Status.DRAFT);
        order.confirm();
        order.ship();
        check(order.status == Status.SHIPPED);
        var cancelled = new Order();
        cancelled.cancel();
        rejects(IllegalStateException.class, cancelled::confirm);
        check(cancelled.status == Status.CANCELLED);
        System.out.println("Lesson 032: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 032 check failed");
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
