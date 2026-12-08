/**
 * Validates strings using regular expressions.
 */
public class Validators {

    /**
     * Checks whether the input matches the email pattern.
     *
     * @param input the string to test
     * @return true if the email pattern matches
     */
    public static boolean isEmail(String input) {
        return input.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    }

    /**
     * Checks whether the input matches NNN-NNN-NNNN.
     *
     * @param input the string to test
     * @return true if the phone-number pattern matches
     */
    public static boolean isPhoneNumber(String input) {
        return input.matches("\\d{3}-\\d{3}-\\d{4}");
    }

    /**
     * Checks whether the input matches the variable-name pattern.
     *
     * @param input the string to test
     * @return true if the identifier pattern matches
     */
    public static boolean isJavaVariableName(String input) {
        return input.matches("[A-Za-z_$][A-Za-z0-9_$]*");
    }
}
