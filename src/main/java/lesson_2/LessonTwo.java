package lesson_2;

public class LessonTwo {
    public static void main(String[] args) {
        printThreeWords();//1
        checkSumSign();//2
        printColor();//3
        compareNumbers();//4
        isSumInRange(6,10);//5
        printNumber(8);//6
        isNegativeNumber(0);//7
        printString("Мышки и кошки", 3);//8
        isLeapYear(2024);//9
        int [] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};//10
        invertBitsArray(array);
        makeArray();//11
        makeArrayMultipliedByTwo();//12
        squareArray();//13
        createOneDimensionalArray(5, 6);//14
    }

    static void printThreeWords() {
        String [] words = { "Orange", "Banana", "Apple" };
        System.out.printf("*** Task 1 ***\n");
        for (String word: words) {
            System.out.printf(word + "\n");
        }
    }

    static void checkSumSign() {
        int a = 5;
        int b = -4;
        int sum = a + b;
        System.out.printf("*** Task 2 ***\n");
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    static void printColor() {
        int value = 55;
        System.out.printf("*** Task 3 ***\n");
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    static void compareNumbers() {
        int a = 25;
        int b = 23;
        System.out.printf("*** Task 4 ***\n");
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        System.out.printf("*** Task 5 ***\n");
        boolean isSum = sum >= 10 && sum <= 20;
        System.out.printf(isSum + "\n");
        return isSum;
    }

    static void printNumber(int number) {
        System.out.printf("*** Task 6 ***\n");
        if (number >= 0) {
            System.out.println("Положительное число");
        } else {
            System.out.println("Отрицательное число");
        }
    }

    static boolean isNegativeNumber(int number) {
        System.out.printf("*** Task 7 ***\n");
        boolean isNegative = number < 0;
        System.out.printf("number isNegative: " + isNegative + "\n");
        return isNegative;
    }

    static void printString(String text, int count) {
        System.out.printf("*** Task 8 ***\n");
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    static boolean isLeapYear(int year) {
        System.out.printf("*** Task 9 ***\n");
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        System.out.printf(isLeap + "\n");
        return isLeap;
    }

    static void invertBitsArray(int [] array) {
        System.out.printf("*** Task 10 ***\n");
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] == 1 ? 0 : 1;
            System.out.printf(array[i] + "\n");
        }
    }

    static void makeArray() {
        var array =  new int[100];
        System.out.printf("*** Task 11 ***\n");
        for (int i = 1; i <= 100; i++) {
            array[i - 1] = i;
        }
        for (int num: array) {
            System.out.printf(num +"\n");
        }
    }

    static void makeArrayMultipliedByTwo() {
        int [] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.printf("*** Task 12 ***\n");
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] *= 2;
            }
        }
        for (int value : array) {
            System.out.print(value + "\n");
        }
    }

    static void squareArray() {
        int size = 5;
        int[][] array = new int[size][size];
        System.out.printf("*** Task 13 ***\n");

        for (int i = 0; i < size; i++) {
            array[i][i] = 1;
            array[size - 1 - i][i] = 1;
        }
        for (int[] row : array) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    static int[] createOneDimensionalArray(int len, int initialValue) {
        int[] array = new int[len];
        System.out.printf("*** Task 14 ***\n");
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
            System.out.print(initialValue + " ");
        }
        return array;
    }
}
