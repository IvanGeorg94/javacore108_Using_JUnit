import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PasswordValidatorTest {

    private final PasswordValidator validator = new PasswordValidator();

    @Test
    public void testIsValid_validPassword_returnsTrue() {
        String password = "Secure1!";
        boolean result = validator.isValid(password);
        Assertions.assertTrue(result);
    }

    @Test
    public void testIsValid_tooShort_returnsFalse() {
        String password = "Sh0rt!";
        boolean result = validator.isValid(password);
        Assertions.assertFalse(result);
    }

    @Test
    public void testIsValid_noUpperCase_returnsFalse() {
        String password = "noupper1!";
        boolean result = validator.isValid(password);
        Assertions.assertFalse(result);
    }

    @Test
    public void testIsValid_noSpecial_returnsFalse() {
        String password = "NoSpecial1";
        boolean result = validator.isValid(password);
        Assertions.assertFalse(result);
    }

    @Test
    public void testIsValid_nullInput_returnsFalse() {
        String password = null;
        boolean result = validator.isValid(password);
        Assertions.assertFalse(result);
    }

    @Test
    public void testIsValid_noDigit_returnsFalse() {
        String password = "NoDigit!";
        boolean result = validator.isValid(password);
        Assertions.assertFalse(result);
    }
}
