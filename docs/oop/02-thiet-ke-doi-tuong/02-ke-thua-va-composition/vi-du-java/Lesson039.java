import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class Lesson039 {
    static final class Stack<T> {
        private final Deque<T> values = new ArrayDeque<>();

        void push(T value) {
            values.push(value);
        }

        T pop() {
            return values.pop();
        }
    }

    public static void main(String[] args) {
        var stack = new Stack<String>();
        stack.push("first");
        stack.push("second");
        check(stack.pop().equals("second") && stack.pop().equals("first"));
        rejects(NoSuchElementException.class, stack::pop);
        System.out.println("Lesson 039: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 039 check failed");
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
