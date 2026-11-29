import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongConsumer;
import java.util.function.LongUnaryOperator;

public class Lesson086 {
    record Line(int quantity, long price) {
        long total() {
            return Math.multiplyExact(quantity, price);
        }
    }

    static final class Pricing {
        long quote(List<Line> lines, LongUnaryOperator policy) {
            long subtotal = lines.stream().mapToLong(Line::total).reduce(0, Math::addExact);
            return policy.applyAsLong(subtotal);
        }
    }

    record Checkout(Pricing pricing, LongConsumer save) {
        void place(List<Line> lines, LongUnaryOperator policy) {
            save.accept(pricing.quote(lines, policy));
        }
    }

    public static void main(String[] args) {
        var lines = List.of(new Line(2, 30), new Line(1, 40));
        LongUnaryOperator discount = total -> total - 10;
        var pricing = new Pricing();
        check(pricing.quote(lines, discount) == 90);
        var stored = new AtomicLong(-1);
        new Checkout(pricing, stored::set).place(lines, discount);
        check(stored.get() == 90);
        System.out.println("Lesson 086: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 086 check failed");
        }
    }
}
