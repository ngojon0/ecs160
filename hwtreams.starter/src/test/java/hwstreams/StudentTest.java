package hwstreams;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    public void shouldHandleEmptyCommentsStream() {
        Stream<GitHubComment> emptyStream = Stream.empty();

        var result = GitHubProc.getWordCount(emptyStream, "hello");

        assertEquals(0, result);
    }
}
