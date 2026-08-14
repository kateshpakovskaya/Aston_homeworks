package lesson_4_1;

public class LessonFour {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Шарик");
        Dog dog2 = new Dog("Тузик");
        Dog dog3 = new Dog("Бобик");

        Cat cat1 = new Cat("Атос");
        Cat cat2 = new Cat("Портос");
        Cat cat3 = new Cat("Арамис");

        dog1.run(188);
        dog2.swim(9);

        cat1.run(130);
        cat1.swim(4);

        System.out.println("--------------------");

        System.out.println("Создано животных: " + Animal.getAnimalsCount());
        System.out.println("Создано собак: " + Dog.getDogsCount());
        System.out.println("Создано котов: " + Cat.getCatsCount());

        System.out.println("--------------------");

        Bowl bowl = new Bowl(30);

        Cat[] cats = {cat1, cat2, cat3};

        for (Cat cat : cats) {
            cat.eat(bowl, 30);
        }

        System.out.println("--------------------");
        bowl.printInfo();

        for (Cat cat : cats) {
            cat.printSatiety();
        }

        System.out.println("--------------------");

        bowl.addFood(5);
        bowl.printInfo();

    }
}
