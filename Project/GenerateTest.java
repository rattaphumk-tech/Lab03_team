import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class GenerateTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void shouldGenerateOneHundredItems() {
        assertEquals(100, fizzBuzz.generate(1, 100).size());
    }

    @Test
    void shouldGenerateCorrectSequenceFromOneToHundred() {
        List<String> result = fizzBuzz.generate(1, 100);

        assertEquals(Arrays.asList("1", "2", "Fizz", "4", "Buzz",
                             "Fizz", "7", "8", "Fizz", "Buzz",
                             "11", "Fizz", "13", "14", "FizzBuzz"),
                     result.subList(0, 15));
        assertEquals("Buzz", result.get(99));
    }
}
