import java.util.Map;
import java.util.Objects;

public class Lesson045 {
    static final class ProductKey {
        private final String sku;

        ProductKey(String sku) {
            this.sku = Objects.requireNonNull(sku);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof ProductKey key && sku.equals(key.sku);
        }

        @Override
        public int hashCode() {
            return sku.hashCode();
        }
    }

    public static void main(String[] args) {
        var key = new ProductKey("A");
        var equivalent = new ProductKey("A");
        var stock = Map.of(key, 3);
        check(key.equals(equivalent) && key.hashCode() == equivalent.hashCode());
        check(stock.get(equivalent) == 3);
        check(!stock.containsKey(new ProductKey("B")));
        System.out.println("Lesson 045: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 045 check failed");
        }
    }
}
