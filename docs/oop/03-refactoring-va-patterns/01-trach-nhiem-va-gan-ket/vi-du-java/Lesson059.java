public class Lesson059 {
    static final class Sales {
        private long total;
        private int salesCount;

        void recordSale(long amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid sale");
            }
            long nextTotal = Math.addExact(total, amount);
            int nextCount = Math.incrementExact(salesCount);
            total = nextTotal;
            salesCount = nextCount;
        }

        long total() {
            return total;
        }
    }

    public static void main(String[] args) {
        var sales = new Sales();
        check(sales.total() == 0 && sales.total() == 0 && sales.salesCount == 0);
        sales.recordSale(40);
        check(sales.total() == 40 && sales.total() == 40 && sales.salesCount == 1);
        System.out.println("Lesson 059: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 059 check failed");
        }
    }
}
