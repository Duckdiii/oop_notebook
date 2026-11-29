import java.util.ArrayList;
import java.util.List;

public class Lesson095 {
    record Order(String id, List<Long> lines) {}

    record OrderRow(String id, long total) {}

    interface OrderList {
        List<OrderRow> page(int size);
    }

    static final class Store implements OrderList {
        private final List<Order> orders = new ArrayList<>();
        private List<OrderRow> projection = List.of();
        private int pageReads;

        void place(Order order) {
            orders.add(order);
        }

        void refreshProjection() {
            projection = orders.stream().map(order -> new OrderRow(order.id(),
                    order.lines().stream().mapToLong(Long::longValue).sum())).toList();
        }

        public List<OrderRow> page(int size) {
            pageReads++;
            return projection.stream().limit(size).toList();
        }
    }

    public static void main(String[] args) {
        var store = new Store();
        OrderList query = store;
        store.place(new Order("A", List.of(40L, 60L)));
        check(query.page(5).isEmpty() && store.pageReads == 1);
        store.refreshProjection();
        int before = store.pageReads;
        check(query.page(5).equals(List.of(new OrderRow("A", 100))));
        check(store.pageReads - before == 1);
        System.out.println("Lesson 095: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 095 check failed");
        }
    }
}
