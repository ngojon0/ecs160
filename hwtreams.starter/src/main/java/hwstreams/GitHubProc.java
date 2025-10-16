package hwstreams;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GitHubProc {
  public static Long getWordCount(Stream<GitHubComment> stream, String word) {
    return stream
      .parallel() 
      .mapToLong(comment -> Arrays.stream(Util.getWords(comment.body())) // Corrected
        .filter(w -> w.equals(word))
        .count())
      .sum();
  }

  public static Map<String, Long> getPerProjectCount(Stream<GitHubComment> comments) {
    return comments
      .parallel()
      .collect(Collectors.groupingBy(
        comment -> Util.getProject(comment), 
        Collectors.counting()
      ));
  }

  public static Map<String, Long> getAuthorActivity(Stream<GitHubComment> comments) {
    return comments
      .parallel()
      .collect(Collectors.groupingBy(GitHubComment::author, Collectors.counting()));
  }


  public static Map<String, Long> getCommentUrlAuthorCount(Stream<GitHubComment> comments) {
    return filterCommentsWithUrl(comments)
      .collect(Collectors.groupingBy(GitHubComment::author, Collectors.counting()));
  }


  public static Stream<GitHubComment> filterCommentsWithUrl(Stream<GitHubComment> comments) {
    return comments
      .parallel()
      .filter(comment -> comment.body().contains("http://") || comment.body().contains("https://"));
  }

  public static Map<String, Double> getAuthorAverageVerbosity(Stream<GitHubComment> comments) {
    return comments
      .parallel()
      .collect(Collectors.groupingBy(
      GitHubComment::author,
      Collectors.averagingDouble(comment -> Util.getWords(comment.body()).length))); 
    }

  public static Map<String, Map<String, Long>> getAuthorWordCountPerProject(
  Stream<GitHubComment> comments, String word) {
  return comments
    .parallel() 
    .collect(Collectors.groupingBy(
      comment -> Util.getProject(comment), 
      Collectors.groupingBy(
        GitHubComment::author,
        Collectors.summingLong(comment -> 
            Arrays.stream(Util.getWords(comment.body()))
                .filter(w -> w.equals(word)) 
                .count()  
        )
      )
    ));
  }




  
}
