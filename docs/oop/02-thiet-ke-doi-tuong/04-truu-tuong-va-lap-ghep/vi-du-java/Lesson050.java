import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Lesson050 {
    record Order(String id) {}

    interface Repository {
        void save(Order order);

        Optional<Order> find(String id);
    }

    static final class MemoryRepository implements Repository {
        private final Map<String, Order> orders = new HashMap<>();

        public void save(Order order) {
            orders.put(order.id(), order);
        }

        public Optional<Order> find(String id) {
            return Optional.ofNullable(orders.get(id));
        }
    }

    static void checkContract(Repository store) {
        check(store.find("missing").isEmpty());
        var order = new Order("A");
        store.save(order);
        check(store.find("A").orElseThrow().equals(order));
    }

    public static void main(String[] args) {
        checkContract(new MemoryRepository());
        System.out.println("Lesson 050: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 050 check failed");
        }
    }
}
