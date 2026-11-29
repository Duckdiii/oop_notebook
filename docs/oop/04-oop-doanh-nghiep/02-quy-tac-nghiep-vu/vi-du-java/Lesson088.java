import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public class Lesson088 {
    record RegionalFee(Map<String, BigDecimal> rates) {
        RegionalFee {
            rates = Map.copyOf(rates);
        }

        long quoteVnd(String region, long subtotalVnd) {
            var rate = rates.get(region);
            if (rate == null || subtotalVnd < 0) {
                throw new IllegalArgumentException("Invalid region or amount");
            }
            return rate.multiply(BigDecimal.valueOf(subtotalVnd)).setScale(0, RoundingMode.HALF_UP)
                    .longValueExact();
        }
    }

    public static void main(String[] args) {
        var base = new RegionalFee(Map.of("A", new BigDecimal("0.05"), "B", new BigDecimal("0.10")));
        var extended = new RegionalFee(Map.of("A", new BigDecimal("0.05"),
                "B", new BigDecimal("0.10"), "C", new BigDecimal("0.15")));
        check(base.quoteVnd("A", 30) == 2 && base.quoteVnd("B", 30) == 3);
        check(extended.quoteVnd("A", 30) == 2 && extended.quoteVnd("C", 30) == 5);
        rejects(IllegalArgumentException.class, () -> base.quoteVnd("C", 30));
        System.out.println("Lesson 088: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 088 check failed");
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
