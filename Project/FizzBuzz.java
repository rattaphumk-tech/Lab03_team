import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public String convert(int number) {
    if (number % 15 == 0) {
        return "FizzBuzz";
    }
    if (number % 3 == 0) {
        return "Fizz";
    }
    if (number % 5 == 0) {
        return "Buzz";
    }
    return String.valueOf(number);
}

    public String convert(int number) {
        if (number % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(number);
    }

    public List<String> generate(int start, int end) {
        List<String> result = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            result.add(convert(i));
        }
        return result;
    }

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz();
        for (String item : fizzBuzz.generate(1, 100)) {
            System.out.println(item);
        }
    }
}
