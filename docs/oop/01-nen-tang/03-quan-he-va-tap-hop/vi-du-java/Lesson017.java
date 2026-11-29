import java.util.ArrayList;
import java.util.List;

public class Lesson017 {
    record Playlist(List<String> tracks) {
        Playlist {
            tracks = List.copyOf(tracks);
        }
    }

    public static void main(String[] args) {
        var tracks = new ArrayList<>(List.of("Intro"));
        var playlist = new Playlist(tracks);
        tracks.add("Finale");
        rejects(UnsupportedOperationException.class, () -> playlist.tracks().add("Other"));
        check(playlist.tracks().equals(List.of("Intro")));
        System.out.println("Lesson 017: OK");
    }

    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Lesson 017 check failed");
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
