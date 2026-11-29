import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

public class Lesson068 {
    interface Store {
        boolean create(String id, String value);

        boolean update(String id, String value);

        Optional<String> find(String id);
    }

    static final class Fake implements Store {
        private final Map<String, String> rows = new HashMap<>();

        public boolean create(String id, String value) {
            return rows.putIfAbsent(id, value) == null;
        }

        public boolean update(String id, String value) {
            return rows.replace(id, value) != null;
        }

        public Optional<String> find(String id) {
            return Optional.ofNullable(rows.get(id));
        }
    }

    // shortcut: one writer and simple test data, use a transactional store for concurrent writes
    record FileStore(Path path) implements Store {
        public boolean create(String id, String value) {
            return write(id, value, false);
        }

        public boolean update(String id, String value) {
            return write(id, value, true);
        }

        public Optional<String> find(String id) {
            return Optional.ofNullable(load().getProperty(id));
        }

        private boolean write(String id, String value, boolean mustExist) {
            var rows = load();
            if (rows.containsKey(id) != mustExist) {
                return false;
            }
            rows.setProperty(id, value);
            try (var output = Files.newOutputStream(path)) {
                rows.store(output, null);
                return true;
            } catch (IOException error) {
                throw new UncheckedIOException(error);
            }
        }

        private Properties load() {
            var rows = new Properties();
            try (var input = Files.newInputStream(path)) {
                rows.load(input);
                return rows;
            } catch (IOException error) {
                throw new UncheckedIOException(error);
            }
        }
    }

    static void verifyContract(Store store) {
        check(store.find("A").isEmpty() && !store.update("A", "old"));
        check(store.create("A", "first") && !store.create("A", "duplicate"));
        check(store.find("A").orElseThrow().equals("first"));
        check(store.update("A", "second") && store.find("A").orElseThrow().equals("second"));
    }

    public static void main(String[] args) {
        verifyContract(new Fake());
        try {
            Path file = Files.createTempFile("oop-lesson-068", ".properties");
            try {
                verifyContract(new FileStore(file));
                check(new FileStore(file).find("A").orElseThrow().equals("second"));
            } finally {
                Files.deleteIfExists(file);
            }
        } catch (IOException error) {
            throw new UncheckedIOException(error);
        }
        System.out.println("Lesson 068: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 068 check failed");
        }
    }
}
