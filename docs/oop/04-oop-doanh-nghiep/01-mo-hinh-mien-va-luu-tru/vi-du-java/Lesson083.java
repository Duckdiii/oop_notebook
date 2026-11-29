import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Lesson083 {
    static final class Order {
        private long total;
        private final long limit;

        Order(long limit) {
            this.limit = limit;
        }

        synchronized boolean add(long amount) {
            if (amount <= 0 || amount > limit - total) {
                return false;
            }
            total += amount;
            return true;
        }
    }

    public static void main(String[] args) {
        var shared = new Order(100);
        var gate = new CountDownLatch(1);
        var pool = Executors.newFixedThreadPool(2);
        try {
            Callable<Boolean> add = () -> {
                if (!gate.await(5, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("Start timed out");
                }
                return shared.add(60);
            };
            var first = pool.submit(add);
            var second = pool.submit(add);
            gate.countDown();
            boolean firstAccepted = first.get(5, TimeUnit.SECONDS);
            boolean secondAccepted = second.get(5, TimeUnit.SECONDS);
            check(firstAccepted != secondAccepted);
            check(shared.total == 60);
        } catch (Exception error) {
            throw new IllegalStateException(error);
        } finally {
            pool.shutdownNow();
        }
        check(new Order(100).add(60) && new Order(100).add(60));
        System.out.println("Lesson 083: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 083 check failed");
        }
    }
}
