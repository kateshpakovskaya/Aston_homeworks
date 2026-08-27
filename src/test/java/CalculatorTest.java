import lesson_7.Calculator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {
    private Calculator calculator = new Calculator();

    @Test
    public void shouldAddNumbers() {
        Assert.assertEquals(calculator.add(5, 5), 10);
    }

    @Test
    public void shouldSubtractNumbers() {
        Assert.assertEquals(calculator.subtract(11, 10), 1);
    }

    @Test
    public void shouldMultiplyNumbers() {
        Assert.assertEquals(calculator.multiply(5, 5), 25);
    }

    @Test
    public void shouldDivideNumbers() {
        Assert.assertEquals(calculator.divide(10, 2), 5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void shouldThrowExceptionWhenDividingByZero() {
        calculator.divide(10, 0);
    }
}