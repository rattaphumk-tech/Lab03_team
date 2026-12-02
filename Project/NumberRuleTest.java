import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NumberRuleTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void shouldReturnNumberAsString() {
        assertEquals("1", fizzBuzz.convert(1));
        assertEquals("2", fizzBuzz.convert(2));
        assertEquals("4", fizzBuzz.convert(4));
    }
}
