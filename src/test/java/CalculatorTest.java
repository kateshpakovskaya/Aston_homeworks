import lesson_7.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void shouldAddNumbers() {
        assertEquals(1, calculator.add(-100, 101));
    }

    @Test
    void shouldSubtractNumbers() {
        assertEquals(99, calculator.subtract(200, 101));
    }

    @Test
    void shouldMultiplyNumbers() {
        assertEquals(81, calculator.multiply(9, 9));
    }

    @Test
    void shouldDivideNumbers() {
        assertEquals(5, calculator.divide(10, 2));
    }

    @Test
    void shouldThrowExceptionWhenDividingByZero() {
        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(2, 0));
    }
}
