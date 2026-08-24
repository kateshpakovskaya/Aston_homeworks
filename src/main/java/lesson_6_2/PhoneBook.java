package lesson_6_2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private Map<String, List<String>> phoneBook;

    public PhoneBook() {
        phoneBook = new HashMap<>();
    }

    public void add(String surname, String phone) {
        if (phoneExists(phone)) {
            System.out.println("Данный номер " + phone + " уже существует в телефонном справочнике.");
            return;
        }

        if (!phoneBook.containsKey(surname)) {
            phoneBook.put(surname, new ArrayList<>());
        }

        phoneBook.get(surname).add(phone);

        System.out.println("Добавлена запись: " + surname + " — " + phone);
    }

    public List<String> get(String surname) {
        return phoneBook.get(surname);
    }

    private boolean phoneExists(String phone) {
        for (List<String> phones : phoneBook.values()) {
            if (phones.contains(phone)) {
                return true;
            }
        }
        return false;
    }
}
