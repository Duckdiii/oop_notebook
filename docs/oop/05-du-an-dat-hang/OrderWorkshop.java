import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderWorkshop {
    enum Status {
        DRAFT, CONFIRMED, SHIPPED
    }

    record Line(String sku, int quantity, long unitPriceVnd) {
        Line {
            if (sku == null || sku.isBlank() || quantity <= 0 || unitPriceVnd < 0) {
                throw new IllegalArgumentException("Invalid order line");
            }
            Math.multiplyExact(quantity, unitPriceVnd);
        }

        long total() {
            return Math.multiplyExact(quantity, unitPriceVnd);
        }
    }

    interface DiscountPolicy {
        long discountOn(long subtotalVnd);
    }

    private record Order(String id, List<Line> lines, Status status, int version,
                         long payableVnd, Instant createdAt) {
        Order {
            lines = List.copyOf(lines);
        }

        static Order draft(String id, List<Line> lines, Instant createdAt) {
            if (lines.isEmpty()) {
                throw new IllegalArgumentException("An order needs at least one line");
            }
            return new Order(id, lines, Status.DRAFT, 0, subtotal(lines), createdAt);
        }

        static long subtotal(List<Line> lines) {
            return lines.stream().mapToLong(Line::total).reduce(0L, Math::addExact);
        }

        Order confirm(DiscountPolicy policy) {
            require(Status.DRAFT);
            long subtotal = subtotal(lines);
            long discount = policy.discountOn(subtotal);
            if (discount < 0 || discount > subtotal) {
                throw new IllegalArgumentException("Discount is outside the order subtotal");
            }
            return new Order(id, lines, Status.CONFIRMED, version + 1,
                    subtotal - discount, createdAt);
        }

        Order ship() {
            require(Status.CONFIRMED);
            return new Order(id, lines, Status.SHIPPED, version + 1, payableVnd, createdAt);
        }

        private void require(Status expected) {
            if (status != expected) {
                throw new IllegalStateException("Expected " + expected + ", got " + status);
            }
        }
    }

    record OrderConfirmed(String orderId, int orderVersion, Instant occurredAt) {}

    record Placement(List<Line> request, Order original, Order current,
                     List<OrderConfirmed> outbox) {
        Placement {
            request = List.copyOf(request);
            outbox = List.copyOf(outbox);
        }
    }

    static final class VersionConflict extends RuntimeException {
        VersionConflict(int expected, int actual) {
            super("Expected version " + expected + ", actual " + actual);
        }
    }

    interface OrderStore {
        Order placeOnce(String key, List<Line> lines, Instant createdAt);

        Order get(String id);

        void save(Order next, int expectedVersion, OrderConfirmed event);
    }

    static final class InMemoryOrderStore implements OrderStore {
        // shortcut: keys are global in this single-process lab, scope and persist them in a real adapter
        private final Map<String, Placement> orders = new HashMap<>();

        @Override
        public synchronized Order placeOnce(String key, List<Line> lines, Instant createdAt) {
            List<Line> request = List.copyOf(lines);
            if (key == null || key.isBlank()) {
                throw new IllegalArgumentException("Idempotency key is required");
            }
            Placement existing = orders.get(key);
            if (existing != null) {
                if (!existing.request().equals(request)) {
                    throw new IllegalArgumentException("Key already used with a different request");
                }
                return existing.original();
            }
            Order draft = Order.draft(key, request, createdAt);
            orders.put(key, new Placement(request, draft, draft, List.of()));
            return draft;
        }

        @Override
        public synchronized Order get(String id) {
            return placement(id).current();
        }

        @Override
        public synchronized void save(Order next, int expectedVersion, OrderConfirmed event) {
            Placement current = placement(next.id());
            if (current.current().version() != expectedVersion) {
                throw new VersionConflict(expectedVersion, current.current().version());
            }
            var outbox = new ArrayList<>(current.outbox());
            if (event != null) {
                outbox.add(event);
            }
            orders.put(next.id(), new Placement(current.request(), current.original(), next, outbox));
        }

        synchronized List<OrderConfirmed> pendingEvents(String orderId) {
            return placement(orderId).outbox();
        }

        private Placement placement(String id) {
            Placement result = orders.get(id);
            if (result == null) {
                throw new IllegalArgumentException("Unknown order");
            }
            return result;
        }
    }

    record OrderService(OrderStore store, DiscountPolicy discountPolicy, Clock clock) {
        Order place(String key, List<Line> lines) {
            return store.placeOnce(key, lines, clock.instant());
        }

        Order confirm(String id, int expectedVersion) {
            Order current = orderAtVersion(id, expectedVersion);
            Order next = current.confirm(discountPolicy);
            store.save(next, expectedVersion, new OrderConfirmed(id, next.version(), clock.instant()));
            return next;
        }

        Order ship(String id, int expectedVersion) {
            Order next = orderAtVersion(id, expectedVersion).ship();
            store.save(next, expectedVersion, null);
            return next;
        }

        private Order orderAtVersion(String id, int expectedVersion) {
            Order current = store.get(id);
            if (current.version() != expectedVersion) {
                throw new VersionConflict(expectedVersion, current.version());
            }
            return current;
        }
    }

    public static void main(String[] args) {
        Instant now = Instant.parse("2026-01-01T00:00:00Z");
        Clock clock = Clock.fixed(now, ZoneOffset.UTC);
        InMemoryOrderStore store = new InMemoryOrderStore();
        OrderService service = new OrderService(store, subtotal -> subtotal / 10, clock);
        Line keyboard = new Line("KEYBOARD", 2, 150_000);
        var input = new ArrayList<>(List.of(keyboard));

        expectFailure(IllegalArgumentException.class, () -> new Line("KEYBOARD", 0, 150_000));
        expectFailure(ArithmeticException.class, () -> new Line("BIG", 2, Long.MAX_VALUE));
        expectFailure(IllegalArgumentException.class, () -> service.place("empty", List.of()));
        Order draft = service.place("order-1", input);
        input.clear();
        check(draft.lines().equals(List.of(keyboard)), "Keep an immutable snapshot");
        check(draft.createdAt().equals(now), "Use the injected clock");
        check(service.place("order-1", List.of(keyboard)).equals(draft), "Replay original response");
        expectFailure(IllegalArgumentException.class,
                () -> service.place("order-1", List.of(new Line("KEYBOARD", 1, 150_000))));
        expectFailure(IllegalStateException.class, () -> service.ship("order-1", 0));
        OrderService badService = new OrderService(store, subtotal -> subtotal + 1, clock);
        expectFailure(IllegalArgumentException.class, () -> badService.confirm("order-1", 0));
        check(store.get("order-1").equals(draft) && store.pendingEvents("order-1").isEmpty(),
                "Rejected operations leave state and events untouched");
        Order confirmed = service.confirm("order-1", 0);
        check(confirmed.status() == Status.CONFIRMED && confirmed.payableVnd() == 270_000,
                "Apply pricing policy");
        check(store.pendingEvents("order-1").equals(List.of(new OrderConfirmed("order-1", 1, now))),
                "Persist the confirmed event with the state");
        expectFailure(VersionConflict.class, () -> store.save(draft.confirm(s -> 0), 0,
                new OrderConfirmed("order-1", 1, now)));
        check(store.get("order-1").equals(confirmed) && store.pendingEvents("order-1").size() == 1,
                "A stale write changes neither order nor event list");
        check(service.ship("order-1", 1).status() == Status.SHIPPED, "Ship a confirmed order");
        check(service.place("order-1", List.of(keyboard)).equals(draft),
                "Replay the initial response after later changes");
        System.out.println("OrderWorkshop: 16 checks passed");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectFailure(Class<? extends RuntimeException> type, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException error) {
            if (type.isInstance(error)) {
                return;
            }
            throw error;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
