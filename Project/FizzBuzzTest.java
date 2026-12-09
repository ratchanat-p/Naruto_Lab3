package Project;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

        // ---------- กรณีทั่วไป: ไม่หาร 3 หรือ 5 ----------
    @ParameterizedTest(name = "{0} -> \"{0}\"")
    @ValueSource(ints = {1, 2, 4, 7, 8, 11, 13, 14, 16, 98})
    @DisplayName("ตัวเลขที่ไม่หาร 3 หรือ 5 ลงตัว ต้องคืนค่าเป็นตัวเลขนั้น")
    void shouldReturnNumberAsString(int number) {
        assertEquals(String.valueOf(number), fizzBuzz.convert(number));
    }
        // ---------- Fizz ----------
    @ParameterizedTest(name = "{0} -> Fizz")
    @ValueSource(ints = {3, 6, 9, 12, 18, 21, 99})
    @DisplayName("ตัวเลขที่หาร 3 ลงตัว (แต่ไม่หาร 5) ต้องคืนค่า Fizz")
    void shouldReturnFizzWhenDivisibleBy3(int number) {
        assertEquals("Fizz", fizzBuzz.convert(number));
    }

        // ---------- Buzz ----------
    @ParameterizedTest(name = "{0} -> Buzz")
    @ValueSource(ints = {5, 10, 20, 25, 35, 40, 50, 55, 65, 70, 80, 85, 95, 100})
    @DisplayName("ตัวเลขที่หาร 5 ลงตัว (แต่ไม่หาร 3) ต้องคืนค่า Buzz")
    void shouldReturnBuzzWhenDivisibleBy5(int number) {
        assertEquals("Buzz", fizzBuzz.convert(number));
    }

        // ---------- FizzBuzz ----------
    @ParameterizedTest(name = "{0} -> FizzBuzz")
    @ValueSource(ints = {15, 30, 45, 60, 75, 90})
    @DisplayName("ตัวเลขที่หารทั้ง 3 และ 5 ลงตัว ต้องคืนค่า FizzBuzz")
    void shouldReturnFizzBuzzWhenDivisibleBy3And5(int number) {
        assertEquals("FizzBuzz", fizzBuzz.convert(number));
    }
}
