package lesson_6_2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "+7-921-000-66-66");
        phoneBook.add("Петров", "+7-921-000-66-77");
        phoneBook.add("Иванов", "+7-911-666-77-77");
        phoneBook.add("Пупкин", "+7-921-000-66-66");

        System.out.println("--------------------");

        System.out.println("Телефоны Иванова:");
        System.out.println(phoneBook.get("Иванов"));

        System.out.println("Телефоны Петрова:");
        System.out.println(phoneBook.get("Петров"));

        System.out.println("Телефоны Пупкина:");
        System.out.println(phoneBook.get("Пупкин"));
    }
}
