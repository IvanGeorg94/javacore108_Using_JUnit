import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class PasswordValidatorHamcrestTest {
    private final PasswordValidator validator = new PasswordValidator();

    @Test
    public void testIsValid_validPassword_returnsTrue() {
        String password = "Secure1!";
        boolean result = validator.isValid(password);
        assertThat("Валидный пароль должен быть принят", result, is(true));
    }

    @Test
    public void testIsValid_tooShort_returnsFalse() {
        String password = "Sh0rt!";
        boolean result = validator.isValid(password);
        assertThat("Слишком короткий пароль должен быть отклонен", result, is(false));
    }

    @Test
    public void testIsValid_noUpperCase_returnsFalse() {
        String password = "noupper1!";
        boolean result = validator.isValid(password);
        assertThat("Пароль без заглавной буквы должен быть отклонен", result, is(false));
    }

    @Test
    public void testIsValid_noSpecial_returnsFalse() {
        String password = "NoSpecial1";
        boolean result = validator.isValid(password);
        assertThat("Пароль без спецсимвола должен быть отклонен", result, is(false));
    }

    @Test
    public void testIsValid_nullInput_returnsFalse() {
        String password = null;
        boolean result = validator.isValid(password);
        assertThat("Null должен считаться невалидным", result, is(false));
    }

    @Test
    public void testIsValid_noDigit_returnsFalse() {
        String password = "NoDigit!";
        boolean result = validator.isValid(password);
        assertThat("Пароль без цифры должен быть отклонен", result, is(false));
    }
}
