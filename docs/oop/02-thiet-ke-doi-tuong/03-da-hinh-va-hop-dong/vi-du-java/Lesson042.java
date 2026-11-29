import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Lesson042 {
    interface Exporter {
        String export(String value);
    }

    static final class CsvExporter implements Exporter {
        public String export(String value) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
    }

    static final class Base64Exporter implements Exporter {
        public String export(String value) {
            return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
        }
    }

    public static void main(String[] args) {
        String value = "a,\"b\"\nc";
        Exporter csv = new CsvExporter();
        Exporter base64 = new Base64Exporter();
        check(csv.export(value).equals("\"a,\"\"b\"\"\nc\""));
        check(new String(Base64.getDecoder().decode(base64.export(value)), StandardCharsets.UTF_8)
                .equals(value));
        System.out.println("Lesson 042: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 042 check failed");
        }
    }
}
