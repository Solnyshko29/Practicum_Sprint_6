package page_object;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class OrderPageSamokat {
    // Поле «Имя»
    private By firstNameInput = By.xpath("//input[contains(@placeholder, 'Имя')]");
    // Поле «Фамилия»
    private By secondNameInput = By.xpath("//input[contains(@placeholder, 'Фамилия')]");
    // Поле «Адрес»
    private By addressInput = By.xpath("//input[contains(@placeholder, 'Адрес')]");
    // Поле «Станция метро»
    private By metroStationInput = By.xpath("//input[contains(@placeholder, 'Станция метро')]");
    // Поле «Телефон»
    private By phoneNumberInput = By.xpath("//input[contains(@placeholder, 'Телефон')]");
    // Кнопка «Далее»
    private By nextButton = By.xpath("//button[text()='Далее']");

    private final WebDriver driver;

    public OrderPageSamokat(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOfElementLocated(firstNameInput));
    }

    public void editFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void editSecondName(String lastName) {
        driver.findElement(secondNameInput).sendKeys(lastName);
    }

    public void editAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void editMetroStation(String metroStation) {
        driver.findElement(metroStationInput).click();
        driver.findElement(metroOption(metroStation)).click();
    }

    public void editPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberInput).sendKeys(phoneNumber);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    // Станция в выпадающем списке метро
    private By metroOption(String stationName) {
        return By.xpath("//button[.='" + stationName + "']");
    }
}
