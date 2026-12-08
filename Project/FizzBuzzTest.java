package Project;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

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

    @Test
    void shouldReturnFizzBuzzAsString() {
        assertEquals("FizzBuzz", fizzBuzz.convert(15));
    }
}
