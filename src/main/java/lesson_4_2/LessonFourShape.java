package lesson_4_2;

import java.awt.*;

class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(6, "Зеленый", "Белый"
        );

        Shape rectangle = new Rectangle(9, 6, "Синий", "Зеленый"
        );

        Shape triangle = new Triangle(9, 4, 5, "Зеленый", "Красный"
        );

        Shape[] shapes = {circle, rectangle, triangle};

        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}