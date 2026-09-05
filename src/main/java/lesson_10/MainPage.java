package lesson_10;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Выпадающий список выбора способа оплаты
    public final By selectHeader = By.cssSelector(".select__wrapper .select__header");
    public final By selectList = By.cssSelector(".select__wrapper .select__list");
    public final By servicesTabOption = By.xpath("//ul[contains(@class,'select__list')]//p[text()='Услуги связи']");
    public final By homeInternetTabOption = By.xpath("//ul[contains(@class,'select__list')]//p[text()='Домашний интернет']");
    public final By installmentTabOption = By.xpath("//ul[contains(@class,'select__list')]//p[text()='Рассрочка']");
    public final By debtTabOption = By.xpath("//ul[contains(@class,'select__list')]//p[text()='Задолженность']");

    // Активная (открытая) форма и её поля
    public final By activeForm = By.xpath("//form[contains(@class,'pay-form') and contains(@class,'opened')]");
    public final By activeFormInputs = By.xpath("//form[contains(@class,'pay-form') and contains(@class,'opened')]//input");
    public final By activeFormSubmitButton = By.xpath("//form[contains(@class,'pay-form') and contains(@class,'opened')]//button[@type='submit']");

    // Поля формы "Услуги связи"
    public final By phoneInput = By.id("connection-phone");
    public final By sumInput = By.id("connection-sum");

    public MainPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private void openTab(By optionLocator) {
        WebElement list = driver.findElement(selectList);
        if (!list.isDisplayed()) {
            driver.findElement(selectHeader).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(selectList));
        }
        wait.until(ExpectedConditions.elementToBeClickable(optionLocator)).click();
    }

    public void openServicesTab() {
        openTab(servicesTabOption);
    }

    public void openHomeInternetTab() {
        openTab(homeInternetTabOption);
    }

    public void openInstallmentTab() {
        openTab(installmentTabOption);
    }

    public void openDebtTab() {
        openTab(debtTabOption);
    }

    public List<WebElement> getActiveFormInputs() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(activeForm));
        return driver.findElements(activeFormInputs);
    }

    // Форма "Услуги связи"

    public void enterPhoneNumber(String phone) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneInput));
        input.clear();
        input.sendKeys(phone);
    }

    public String getPhoneInputValue() {
        return driver.findElement(phoneInput).getAttribute("value");
    }

    public void enterSum(String sum) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(sumInput));
        input.clear();
        input.sendKeys(sum);
    }

    public void clickSubmitButton() {
        wait.until(ExpectedConditions.elementToBeClickable(activeFormSubmitButton)).click();
    }
}