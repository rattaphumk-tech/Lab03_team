import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class BuzzRuleTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void shouldReturnBuzzWhenDivisibleByFive() {
        assertEquals("Buzz", fizzBuzz.convert(5));
        assertEquals("Buzz", fizzBuzz.convert(10));
        assertEquals("Buzz", fizzBuzz.convert(20));
    }
}