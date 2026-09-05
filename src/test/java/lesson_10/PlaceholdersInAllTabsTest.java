package lesson_10;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlaceholdersInAllTabsTest extends BaseTest{

    @Test
    @DisplayName("Услуги связи: плейсхолдеры незаполненных полей не пусты")
    void servicesTabPlaceholdersNotEmpty() {
        mainPage.openServicesTab();
        assertPlaceholdersNotEmpty();
    }

    @Test
    @DisplayName("Домашний интернет: плейсхолдеры незаполненных полей не пусты")
    void homeInternetTabPlaceholdersNotEmpty() {
        mainPage.openHomeInternetTab();
        assertPlaceholdersNotEmpty();
    }

    @Test
    @DisplayName("Рассрочка: плейсхолдеры незаполненных полей не пусты")
    void installmentTabPlaceholdersNotEmpty() {
        mainPage.openInstallmentTab();
        assertPlaceholdersNotEmpty();
    }

    @Test
    @DisplayName("Задолженность: плейсхолдеры незаполненных полей не пусты")
    void debtTabPlaceholdersNotEmpty() {
        mainPage.openDebtTab();
        assertPlaceholdersNotEmpty();
    }

    private void assertPlaceholdersNotEmpty() {
        List<WebElement> inputs = mainPage.getActiveFormInputs();
        assertFalse(inputs.isEmpty(), "На активной вкладке не найдено ни одного поля ввода");

        for (WebElement input : inputs) {
            assertTrue(input.isDisplayed(), "Поле ввода найдено в DOM, но не отображается");
            String placeholder = input.getAttribute("placeholder");
            assertNotNull(placeholder, "У поля отсутствует атрибут placeholder");
            assertFalse(placeholder.isBlank(), "Плейсхолдер поля пуст");
        }
    }
}