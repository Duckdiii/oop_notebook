import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Lesson063 {
    interface Lookup {
        String get(String key);
    }

    static Lookup cached(Lookup next) {
        var data = new HashMap<String, String>();
        return key -> data.computeIfAbsent(key, next::get);
    }

    static Lookup measured(Lookup next, AtomicInteger calls) {
        return key -> {
            calls.incrementAndGet();
            return next.get(key);
        };
    }

    public static void main(String[] args) {
        var outside = new AtomicInteger();
        var inside = new AtomicInteger();
        Lookup source = key -> "value-" + key;
        var measureCache = measured(cached(source), outside);
        var cacheMeasurement = cached(measured(source, inside));
        check(measureCache.get("A").equals(measureCache.get("A")));
        check(cacheMeasurement.get("A").equals(cacheMeasurement.get("A")));
        check(outside.get() == 2 && inside.get() == 1);
        System.out.println("Lesson 063: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 063 check failed");
        }
    }
}
