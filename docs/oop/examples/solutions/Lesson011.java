public class Lesson011 {
    interface Engine {
        void start();
    }

    static final class CountingEngine implements Engine {
        private int starts;

        @Override
        public void start() {
            starts++;
        }
    }

    record Car(Engine engine) {
        void start() {
            engine.start();
        }
    }

    public static void main(String[] args) {
        var engine = new CountingEngine();
        new Car(engine).start();
        check(engine.starts == 1);
        System.out.println("Lesson 011: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 011 check failed");
        }
    }
}
