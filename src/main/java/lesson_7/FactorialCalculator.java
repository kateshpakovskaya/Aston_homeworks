package lesson_7;

public class FactorialCalculator {

    public long calculate(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Факториал нельзя вычислить для отрицательного числа");
        }

        long result = 1;

        for (int i = 1; i <= number; i++) {
            result = result * i;
        }

        return result;
    }
}
