public class Lesson006 {
    static final class Account {
        private long balance;

        void deposit(long amount) {
            requirePositive(amount);
            balance = Math.addExact(balance, amount);
        }

        void withdraw(long amount) {
            requirePositive(amount);
            if (amount > balance) {
                throw new IllegalStateException("Insufficient funds");
            }
            balance -= amount;
        }

        private static void requirePositive(long amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
        }
    }

    public static void main(String[] args) {
        var account = new Account();
        account.deposit(100);
        account.withdraw(40);
        rejects(IllegalStateException.class, () -> account.withdraw(70));
        rejects(IllegalArgumentException.class, () -> account.deposit(0));
        check(account.balance == 60);
        System.out.println("Lesson 006: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 006 check failed");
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
