package Project;

public class FizzBuzz {

    private static final int FIZZ_DIVISOR = 3;
    private static final int BUZZ_DIVISOR = 5;
    private static final int START_NUMBER = 1;
    private static final int END_NUMBER = 100;

    private static final String FIZZ = "Fizz";
    private static final String BUZZ = "Buzz";

    public String convert(int number) {
        StringBuilder result = new StringBuilder();

        if (isDivisibleBy(number, FIZZ_DIVISOR)) {
            result.append(FIZZ);
        }
        if (isDivisibleBy(number, BUZZ_DIVISOR)) {
            result.append(BUZZ);
        }

        return result.length() > 0 ? result.toString() : String.valueOf(number);
    }

    private boolean isDivisibleBy(int number, int divisor) {
        return number % divisor == 0;
    }

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz();
        for (int i = START_NUMBER; i <= END_NUMBER; i++) {
            System.out.println(fizzBuzz.convert(i));
        }
    }
}