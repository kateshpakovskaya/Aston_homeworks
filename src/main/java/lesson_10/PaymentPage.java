package lesson_10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class PaymentPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Сумма вида "100.00 BYN" в блоке
    private final By amountText = By.cssSelector(".pay-description__cost span");

    // Описание вида "Оплата: Услуги связи ... +375297777777"
    private final By descriptionText = By.cssSelector(".pay-description__text span");

    // Поля реквизитов карты (по реальной разметке из HTML), номер карты
    private final By cardNumberInput = By.cssSelector("input[formcontrolname='creditCard']#cc-number");

    // Срок действия карты
    private final By cardExpiryInput = By.cssSelector("input[formcontrolname='expirationDate']");

    // CVC/CVV
    private final By cardCvvInput = By.cssSelector("input[formcontrolname='cvc']");

    // Имя держателя карты
    private final By cardHolderInput = By.cssSelector("input[formcontrolname='holder']");

    // Кнопка оплаты с текстом вида "100.00 BYN"
    private final By payButton = By.cssSelector("button[type='submit'] span");

    // Иконки платёжных систем под полем номера карты
    private final By cardBrandIcons = By.cssSelector("div.cards-brands img");

    // Иконки методов оплаты внизу (Apple Pay, Google Pay и др.)
    private final By paymentMethodIcons = By.cssSelector(".card-page__methods-container svg, .card-page__methods-container img");

    public PaymentPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void waitForLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(amountText));
    }

    public String getAmountText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(amountText)).getText().trim();
    }

    public String getDescriptionText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(descriptionText)).getText().trim();
    }

    public String getCardNumberPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumberInput)).getDomAttribute("placeholder");
    }

    public String getCardExpiryPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cardExpiryInput)).getDomAttribute("placeholder");
    }

    public String getCardCvvPlaceholder() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(cardCvvInput));
        return input.getAttribute("placeholder");
    }

    public String getCardHolderPlaceholder() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cardHolderInput)).getDomAttribute("placeholder");
    }

    public String getPayButtonText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(payButton)).getText().trim();
    }

    public List<WebElement> getCardBrandIcons() {
        wait.until(ExpectedConditions.presenceOfElementLocated(cardBrandIcons));
        return driver.findElements(cardBrandIcons);
    }

    public List<WebElement> getPaymentMethodIcons() {
        wait.until(ExpectedConditions.presenceOfElementLocated(paymentMethodIcons));
        return driver.findElements(paymentMethodIcons);
    }
}