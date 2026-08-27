import lesson_7.Triangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleTest {

    @Test
    void shouldCalculateAreaForTriangle() {
        Triangle triangle = new Triangle(5, 3, 4);

        double result = triangle.calculateArea();

        assertEquals(6.0, result, 0.0001);
    }

    @Test
    void shouldThrowExceptionForInvalidTriangle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Triangle(1, 2, 10));
    }

    @Test
    void shouldThrowExceptionForNegativeNumberTriangle() {
        assertThrows(IllegalArgumentException.class,
                () -> new Triangle(-5, 3, 4));
    }
}
