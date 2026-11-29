public class Lesson030 {
    record CredentialSummary(String id) {}

    static final class Credential {
        private final String id;
        private final String secret;

        Credential(String id, String secret) {
            this.id = id;
            this.secret = secret;
        }

        CredentialSummary summary() {
            return new CredentialSummary(id);
        }

        @Override
        public String toString() {
            return "Credential[id=" + id + "]";
        }
    }

    public static void main(String[] args) {
        var credential = new Credential("demo", "fake-sensitive-value");
        check(credential.toString().equals("Credential[id=demo]"));
        check(credential.summary().equals(new CredentialSummary("demo")));
        check(!credential.summary().toString().contains("fake-sensitive-value"));
        System.out.println("Lesson 030: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 030 check failed");
        }
    }
}
