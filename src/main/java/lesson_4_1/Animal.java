package lesson_4_1;

abstract class Animal {
    protected String name;

    private static int animalsCount;

    public Animal(String name) {
        this.name = name;
        animalsCount++;
    }

    public abstract void run(int distance);

    public abstract void swim(int distance);

    public static int getAnimalsCount() {
        return animalsCount;
    }
}
