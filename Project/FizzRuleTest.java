import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FizzRuleTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void shouldReturnFizzWhenDivisibleByThree() {
        assertEquals("Fizz", fizzBuzz.convert(3));
        assertEquals("Fizz", fizzBuzz.convert(6));
        assertEquals("Fizz", fizzBuzz.convert(9));
    }
}