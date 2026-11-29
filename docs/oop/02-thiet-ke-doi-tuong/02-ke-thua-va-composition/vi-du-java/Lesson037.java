import java.util.function.LongUnaryOperator;

public class Lesson037 {
    static final class Account {
        private long balance;
        private final LongUnaryOperator fee;

        Account(long balance, LongUnaryOperator fee) {
            this.balance = balance;
            this.fee = fee;
        }

        boolean withdraw(long amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid withdrawal");
            }
            long charge = fee.applyAsLong(amount);
            if (charge < 0) {
                throw new IllegalArgumentException("Invalid fee");
            }
            long total = Math.addExact(amount, charge);
            if (total > balance) {
                return false;
            }
            balance -= total;
            return true;
        }
    }

    public static void main(String[] args) {
        var paid = new Account(100, amount -> 5);
        check(!paid.withdraw(98) && paid.balance == 100);
        check(paid.withdraw(95) && paid.balance == 0);
        check(new Account(100, amount -> 0).withdraw(100));
        System.out.println("Lesson 037: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 037 check failed");
        }
    }
}
