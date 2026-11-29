import java.util.ArrayList;
import java.util.List;

public class Lesson066 {
    interface NotificationPort {
        void orderConfirmed(String id);
    }

    record OrderService(NotificationPort notifications) {
        int fee(int amount) {
            return amount / 10;
        }

        void confirm(String id) {
            notifications.orderConfirmed(id);
        }
    }

    record MemoryAdapter(List<String> sent) implements NotificationPort {
        public void orderConfirmed(String id) {
            sent.add(id);
        }
    }

    public static void main(String[] args) {
        var sent = new ArrayList<String>();
        var service = new OrderService(new MemoryAdapter(sent));
        check(service.fee(200) == 20 && sent.isEmpty());
        service.confirm("A");
        check(sent.equals(List.of("A")));
        System.out.println("Lesson 066: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 066 check failed");
        }
    }
}
