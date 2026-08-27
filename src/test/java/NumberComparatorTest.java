import lesson_7.NumberComparator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NumberComparatorTest {
    private NumberComparator numberComparator = new NumberComparator();

    @Test
    public void shouldSayFirstNumberIsGreater() {
        String result = numberComparator.compare(100, 99);

        Assert.assertEquals(result, "Первое число больше");
    }

    @Test
    public void shouldSaySecondNumberIsGreater() {
        String result = numberComparator.compare(99, 100);

        Assert.assertEquals(result, "Второе число больше");
    }

    @Test
    public void shouldSayNumbersAreEqual() {
        String result = numberComparator.compare(10, 10);

        Assert.assertEquals(result, "Числа равны");
    }
}