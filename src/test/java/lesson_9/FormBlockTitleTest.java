package lesson_9;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

public class FormBlockTitleTest extends BaseTest {

    private static final String EXPECTED_TITLE = "ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ";

    @Test
    @DisplayName("Название блока «Онлайн пополнение без комиссии» отображается корректно")
    void testBlockTitleIsCorrect() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.formBlockTitle));
        assertTrue(title.isDisplayed(), "Заголовок блока не отображается на странице");
        assertEquals(EXPECTED_TITLE, title.getText().trim(), "Текст заголовка блока не совпадает с ожидаемым");
    }
}