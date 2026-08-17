package lesson_4_1;

public class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = food;
    }

    public boolean takeFood(int foodAmount) {
        if (food >= foodAmount) {
            food -= foodAmount;
            return true;
        }
        return false;
    }

    public void addFood(int foodAmount) {
        if (foodAmount > 0) {
            food += foodAmount;
            System.out.println("В миску добавили " + foodAmount + " еды.");
        }
    }
    public void printInfo() {
        System.out.println("Количество еды в миске: " + food);
    }
}
