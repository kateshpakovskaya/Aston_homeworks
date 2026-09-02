package lesson_9;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

public class MoreInfoLinkTest extends BaseTest{

    @Test
    @DisplayName("Ссылка «Подробнее о сервисе» отображается и ведёт на другую страницу")
    void testMoreInfoLinkWorks() {
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.moreInfoLink));
        assertTrue(link.isDisplayed(), "Ссылка «Подробнее о сервисе» не отображается");

        String href = link.getAttribute("href");
        assertNotNull(href, "У ссылки отсутствует атрибут href");
        assertFalse(href.isBlank(), "Атрибут href ссылки пуст");

        String urlBeforeClick = driver.getCurrentUrl();
        link.click();

        wait.until(d -> !d.getCurrentUrl().equals(urlBeforeClick));
        assertNotEquals(urlBeforeClick, driver.getCurrentUrl(),
                "После клика по ссылке URL не изменился — переход не произошёл");

        WebElement infoHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.moreInfoText));
        assertFalse(infoHeading.getText().trim().isEmpty(),
                "После перехода заголовок страницы с описанием сервиса пуст");
    }
}