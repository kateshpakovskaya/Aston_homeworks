package lesson_3;

public class LessonThree {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true
        );
        productsArray[1] = new Product("Xiaomi Redmi Note 14 Pro 4G", "10.01.2025",
                "Xiaomi Corporation", "China", 3900, false
        );
        productsArray[2] = new Product("Xiaomi Redmi 15", "15.03.2025",
                "Xiaomi Corporation", "China", 4299, false
        );
        productsArray[3] = new Product("Samsung Galaxy A16 5G", "10.01.2025",
                "Samsung Electronics", "Vietnam", 5777.68, true
        );
        productsArray[4] = new Product("Apple iPhone 17 Pro", "05.08.2024",
                "Apple Inc", "India", 6799, false
        );
        for (Product product : productsArray) {
            product.printInfo();
        }

        Park park = new Park("Диво Остров", "г. Санкт-Петербург, Крестовский пр., д.21",
                "11:00 - 22:00");
        park.addAttraction("Колесо обозрения", "11:00 - 22:00", 450);
        park.addAttraction("Водное диско", "11:00 - 21:00", 700);
        park.printParkInfo();
        Park.Attraction separateAttraction = park.new Attraction("Остров драконов",
                "12:00 - 20:00", 1300);
        System.out.println("Отдельно созданный аттракцион:");
        separateAttraction.printInfo();
    }
}
