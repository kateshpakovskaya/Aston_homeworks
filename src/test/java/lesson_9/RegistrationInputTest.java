package lesson_9;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationInputTest extends BaseTest {
    private static final String TEST_PHONE = "297777777";

    @Test
    @DisplayName("Форма «Услуги связи»: заполнение номера и клик по кнопке «Продолжить»")
    void testServicesFormFillAndSubmit() {
        List<WebElement> tabs = driver.findElements(mainPage.servicesTab);
        if (!tabs.isEmpty() && tabs.getFirst().isDisplayed()) {
            tabs.getFirst().click();
        }

        WebElement phoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.phoneInput));
        phoneField.clear();
        phoneField.sendKeys(TEST_PHONE);

        String actualPhoneValue = phoneField.getDomProperty("value").replaceAll("\\D", "");
        assertEquals(TEST_PHONE, actualPhoneValue, "Введённый номер телефона не совпадает с ожидаемым");

        WebElement sumField = driver.findElement(mainPage.sumInput);
        sumField.clear();
        sumField.sendKeys("10");

        WebElement submitBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(mainPage.submitButton));
        assertTrue(submitBtn.isDisplayed(), "Кнопка «Продолжить» не отображается");
        assertTrue(submitBtn.isEnabled(), "Кнопка «Продолжить» неактивна после заполнения формы");

        wait.until(ExpectedConditions.elementToBeClickable(mainPage.submitButton));
        submitBtn.click();
        assertTrue(mainPage.isPaymentFormFrameVisible(), "Форма оплаты не открылась");
    }
}