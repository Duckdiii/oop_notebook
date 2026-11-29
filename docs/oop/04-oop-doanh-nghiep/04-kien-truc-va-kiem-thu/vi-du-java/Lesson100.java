import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lesson100 {
    enum Status { DRAFT, CONFIRMED }

    record Order(int quantity, int version, Status status) {}

    record OrderConfirmed(String id, int version) {}

    record Entry(Order original, Order current, List<OrderConfirmed> outbox) {}

    // shortcut: the store is single-process memory, use transactional persistence before deploying
    static final class Orders {
        private final Map<String, Entry> rows = new HashMap<>();

        synchronized Order place(String key, int quantity) {
            if (key.isBlank() || quantity <= 0) {
                throw new IllegalArgumentException("Invalid request");
            }
            Entry existing = rows.get(key);
            if (existing != null) {
                if (existing.original().quantity() != quantity) {
                    throw new IllegalStateException("Key conflicts with an existing order");
                }
                return existing.original();
            }
            var draft = new Order(quantity, 0, Status.DRAFT);
            rows.put(key, new Entry(draft, draft, List.of()));
            return draft;
        }

        synchronized boolean confirm(String key, int expectedVersion, boolean simulateOutboxFailure) {
            Entry entry = rows.get(key);
            if (entry == null || entry.current().version() != expectedVersion
                    || entry.current().status() != Status.DRAFT) {
                return false;
            }
            var next = new Order(entry.current().quantity(), expectedVersion + 1, Status.CONFIRMED);
            var event = new OrderConfirmed(key, next.version());
            if (simulateOutboxFailure) {
                throw new IllegalStateException("Outbox write failed");
            }
            rows.put(key, new Entry(entry.original(), next, List.of(event)));
            return true;
        }

        synchronized Entry get(String key) {
            return rows.get(key);
        }
    }

    public static void main(String[] args) {
        var store = new Orders();
        var draft = store.place("A", 2);
        check(store.place("A", 2).equals(draft));
        rejects(IllegalStateException.class, () -> store.place("A", 3));
        rejects(IllegalStateException.class, () -> store.confirm("A", 0, true));
        check(store.get("A").current().equals(draft) && store.get("A").outbox().isEmpty());
        check(store.confirm("A", 0, false));
        check(!store.confirm("A", 0, false));
        check(store.get("A").current().equals(new Order(2, 1, Status.CONFIRMED)));
        check(store.get("A").outbox().equals(List.of(new OrderConfirmed("A", 1))));
        check(store.place("A", 2).equals(draft));
        System.out.println("Lesson 100: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 100 check failed");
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
