public class Lesson089 {
    interface State {
        default State confirm() {
            throw new IllegalStateException("Cannot confirm");
        }

        default State ship() {
            throw new IllegalStateException("Cannot ship");
        }
    }

    record Draft() implements State {
        public State confirm() {
            return new Confirmed();
        }
    }

    record Confirmed() implements State {
        public State ship() {
            return new Shipped();
        }
    }

    record Shipped() implements State {}

    public static void main(String[] args) {
        State draft = new Draft();
        rejects(IllegalStateException.class, draft::ship);
        State confirmed = draft.confirm();
        check(confirmed instanceof Confirmed);
        rejects(IllegalStateException.class, confirmed::confirm);
        State shipped = confirmed.ship();
        check(shipped instanceof Shipped);
        rejects(IllegalStateException.class, shipped::confirm);
        rejects(IllegalStateException.class, shipped::ship);
        System.out.println("Lesson 089: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 089 check failed");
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
