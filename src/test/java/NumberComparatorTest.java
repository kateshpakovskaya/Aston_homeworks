import lesson_7.NumberComparator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberComparatorTest {

    NumberComparator numberComparator = new NumberComparator();

    @Test
    void shouldSayFirstNumberIsGreater() {
        String result = numberComparator.compare(55, 54);

        assertEquals("Первое число больше", result);
    }

    @Test
    void shouldSaySecondNumberIsGreater() {
        String result = numberComparator.compare(3, 4);

        assertEquals("Второе число больше", result);
    }

    @Test
    void shouldSayNumbersAreEqual() {
        String result = numberComparator.compare(100, 100);

        assertEquals("Числа равны", result);
    }
}
