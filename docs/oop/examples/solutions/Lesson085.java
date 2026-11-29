import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class Lesson085 {
    record State(Map<String, String> orders, List<String> outbox) {}

    static final class Store {
        private State state = new State(Map.of(), List.of());

        void transact(Consumer<UnitOfWork> operation) {
            var pending = new UnitOfWork(state);
            operation.accept(pending);
            state = new State(Map.copyOf(pending.orders), List.copyOf(pending.outbox));
        }
    }

    static final class UnitOfWork {
        private final Map<String, String> orders;
        private final List<String> outbox;

        UnitOfWork(State previous) {
            orders = new HashMap<>(previous.orders());
            outbox = new ArrayList<>(previous.outbox());
        }

        void saveOrder(String id) {
            orders.put(id, "confirmed");
        }

        void addEvent(String event) {
            if (event.isBlank()) {
                throw new IllegalArgumentException("Event is required");
            }
            outbox.add(event);
        }
    }

    public static void main(String[] args) {
        var store = new Store();
        store.transact(work -> {
            work.saveOrder("A");
            work.addEvent("confirmed-A");
        });
        rejects(IllegalArgumentException.class, () -> store.transact(work -> {
            work.saveOrder("B");
            work.addEvent("");
        }));
        check(store.state.orders().equals(Map.of("A", "confirmed")));
        check(store.state.outbox().equals(List.of("confirmed-A")));
        System.out.println("Lesson 085: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 085 check failed");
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
