import java.util.HashMap;
import java.util.Map;

public class Lesson091 {
    record RequestKey(String customer, String key) {}

    record Receipt(int orderNumber, int quantity) {}

    static final class Checkout {
        private final Map<RequestKey, Receipt> receipts = new HashMap<>();

        synchronized Receipt place(RequestKey key, int quantity) {
            if (quantity <= 0 || key.key().isBlank() || key.customer().isBlank()) {
                throw new IllegalArgumentException("Invalid request");
            }
            Receipt previous = receipts.get(key);
            if (previous != null) {
                if (previous.quantity() != quantity) {
                    throw new IllegalStateException("Idempotency key conflicts with a previous request");
                }
                return previous;
            }
            var receipt = new Receipt(receipts.size() + 1, quantity);
            receipts.put(key, receipt);
            return receipt;
        }
    }

    public static void main(String[] args) {
        var checkout = new Checkout();
        var key = new RequestKey("customer-A", "K");
        var first = checkout.place(key, 2);
        check(checkout.place(key, 2).equals(first));
        rejects(IllegalStateException.class, () -> checkout.place(key, 3));
        check(checkout.receipts.size() == 1);
        check(checkout.place(new RequestKey("customer-B", "K"), 3).orderNumber() == 2);
        System.out.println("Lesson 091: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 091 check failed");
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
