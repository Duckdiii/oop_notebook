import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lesson084 {
    record OrderConfirmed(String eventId, String orderId) {}

    record Snapshot(Set<String> confirmedOrders, List<OrderConfirmed> outbox) {}

    static final class Store {
        private Snapshot state = new Snapshot(Set.of(), List.of());

        void confirm(String id, boolean failBeforeCommit) {
            var orders = new HashSet<>(state.confirmedOrders());
            if (!orders.add(id)) {
                throw new IllegalStateException("Already confirmed");
            }
            var events = new ArrayList<>(state.outbox());
            events.add(new OrderConfirmed("confirmed-" + id, id));
            if (failBeforeCommit) {
                throw new IllegalStateException("Simulated rollback");
            }
            state = new Snapshot(Set.copyOf(orders), List.copyOf(events));
        }
    }

    static final class Consumer {
        private final Set<String> handled = new HashSet<>();
        private final List<String> notifications = new ArrayList<>();

        void receive(OrderConfirmed event) {
            if (handled.add(event.eventId())) {
                notifications.add(event.orderId());
            }
        }
    }

    public static void main(String[] args) {
        var store = new Store();
        rejects(IllegalStateException.class, () -> store.confirm("A", true));
        check(store.state.confirmedOrders().isEmpty() && store.state.outbox().isEmpty());
        store.confirm("A", false);
        var event = store.state.outbox().get(0);
        var consumer = new Consumer();
        consumer.receive(event);
        consumer.receive(event);
        check(store.state.confirmedOrders().equals(Set.of("A")));
        check(consumer.notifications.equals(List.of("A")));
        System.out.println("Lesson 084: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 084 check failed");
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
