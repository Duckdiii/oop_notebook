import java.util.HashMap;
import java.util.Map;

public class Lesson093 {
    record ReservationRequested(String orderId, String sku, int quantity) {}

    static final class Ordering {
        record Line(String sku, int quantity, long unitPrice) {}

        ReservationRequested reserve(String orderId, Line line) {
            return new ReservationRequested(orderId, line.sku(), line.quantity());
        }
    }

    static final class Inventory {
        private final Map<String, Integer> available = new HashMap<>(Map.of("A", 4));

        boolean reserve(ReservationRequested request) {
            int current = available.getOrDefault(request.sku(), 0);
            if (request.quantity() <= 0 || request.quantity() > current) {
                return false;
            }
            available.put(request.sku(), current - request.quantity());
            return true;
        }
    }

    public static void main(String[] args) {
        var ordering = new Ordering();
        var inventory = new Inventory();
        check(!inventory.reserve(ordering.reserve("1", new Ordering.Line("A", 5, 70))));
        check(inventory.reserve(ordering.reserve("2", new Ordering.Line("A", 4, 90))));
        check(inventory.available.get("A") == 0);
        System.out.println("Lesson 093: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 093 check failed");
        }
    }
}
