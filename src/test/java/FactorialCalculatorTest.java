import lesson_7.FactorialCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FactorialCalculatorTest {
    private final FactorialCalculator calculator = new FactorialCalculator();

    @Test
    void shouldCalculateFactorialForNumber() {
        long result = calculator.calculate(4);

        assertEquals(24, result);
    }

    @Test
    void shouldReturnOneForZeroFactorial() {
        long result = calculator.calculate(0);

        assertEquals(1, result);
    }

    @Test
    void shouldThrowExceptionForNegativeNumber() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculate(-1));
    }
}
