package App.service;

public class BlankInputValidator {
    public static boolean blankInput(String input) {
        return input == null || input.isBlank();
    }
    public static boolean numericInput(String input) {
        return input != null && input.matches("\\d+");
    }

    public static Integer IntOrNull(String input) {
        if (blankInput(input)) return null;
        if (!numericInput(input)) return null;

        return Integer.parseInt(input);
    }
}


