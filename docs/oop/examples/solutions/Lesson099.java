import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lesson099 {
    record Order(int version, List<String> lines) {
        Order {
            lines = List.copyOf(lines);
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("Order is empty");
            }
        }
    }

    interface Orders {
        boolean save(String id, Order order, int expectedVersion);

        Order get(String id);
    }

    static final class MemoryOrders implements Orders {
        private final Map<String, Order> orders = new HashMap<>();

        public synchronized boolean save(String id, Order order, int expectedVersion) {
            Order previous = orders.get(id);
            int currentVersion = previous == null ? 0 : previous.version();
            if (currentVersion != expectedVersion || order.version() != expectedVersion + 1) {
                return false;
            }
            orders.put(id, order);
            return true;
        }

        public synchronized Order get(String id) {
            return orders.get(id);
        }
    }

    record Endpoint(Orders orders) {
        boolean post(String id, String sku) {
            return orders.save(id, new Order(1, List.of(sku)), 0);
        }
    }

    static void verifyAdapter(Orders store) {
        check(store.save("A", new Order(1, List.of("X")), 0));
        check(!store.save("A", new Order(1, List.of("Y")), 0));
        check(store.get("A").lines().equals(List.of("X")));
    }

    public static void main(String[] args) {
        rejects(IllegalArgumentException.class, () -> new Order(1, List.of()));
        verifyAdapter(new MemoryOrders());
        var store = new MemoryOrders();
        check(new Endpoint(store).post("B", "BOOK"));
        check(store.get("B").equals(new Order(1, List.of("BOOK"))));
        System.out.println("Lesson 099: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 099 check failed");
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
