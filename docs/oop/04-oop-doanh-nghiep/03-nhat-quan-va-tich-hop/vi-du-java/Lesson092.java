public class Lesson092 {
    record Snapshot(int version, long value) {}

    static final class VersionedStore {
        private Snapshot current = new Snapshot(1, 0);

        synchronized Snapshot read() {
            return current;
        }

        synchronized boolean save(int expectedVersion, long value) {
            if (current.version() != expectedVersion) {
                return false;
            }
            current = new Snapshot(Math.incrementExact(expectedVersion), value);
            return true;
        }
    }

    public static void main(String[] args) {
        var store = new VersionedStore();
        var first = store.read();
        var second = store.read();
        check(first.version() == 1 && second.version() == 1);
        check(store.save(first.version(), 100));
        check(!store.save(second.version(), 200));
        check(store.read().equals(new Snapshot(2, 100)));
        System.out.println("Lesson 092: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 092 check failed");
        }
    }
}
