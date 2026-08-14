package lesson_3;

import java.util.ArrayList;

public class Park {
    private String namePark;
    private String addressPark;
    private String workingHoursPark;
    ArrayList<Attraction> attractions = new ArrayList<>();

    public Park(String namePark, String addressPark, String workingHoursPark) {
        this.namePark = namePark;
        this.addressPark = addressPark;
        this.workingHoursPark = workingHoursPark;
    }

    public void addAttraction(String name, String workingHours, int price) {
        Attraction attraction = new Attraction(name, workingHours, price);
        attractions.add(attraction);
    }

    public void printParkInfo() {
        System.out.println("Парк: " + namePark);
        System.out.println("Адрес: " + addressPark);
        System.out.println("Время работы парка: " + workingHoursPark);
        System.out.println("\nАттракционы:");

        for (Attraction attraction : attractions) {
            attraction.printInfo();
            System.out.println("----------------");
        }
    }

    public class Attraction {
        private String name;
        private String workingHours;
        private int price;
        public Attraction(String name, String workingHours, int price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Название: " + name);
            System.out.println("Время работы: " + workingHours);
            System.out.println("Стоимость: " + price + "\tруб.");
        }
    }
}

