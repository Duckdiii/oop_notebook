import java.util.HashMap;
import java.util.Map;

public class Lesson098 {
    interface PlaceOrder {
        void place(String id, int quantity);
    }

    interface Orders {
        void save(String id, int quantity);
    }

    record PlaceOrderUseCase(Orders orders) implements PlaceOrder {
        public void place(String id, int quantity) {
            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
            orders.save(id, quantity);
        }
    }

    record RequestAdapter(PlaceOrder orders) {
        void post(String id, String quantity) {
            orders.place(id, Integer.parseInt(quantity));
        }
    }

    public static void main(String[] args) {
        var storage = new HashMap<String, Integer>();
        PlaceOrder useCase = new PlaceOrderUseCase(storage::put);
        var adapter = new RequestAdapter(useCase);
        useCase.place("A", 2);
        adapter.post("B", "3");
        rejects(IllegalArgumentException.class, () -> useCase.place("C", 0));
        rejects(IllegalArgumentException.class, () -> adapter.post("D", "0"));
        check(storage.equals(Map.of("A", 2, "B", 3)));
        System.out.println("Lesson 098: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 098 check failed");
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
