import java.util.List;

public class Lesson081 {
    enum Status {
        PLACED, PAID, SHIPPED, CANCELLED;

        boolean countsAsRevenue() {
            return this == PAID || this == SHIPPED;
        }
    }

    record Order(Status status, long amount) {}

    static long recognizedRevenue(List<Order> orders) {
        return orders.stream().filter(order -> order.status().countsAsRevenue())
                .mapToLong(Order::amount).reduce(0, Math::addExact);
    }

    public static void main(String[] args) {
        var orders = List.of(new Order(Status.PLACED, 400), new Order(Status.PAID, 120),
                new Order(Status.SHIPPED, 80), new Order(Status.CANCELLED, 300));
        check(recognizedRevenue(orders) == 200);
        check(recognizedRevenue(List.of(new Order(Status.CANCELLED, 100))) == 0);
        System.out.println("Lesson 081: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 081 check failed");
        }
    }
}
