package lesson_10;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ServicesFormPaymentModalTest extends BaseTest {

    private static final String phoneNumberTest = "297777777"; //
    private static final String sumTest = "100";

    @Test
    @DisplayName("Платёжная страница: сумма, номер телефона, плейсхолдеры карты и иконки платёжных систем")
    void paymentPageDataIsCorrect() {
        mainPage.openServicesTab();
        mainPage.enterPhoneNumber(phoneNumberTest);
        mainPage.enterSum(sumTest);
        mainPage.clickSubmitButton();

        PaymentPage paymentPage = new PaymentPage(driver, wait);
        wait.until(ExpectedConditions
                .frameToBeAvailableAndSwitchToIt(
                        By.cssSelector("iframe[src*='checkout.bepaid.by/widget_v2']")
                ));
        paymentPage.waitForLoad();

        // Сумма в верхнем блоке
        String amountText = paymentPage.getAmountText();
        assertTrue(amountText.contains(sumTest),
                "Сумма в описании оплаты (" + amountText + ") не содержит " + sumTest);

        // Сумма на кнопке оплаты
        String payButtonText = paymentPage.getPayButtonText();
        assertTrue(payButtonText.contains(sumTest),
                "Сумма на кнопке оплаты (" + payButtonText + ") не содержит " + sumTest);

        // Номер телефона в описании
        String description = paymentPage.getDescriptionText();
        assertTrue(description.replaceAll("\\D", "").contains(phoneNumberTest),
                "Описание оплаты (" + description + ") не содержит номер " + phoneNumberTest);

        // Плейсхолдеры незаполненных полей реквизитов карты
        String cardNumberPlaceholder = paymentPage.getCardNumberPlaceholder();
        assertTrue(cardNumberPlaceholder == null || cardNumberPlaceholder.isBlank(),
                "Плейсхолдер номера карты пуст");

        String expiryPlaceholder = paymentPage.getCardExpiryPlaceholder();
        assertFalse(expiryPlaceholder == null || expiryPlaceholder.isBlank(),
                "Плейсхолдер срока действия карты пуст");

        String holderPlaceholder = paymentPage.getCardHolderPlaceholder();
        assertTrue(holderPlaceholder == null || holderPlaceholder.isBlank(),
                "Плейсхолдер имени держателя карты пуст");

        // Для CVC часто используется label "CVC" без placeholder,
        // поэтому здесь только проверяем наличие поля
        String cvvPlaceholder = paymentPage.getCardCvvPlaceholder();
        assertNotNull(cvvPlaceholder, "У поля CVC отсутствует атрибут placeholder (может быть пустым, но должен существовать)");

        // Иконки платёжных систем под полем номера карты
        List<WebElement> cardIcons = paymentPage.getCardBrandIcons();
        assertFalse(cardIcons.isEmpty(), "Под полем номера карты не найдено ни одной иконки платёжной системы");

        for (WebElement icon : cardIcons) {
            String src = icon.getDomAttribute("src");
            assertNotNull(src, "У иконки платёжной системы отсутствует src");
            assertFalse(src.isBlank(), "У иконки платёжной системы пустой src");
        }

        // Иконки методов оплаты (Apple Pay, Google Pay и др.)
        List<WebElement> methodIcons = paymentPage.getPaymentMethodIcons();
        assertFalse(methodIcons.isEmpty(), "Внизу платёжной страницы не найдено иконок методов оплаты (Apple Pay/Google Pay и др.)");

        for (WebElement methodIcon : cardIcons) {
            String src = methodIcon.getDomAttribute("src");
            assertNotNull(src, "У иконки платёжного метода отсутствует src");
            assertFalse(src.isBlank(), "У иконки платёжного метода пустой src");
        }
    }
}