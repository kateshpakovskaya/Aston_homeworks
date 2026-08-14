package lesson_4_1;

public class Cat extends Animal {
    private static int catsCount;

    private boolean satiety;
    private static final int FOOD_PORTION = 10;

    public Cat(String name) {
        super(name);
        catsCount++;
        satiety = false;
    }

    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м.");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int foodAmount) {
        if (satiety) {
            System.out.println(name + " уже сыт.");
            return;
        }

        if (bowl.takeFood(foodAmount)) {
            satiety = true;
            System.out.println(name + " поел и теперь спит.");
        } else {
            System.out.println(name + " не поел: в миске недостаточно еды. " + name + " орёт и просит ещё.");
        }
    }

    public void printSatiety() {
        System.out.println(
                "Кот " + name + ": " + (satiety ? "сыт" : "голоден")
        );
    }
    public static int getCatsCount() {
        return catsCount;
    }
}
