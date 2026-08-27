import lesson_7.Triangle;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleTest {

    @Test
    public void shouldCalculateAreaForThreeFourFiveTriangle() {
        Triangle triangle = new Triangle(3, 4, 5);

        double result = triangle.calculateArea();

        Assert.assertEquals(result, 6.0, 0.0001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shouldThrowExceptionForInvalidTrianglEwithNegativeSide() {
        new Triangle(-5, 2, 4);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shouldThrowExceptionForInvalidTriangle() {
        new Triangle(1, 2, 10);
    }
}