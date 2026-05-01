package App.service;

public class PasswordRules {
    public static boolean ValidPassword(String password) {
        if (password == null) return false;

        if (password.length() < 8) return false;

        boolean passUpper = password.matches(".*[A-Z].*");
        boolean passDigit = password.matches(".*\\d.*");

        return passUpper && passDigit;
    }
}


