package page_object;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class MainPageSamokat {
    // Кнопка «Заказать» вверху страницы
    private By headerOrderButton = By.xpath("//*[contains(@class, 'Header_Nav')]//button[text() = 'Заказать']");
    // Кнопка «Заказать» внизу страницы
    private By bottomOrderButton = By.xpath("//*[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    private final WebDriver driver;

    public MainPageSamokat(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForPageLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOfElementLocated(headerOrderButton));
    }

    public void clickOrderButton(OrderButton button) {
        By locator;
        if(button == OrderButton.HEADER) {
            locator = headerOrderButton;
        } else {
            locator = bottomOrderButton;
        }
        driver.findElement(locator).click();
    }

    public String openFaqAnswer(String question) {
        WebElement questionButton = driver.findElement(faqQuestionButton(question));
        By answerPanel = faqAnswerPanel(questionButton.getDomAttribute("aria-controls"));
        questionButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(visibilityOfElementLocated(answerPanel));
        return driver.findElement(answerPanel).getText();
    }

    // Кнопка со стрелкой для вопроса в разделе «Вопросы о важном»
    private By faqQuestionButton(String question) {
        return By.xpath("//*[starts-with(@id, 'accordion__heading-') and contains(., '" + question + "')]");
    }

    // Панель с ответом, связанная с кнопкой вопроса
    private By faqAnswerPanel(String panelId) {
        return By.xpath("//*[@id='" + panelId + "']");
    }

    public enum OrderButton {
        HEADER,
        BOTTOM
    }
}
