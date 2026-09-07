package lesson_9;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentLogosTest extends BaseTest {

    @Test
    @DisplayName("Логотипы платёжных систем присутствуют и отображаются")
    void testPaymentLogosArePresent() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.paymentLogos));
        List<WebElement> logos = driver.findElements(mainPage.paymentLogos);

        assertFalse(logos.isEmpty(), "В блоке не найдено ни одного логотипа платёжной системы");
        for (WebElement logo : logos) {
            assertTrue(logo.isDisplayed(), "Логотип найден в DOM, но не отображается на экране");
            String src = logo.getDomAttribute("src");
            assertNotNull(src, "У логотипа отсутствует атрибут src");
            assertFalse(src.isBlank(), "У логотипа пустой атрибут src");
        }
    }
}