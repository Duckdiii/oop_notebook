import java.math.BigInteger;

public class Lesson016 {
    record Fraction(BigInteger numerator, BigInteger denominator) {
        Fraction {
            if (denominator.signum() == 0) {
                throw new IllegalArgumentException("Denominator is zero");
            }
            BigInteger divisor = numerator.gcd(denominator);
            if (denominator.signum() < 0) {
                divisor = divisor.negate();
            }
            numerator = numerator.divide(divisor);
            denominator = denominator.divide(divisor);
        }

        static Fraction of(long numerator, long denominator) {
            return new Fraction(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator));
        }
    }

    public static void main(String[] args) {
        check(Fraction.of(2, 4).equals(Fraction.of(1, 2)));
        check(Fraction.of(-2, -4).equals(Fraction.of(1, 2)));
        check(Fraction.of(2, -4).equals(Fraction.of(-1, 2)));
        rejects(IllegalArgumentException.class, () -> Fraction.of(1, 0));
        System.out.println("Lesson 016: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 016 check failed");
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
