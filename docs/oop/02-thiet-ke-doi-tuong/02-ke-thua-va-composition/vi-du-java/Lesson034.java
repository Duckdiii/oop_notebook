public class Lesson034 {
    abstract static class Employee {
        final String id;

        Employee(String id) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Missing employee ID");
            }
            this.id = id;
        }
    }

    static final class Staff extends Employee {
        Staff(String id) {
            super(id);
        }
    }

    static final class Contractor extends Employee {
        Contractor(String id) {
            super(id);
        }
    }

    public static void main(String[] args) {
        check(new Staff("S1").id.equals("S1"));
        check(new Contractor("C1").id.equals("C1"));
        rejects(IllegalArgumentException.class, () -> new Staff(""));
        rejects(IllegalArgumentException.class, () -> new Contractor(" "));
        System.out.println("Lesson 034: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 034 check failed");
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
