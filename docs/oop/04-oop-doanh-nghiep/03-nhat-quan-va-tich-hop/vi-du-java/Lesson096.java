import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lesson096 {
    record Event(String id, int sequence, int delta) {}

    record Snapshot(int version, int quantity) {}

    static Snapshot replay(List<Event> history) {
        var snapshot = new Snapshot(0, 0);
        for (Event event : history) {
            if (event.sequence() != snapshot.version() + 1) {
                throw new IllegalArgumentException("Out-of-order event");
            }
            snapshot = new Snapshot(event.sequence(), Math.addExact(snapshot.quantity(), event.delta()));
        }
        return snapshot;
    }

    static final class Projection {
        private final Set<String> seen = new HashSet<>();
        private int quantity;

        void accept(Event event) {
            if (!seen.contains(event.id())) {
                int next = Math.addExact(quantity, event.delta());
                seen.add(event.id());
                quantity = next;
            }
        }
    }

    public static void main(String[] args) {
        var created = new Event("A", 1, 2);
        var amended = new Event("B", 2, 3);
        var history = List.of(created, amended);
        check(replay(history).equals(new Snapshot(2, 5)));
        rejects(IllegalArgumentException.class, () -> replay(List.of(amended)));
        var projection = new Projection();
        history.forEach(projection::accept);
        history.forEach(projection::accept);
        check(projection.quantity == 5);
        System.out.println("Lesson 096: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 096 check failed");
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
