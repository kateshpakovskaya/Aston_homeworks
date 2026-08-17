package lesson_5;

public class MyArraySizeException extends Exception{
    public MyArraySizeException() {
        super("Размер массива должен быть 4x4");
    }
}

class MyArrayDataException extends Exception {
    public MyArrayDataException(int row, int column, String value) {
        super(
                "Неверные данные в ячейке ["
                        + row + "][" + column + "]: " + value
        );
    }
}
