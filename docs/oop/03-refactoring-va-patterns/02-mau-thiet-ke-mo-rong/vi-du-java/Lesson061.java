public class Lesson061 {
    interface FeePolicy {
        int fee(int weight);
    }

    static int quote(int weight, FeePolicy policy) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Invalid weight");
        }
        return policy.fee(weight);
    }

    public static void main(String[] args) {
        FeePolicy standard = weight -> 10 + weight;
        FeePolicy express = weight -> 20 + 2 * weight;
        check(quote(3, standard) == 13 && quote(3, express) == 26);
        FeePolicy pickup = weight -> 0;
        check(quote(3, pickup) == 0);
        check(quote(3, standard) == 13 && quote(3, express) == 26);
        System.out.println("Lesson 061: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 061 check failed");
        }
    }
}
