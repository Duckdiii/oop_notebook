public class Lesson024 {
    record Computer(String cpu, int ramGb, int diskGb) {
        Computer {
            if (cpu == null || cpu.isBlank() || ramGb <= 0 || diskGb < 0) {
                throw new IllegalArgumentException("Invalid configuration");
            }
        }
    }

    static final class Builder {
        private String cpu;
        private int ramGb;
        private int diskGb;

        Builder cpu(String value) {
            cpu = value;
            return this;
        }

        Builder ram(int value) {
            ramGb = value;
            return this;
        }

        Builder disk(int value) {
            diskGb = value;
            return this;
        }

        Computer build() {
            return new Computer(cpu, ramGb, diskGb);
        }
    }

    public static void main(String[] args) {
        var builder = new Builder().ram(16);
        rejects(IllegalArgumentException.class, builder::build);
        var first = builder.cpu("CPU-A").build();
        var second = builder.disk(512).build();
        check(first.diskGb() == 0 && second.diskGb() == 512);
        System.out.println("Lesson 024: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 024 check failed");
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
