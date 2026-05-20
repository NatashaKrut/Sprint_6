package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainPage {

    private WebDriver driver;

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Раздел Вопросы о важном
    private By questionsList = By.className("Home_SubHeader__zwi_E");
    // Стрелочка раскрывающая текст
    private String arrow = ".//div[text()='%s']";
    // Текст под стрелкой
    private By answer = By.xpath(".//div[@class='accordion__panel' and not(@hidden)]/p");
    // Закрыть куки
    private By cookiesButton = By.id("rcc-confirm-button");
    // Кнопка Заказать в верхнем правом углу
    private By orderButtonAbove = By.xpath(".//div[@class='Header_Nav__AGCXC']/button[text()='Заказать']");
    // Кнопка Заказать в центре страницы
    private By orderButtonBelow = By.xpath(".//div[@class='Home_FinishButton__1_cWm']/button[text()='Заказать']");

    public void scrollToQuestionsList() {
        WebElement element = driver.findElement(questionsList);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void clickOnArrow(String text) {
        driver.findElement(By.xpath(String.format(arrow, text))).click();
    }

    public void checkAnswerText(String text) {
        assertEquals(text, driver.findElement(answer).getText());
    }

    public void clickOnCookiesButton() {
        driver.findElement(cookiesButton).click();
    }

    public void scrollToOrderButtonBelow() {
        WebElement element = driver.findElement(orderButtonBelow);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    public void clickOrderButtonAbove() {
        driver.findElement(orderButtonAbove).click();
    }

    public void clickOrderButtonBelow() {
        driver.findElement(orderButtonBelow).click();
    }
}
