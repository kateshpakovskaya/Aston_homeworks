package lesson_9;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MoreInfoLinkTest extends BaseTest {

    @Test
    @DisplayName("Ссылка «Подробнее о сервисе» отображается и ведёт на другую страницу")
    void testMoreInfoLinkWorks() {
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.moreInfoLink));
        assertTrue(link.isDisplayed(), "Ссылка «Подробнее о сервисе» не отображается");

        String urlBeforeClick = driver.getCurrentUrl();
        link.click();

        wait.until(d -> !d.getCurrentUrl().equals(urlBeforeClick));
        assertNotEquals(urlBeforeClick, driver.getCurrentUrl(),
                "После клика по ссылке URL не изменился — переход не произошёл");
    }
}