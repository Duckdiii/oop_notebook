import java.util.HashMap;
import java.util.Map;

public class Lesson097 {
    static final class Inventory {
        private final Map<String, Integer> held = new HashMap<>();
        private int available = 5;

        void reserve(String order, int amount) {
            if (amount <= 0 || amount > available || held.containsKey(order)) {
                throw new IllegalStateException("Cannot reserve");
            }
            held.put(order, amount);
            available -= amount;
        }

        void release(String order) {
            Integer amount = held.remove(order);
            if (amount != null) {
                available += amount;
            }
        }
    }

    record ReservationSaga(Inventory inventory) {
        void paymentFailed(String order) {
            inventory.release(order);
        }
    }

    public static void main(String[] args) {
        var inventory = new Inventory();
        var saga = new ReservationSaga(inventory);
        inventory.reserve("A", 3);
        check(inventory.available == 2);
        saga.paymentFailed("A");
        saga.paymentFailed("A");
        check(inventory.available == 5 && inventory.held.isEmpty());
        System.out.println("Lesson 097: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 097 check failed");
        }
    }
}
