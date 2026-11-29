import java.util.ArrayList;
import java.util.function.LongConsumer;

public class Lesson080 {
    record Outputs(LongConsumer save, LongConsumer notifyCustomer) {}

    static long oldCheckout(long subtotal, Outputs outputs) {
        long result = subtotal - subtotal / 10;
        outputs.save().accept(result);
        outputs.notifyCustomer().accept(result);
        return result;
    }

    static long price(long subtotal) {
        return subtotal - subtotal / 10;
    }

    static long checkout(long subtotal, Outputs outputs) {
        long result = price(subtotal);
        outputs.save().accept(result);
        outputs.notifyCustomer().accept(result);
        return result;
    }

    public static void main(String[] args) {
        var oldCalls = new ArrayList<Long>();
        var newCalls = new ArrayList<Long>();
        long expected = oldCheckout(100, new Outputs(oldCalls::add, amount -> oldCalls.add(-amount)));
        check(price(100) == expected && newCalls.isEmpty() && oldCalls.size() == 2);
        check(checkout(100, new Outputs(newCalls::add, amount -> newCalls.add(-amount))) == expected);
        check(newCalls.equals(oldCalls));
        System.out.println("Lesson 080: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 080 check failed");
        }
    }
}
