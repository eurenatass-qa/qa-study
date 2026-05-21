import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Nested
    class AddTests {
        @Test
        void shouldAddTwoNumbers() {
            Calculator calc = new Calculator();
            assertEquals(5, calc.add(2, 3));
        }

        @ParameterizedTest
        @CsvSource({"2,3,5", "0,0,0", "10,5,15", "-1,1,0"})
        void shouldAddMultipleScenarios(int a, int b, int expected) {
            Calculator calc = new Calculator();
            assertEquals(expected, calc.add(a, b));
        }
    }

    @Nested
    class SubtractTests {
        @Test
        void shouldSubtractTwoNumbers() {
            Calculator calc = new Calculator();
            assertEquals(5, calc.subtract(10, 5));
        }
    }

    @Nested
    class MultiplyTests {
        @Test
        void shouldMultiplyTwoNumbers() {
            Calculator calc = new Calculator();
            assertEquals(10, calc.multiply(2, 5));
        }
    }

    @Nested
    class DivideTests {
        @Test
        void shouldDivideTwoNumbers() {
            Calculator calc = new Calculator();
            assertEquals(5, calc.divide(10, 2));
        }

        @Test
        void shouldThrowExceptionWhenDividingByZero() {
            Calculator calc = new Calculator();
            assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
        }
    }
}