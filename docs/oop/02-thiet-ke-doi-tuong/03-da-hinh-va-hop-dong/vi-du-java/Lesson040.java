public class Lesson040 {
    enum Payment { ACCEPTED, DECLINED }

    interface PaymentGateway {
        Payment pay(long amount);
    }

    record Checkout(PaymentGateway gateway) {
        Payment pay(long amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid amount");
            }
            return gateway.pay(amount);
        }
    }

    public static void main(String[] args) {
        var approved = new Checkout(amount -> amount == 100 ? Payment.ACCEPTED : Payment.DECLINED);
        var declined = new Checkout(amount -> Payment.DECLINED);
        check(approved.pay(100) == Payment.ACCEPTED);
        check(approved.pay(200) == Payment.DECLINED);
        check(declined.pay(100) == Payment.DECLINED);
        System.out.println("Lesson 040: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 040 check failed");
        }
    }
}
