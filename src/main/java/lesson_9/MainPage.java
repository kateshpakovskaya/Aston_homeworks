package lesson_9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    private final WebDriver driver;
    public final By servicesTab = By.xpath("//button[@class='select_header']//*[contains(text(),'Услуги связи')]");
    private WebDriverWait wait;
    public final By formBlockTitle = By.xpath("//div[@class='pay__wrapper']//h2");
    public final By phoneInput = By.id("connection-phone");
    public final By sumInput = By.id("connection-sum");
    public final By submitButton = By.xpath("//button[contains(@class, 'button button__default') and normalize-space(.)='Продолжить']");
    public final By paymentLogos = By.xpath("//div[contains(@class,'pay__partners')]//img");
    public final By moreInfoLink = By.xpath("//div[contains(@class, 'pay__wrapper')]//a[contains(text(), " +
            "'Подробнее о сервисе')]");
    public final By paymentFormFrame = By.cssSelector("iframe[src*='checkout.bepaid.by/widget_v2']");

    public MainPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getBlockTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formBlockTitle)).getText().trim();
    }

    public boolean isPaymentFormFrameVisible() {
        WebElement paymentFormFrameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(paymentFormFrame));
        return paymentFormFrameElement.isDisplayed();
    }
}