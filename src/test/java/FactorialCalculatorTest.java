import lesson_7.FactorialCalculator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialCalculatorTest {
    private final FactorialCalculator calculator =
            new FactorialCalculator();

    @Test
    public void shouldCalculateFactorialForFive() {
        long result = calculator.calculate(5);

        Assert.assertEquals(result, 120);
    }

    @Test
    public void shouldReturnOneForZeroFactorial() {
        long result = calculator.calculate(0);

        Assert.assertEquals(result, 1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shouldThrowExceptionForNegativeNumber() {
        calculator.calculate(-1);
    }
}