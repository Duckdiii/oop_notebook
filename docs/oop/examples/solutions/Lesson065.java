public class Lesson065 {
    interface DocumentReader {
        String firstField(String input);
    }

    abstract static class Importer {
        final String importDocument(String input) {
            return createReader().firstField(input).strip();
        }

        abstract DocumentReader createReader();
    }

    static final class CsvImporter extends Importer {
        DocumentReader createReader() {
            // shortcut: fields here contain no quoting, use a CSV parser for general input
            return input -> input.split(",", 2)[0];
        }
    }

    static final class TextImporter extends Importer {
        DocumentReader createReader() {
            return input -> input;
        }
    }

    public static void main(String[] args) {
        Importer csv = new CsvImporter();
        Importer text = new TextImporter();
        check(csv.importDocument(" first , second").equals("first"));
        check(text.importDocument(" first ").equals("first"));
        System.out.println("Lesson 065: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 065 check failed");
        }
    }
}
