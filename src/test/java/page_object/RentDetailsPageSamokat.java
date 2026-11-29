package page_object;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class RentDetailsPageSamokat {
    // Поле «Когда привезти самокат»
    private By deliveryDateInput = By.xpath("//input[contains(@placeholder,'Когда привезти самокат')]");
    // Выпадающий список «Срок аренды»
    private By rentPeriodInput = By.xpath("//div[@class='Dropdown-control' and contains(., 'Срок аренды')]");
    // Чекбокс «чёрный жемчуг»
    private By blackColorCheckbox = By.xpath("//div[contains(text(), 'Цвет самоката')]/..//input[@id='black']");
    // Чекбокс «серая безысходность»
    private By greyColorCheckbox = By.xpath("//div[contains(text(), 'Цвет самоката')]/..//input[@id='grey']");
    // Поле «Комментарий для курьера»
    private By commentInput = By.xpath("//input[@placeholder='Комментарий для курьера']");
    // Кнопка «Заказать» под формой аренды
    private By orderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");
    // Кнопка «Да» в окне подтверждения
    private By confirmOrderButton = By.xpath("//div[contains(@class, 'Order_Buttons')]/button[text()='Да']");
    // Заголовок окна успешного создания заказа
    private By successDialogTitle = By.xpath("//div[text()='Заказ оформлен']");

    private final WebDriver driver;

    public RentDetailsPageSamokat(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOfElementLocated(deliveryDateInput));
    }

    public void editDeliveryDate(String deliveryDate) {
        WebElement input = driver.findElement(deliveryDateInput);
        input.sendKeys(deliveryDate);
        input.sendKeys(Keys.ENTER);
    }

    public void editRentPeriod(String rentPeriod) {
        driver.findElement(rentPeriodInput).click();
        driver.findElement(rentPeriodOption(rentPeriod)).click();
    }

    public void selectColor(Color color) {
        By locator;
        if(color == Color.BLACK) {
            locator = blackColorCheckbox;
        } else {
            locator = greyColorCheckbox;
        }
        driver.findElement(locator).click();
    }

    public void editComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickOrder() {
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        driver.findElement(confirmOrderButton).click();
    }

    public void checkSuccessDialogTitle() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOfElementLocated(successDialogTitle));
    }

    // Вариант срока аренды в открытом списке
    private By rentPeriodOption(String rentPeriod) {
        return By.xpath("//div[@role='option' and contains(., '" + rentPeriod + "')]");
    }

    public enum Color {
        BLACK,
        GREY
    }
}
