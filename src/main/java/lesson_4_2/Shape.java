package lesson_4_2;

public interface Shape {
    double calculateArea();
    double calculatePerimeter();

    String getFillColor();

    String getBorderColor();

    String getName();

    default void printInfo() {
        System.out.println("Фигура: " + getName());
        System.out.println("Площадь: " + calculateArea());
        System.out.println("Периметр: " + calculatePerimeter());
        System.out.println("Цвет заливки: " + getFillColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println("--------------------");
    }
}
