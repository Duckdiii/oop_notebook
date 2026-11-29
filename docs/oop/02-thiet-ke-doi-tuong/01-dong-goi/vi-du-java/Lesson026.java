public class Lesson026 {
    static final class InventoryItem {
        private int stock;

        void receive(int quantity) {
            requirePositive(quantity);
            stock = Math.addExact(stock, quantity);
        }

        void dispatch(int quantity) {
            requirePositive(quantity);
            if (quantity > stock) {
                throw new IllegalStateException("Insufficient stock");
            }
            stock -= quantity;
        }

        private static void requirePositive(int quantity) {
            if (quantity <= 0) {
                throw new IllegalArgumentException("Expected a positive quantity");
            }
        }
    }

    public static void main(String[] args) {
        var item = new InventoryItem();
        item.receive(8);
        item.dispatch(3);
        rejects(IllegalStateException.class, () -> item.dispatch(6));
        rejects(IllegalArgumentException.class, () -> item.receive(0));
        check(item.stock == 5);
        System.out.println("Lesson 026: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 026 check failed");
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
