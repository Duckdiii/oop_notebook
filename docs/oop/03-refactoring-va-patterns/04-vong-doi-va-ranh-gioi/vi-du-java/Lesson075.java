import java.util.HashMap;

public class Lesson075 {
    static final class MutableKey {
        int id;

        MutableKey(int id) {
            this.id = id;
        }

        @Override
        public int hashCode() {
            return id;
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof MutableKey key && id == key.id;
        }
    }

    record StableKey(int id) {}

    public static void main(String[] args) {
        var key = new MutableKey(1);
        var broken = new HashMap<MutableKey, String>();
        broken.put(key, "value");
        key.id = 2;
        check(broken.get(key) == null && broken.size() == 1);
        var stable = new HashMap<StableKey, String>();
        stable.put(new StableKey(1), "value");
        check(stable.get(new StableKey(1)).equals("value"));
        check(stable.remove(new StableKey(1)).equals("value") && stable.isEmpty());
        System.out.println("Lesson 075: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 075 check failed");
        }
    }
}
