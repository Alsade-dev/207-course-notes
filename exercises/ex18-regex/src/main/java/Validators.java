
/**
 * Exercise (Chapter 14: Regular Expressions) — writing patterns and matching.
 */
public class Validators {

  /**
   * Returns whether the input looks like an email address.
   *
   * @param input the string to test
   * @return true iff input is a valid email address
   */
  public static boolean isEmail(String input) {
    return input.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
  }

  /**
   * Returns whether the input is a phone number in NNN-NNN-NNNN format.
   *
   * @param input the string to test
   * @return true iff input matches the phone-number pattern
   */
  public static boolean isPhoneNumber(String input) {
    return input.matches("\\d{3}-\\d{3}-\\d{4}");
  }

  /**
   * Returns whether the input is a legal Java variable name according to
   * the simplified rules in this exercise.
   *
   * @param input the string to test
   * @return true iff input is a valid Java identifier
   */
  public static boolean isJavaVariableName(String input) {
    return input.matches("[A-Za-z_$][A-Za-z0-9_$]*");
  }
}