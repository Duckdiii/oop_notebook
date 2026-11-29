public class Lesson038 {
    static class Account {
        private long balance = 100;

        protected final boolean canCover(long amount) {
            return amount >= 0 && amount <= balance;
        }

        public final void withdraw(long amount) {
            if (amount == 0 || !canCover(amount)) {
                throw new IllegalArgumentException("Invalid amount");
            }
            balance -= amount;
        }
    }

    static final class RewardsAccount extends Account {
        boolean qualifies() {
            return canCover(80);
        }
    }

    public static void main(String[] args) {
        var account = new RewardsAccount();
        check(account.qualifies());
        account.withdraw(30);
        check(!account.qualifies());
        rejects(IllegalArgumentException.class, () -> account.withdraw(71));
        System.out.println("Lesson 038: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 038 check failed");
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
