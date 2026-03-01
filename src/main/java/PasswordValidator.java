public class PasswordValidator {

    public boolean isValid(String password) {
        if (password == null) return false;

        boolean hasLenght = password.length() >= 8;
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasUpperCase = password.matches(".*[A-Z].*");
        boolean hasSpecial = password.matches(".*[!@#$%].*");

        return hasLenght && hasDigit && hasUpperCase && hasSpecial;
    }
}
