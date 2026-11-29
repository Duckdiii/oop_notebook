public class Lesson054 {
    static final class OrderError extends RuntimeException {
        final String code;
        final String orderId;

        OrderError(String code, String orderId) {
            super(code);
            this.code = code;
            this.orderId = orderId;
        }
    }

    static final class Order {
        private final String id;
        private int lines;
        private boolean confirmed;

        Order(String id) {
            this.id = id;
        }

        void addLine() {
            if (confirmed) {
                throw new OrderError("ORDER_NOT_EDITABLE", id);
            }
            lines++;
        }

        void confirm() {
            confirmed = true;
        }
    }

    public static void main(String[] args) {
        var order = new Order("A");
        order.addLine();
        order.confirm();
        try {
            order.addLine();
            throw new AssertionError("Expected OrderError");
        } catch (OrderError error) {
            check(error.code.equals("ORDER_NOT_EDITABLE") && error.orderId.equals("A"));
        }
        check(order.lines == 1 && order.confirmed);
        System.out.println("Lesson 054: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 054 check failed");
        }
    }
}
