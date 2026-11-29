import java.util.List;
import java.util.Set;

public class Lesson018 {
    enum Size {
        MEDIUM(100);

        final int price;

        Size(int price) {
            this.price = price;
        }
    }

    enum Topping {
        CORN(20), CHEESE(30);

        final int price;

        Topping(int price) {
            this.price = price;
        }
    }

    record Pizza(Size size, List<Topping> toppings) {
        Pizza {
            toppings = List.copyOf(toppings);
            if (Set.copyOf(toppings).size() != toppings.size()) {
                throw new IllegalArgumentException("Duplicate topping");
            }
        }

        int price() {
            return size.price + toppings.stream().mapToInt(topping -> topping.price).sum();
        }
    }

    public static void main(String[] args) {
        check(new Pizza(Size.MEDIUM, List.of(Topping.CORN, Topping.CHEESE)).price() == 150);
        rejects(IllegalArgumentException.class,
                () -> new Pizza(Size.MEDIUM, List.of(Topping.CORN, Topping.CORN)));
        System.out.println("Lesson 018: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 018 check failed");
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
