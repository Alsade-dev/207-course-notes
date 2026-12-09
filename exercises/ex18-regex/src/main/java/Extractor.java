
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Exercise (Chapter 14: Regular Expressions) — extraction with Pattern and Matcher.
 */
public class Extractor {

  private static final Pattern COURSE_CODE =
          Pattern.compile("[A-Z]{3}(\\d{3})[A-Z]\\d[A-Z]");

  private static final Pattern EMAIL =
          Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

  private static final String MASK = "***";

  /**
   * Finds every course code appearing anywhere in the given text.
   *
   * @param text the text to search
   * @return the course codes found, or an empty list if there are none
   */
  public static List<String> findCourseCodes(String text) {
    List<String> results = new ArrayList<>();

    Matcher matcher = COURSE_CODE.matcher(text);

    while (matcher.find()) {
      results.add(matcher.group());
    }

    return results;
  }

  /**
   * Finds the three-digit number of every course code in the given text.
   *
   * @param text the text to search
   * @return the course numbers found, or an empty list if there are none
   */
  public static List<String> findCourseNumbers(String text) {
    List<String> results = new ArrayList<>();

    Matcher matcher = COURSE_CODE.matcher(text);

    while (matcher.find()) {
      results.add(matcher.group(1));
    }

    return results;
  }

  /**
   * Replaces every email address in the given text with ***.
   *
   * @param text the text to mask
   * @return the text with each email address replaced by ***
   */
  public static String maskEmails(String text) {
    Matcher matcher = EMAIL.matcher(text);

    return matcher.replaceAll(MASK);
  }
}