public class Lesson049 {
    interface Exportable {
        String html();
    }

    abstract static class HtmlAsset implements Exportable {
        abstract String kind();

        public final String html() {
            return "<article>" + kind() + "</article>";
        }
    }

    static final class Document extends HtmlAsset {
        String kind() {
            return "document";
        }
    }

    static final class Image extends HtmlAsset {
        String kind() {
            return "image";
        }
    }

    public static void main(String[] args) {
        Exportable document = new Document();
        Exportable image = new Image();
        check(document.html().equals("<article>document</article>"));
        check(image.html().equals("<article>image</article>"));
        System.out.println("Lesson 049: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 049 check failed");
        }
    }
}
