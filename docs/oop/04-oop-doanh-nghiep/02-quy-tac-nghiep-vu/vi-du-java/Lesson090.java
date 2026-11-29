import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

public class Lesson090 {
    record Money(long minorUnits, Currency currency) {
        Money add(Money other) {
            if (!currency.equals(other.currency)) {
                throw new IllegalArgumentException("Currency mismatch");
            }
            return new Money(Math.addExact(minorUnits, other.minorUnits), currency);
        }

        Money discount(BigDecimal rate) {
            long discount = rate.multiply(BigDecimal.valueOf(minorUnits))
                    .setScale(0, RoundingMode.HALF_UP).longValueExact();
            return new Money(discount, currency);
        }
    }

    public static void main(String[] args) {
        var usd = Currency.getInstance("USD");
        var vnd = Currency.getInstance("VND");
        var amount = new Money(55, usd);
        check(amount.add(new Money(5, usd)).minorUnits() == 60);
        check(amount.discount(new BigDecimal("0.10")).equals(new Money(6, usd)));
        rejects(IllegalArgumentException.class, () -> amount.add(new Money(5, vnd)));
        System.out.println("Lesson 090: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 090 check failed");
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
