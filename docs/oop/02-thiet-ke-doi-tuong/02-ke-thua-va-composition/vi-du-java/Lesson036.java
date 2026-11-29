import java.util.ArrayList;
import java.util.List;

public class Lesson036 {
    abstract static class Importer {
        private final List<String> rows = new ArrayList<>();

        final void importRow(String input) {
            String row = read(input);
            if (row.isBlank()) {
                throw new IllegalArgumentException("Blank row");
            }
            rows.add(row);
        }

        abstract String read(String input);

        List<String> rows() {
            return List.copyOf(rows);
        }
    }

    static final class PlainImporter extends Importer {
        String read(String input) {
            return input.strip();
        }
    }

    static final class KeyValueImporter extends Importer {
        String read(String input) {
            int separator = input.indexOf('=');
            return separator < 0 ? "" : input.substring(separator + 1).strip();
        }
    }

    public static void main(String[] args) {
        var plain = new PlainImporter();
        var keyValue = new KeyValueImporter();
        plain.importRow(" Alpha ");
        keyValue.importRow("name=Alpha");
        rejects(IllegalArgumentException.class, () -> keyValue.importRow("bad"));
        check(plain.rows().equals(List.of("Alpha")) && plain.rows().equals(keyValue.rows()));
        System.out.println("Lesson 036: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 036 check failed");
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
