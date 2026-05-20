package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderPage {

    private WebDriver driver;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Поле ввода Имя
    private By nameInput = By.cssSelector("[placeholder='* Имя']");
    // Поле ввода Фамилия
    private By lastNameInput = By.cssSelector("[placeholder='* Фамилия']");
    // Поле ввода Адрес
    private By addressInput = By.cssSelector("[placeholder='* Адрес: куда привезти заказ']");
    // Поле ввода Метро
    private By metroInput = By.cssSelector("[placeholder='* Станция метро']");
    // Выпадающий список Метро
    private By metroList = By.xpath(".//div[@class='Order_Text__2broi']");
    // Поле ввода Телефон
    private By telephoneInput = By.cssSelector("[placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка Далее
    private By nextButton = By.className("Button_Middle__1CSJM");
    // Поле ввода Дата
    private By dateInput = By.cssSelector("[placeholder='* Когда привезти самокат']");
    // Поле ввода Срок аренды
    private By rentalPeriodInput = By.xpath(".//div[text()='* Срок аренды']");
    // Выпадающий список Срок аренды
    private By rentalPeriodOptions = By.cssSelector("[role='option']");
    // Поле Цвет самоката - черный
    private By blackScooterCheckBox = By.id("black");
    // Поле Цвет самоката - серый
    private By greyScooterCheckBox = By.id("grey");
    // Поле ввода Комментарий для курьера
    private By commentInput = By.cssSelector("[placeholder='Комментарий для курьера']");
    // Кнопка Заказать на странице создания заказа
    private By orderButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    // Кнопка Да в сплывающем окне подтверждения заказа
    private By yesButton = By.xpath(".//div[@class='Order_Buttons__1xGrp']/button[text()='Да']");
    // Окно Заказ оформлен
    private By orderPlacedWindow = By.xpath(".//div[@class='Order_ModalHeader__3FDaJ']");

    public void setName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void setLasName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void setAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void setMetroInput(String metro) {
        driver.findElement(metroInput).sendKeys(metro);
        List<WebElement> stations = driver.findElements(metroList);
        for (WebElement s : stations) {
            if (s.getText().equals(metro)) {
                s.click();
                break;
            }
        }
    }

    public void setTelephone(String telephone) {
        driver.findElement(telephoneInput).sendKeys(telephone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void setDate(String date) {
        driver.findElement(dateInput).sendKeys(date);
        driver.findElement(dateInput).sendKeys(Keys.ENTER);
    }

    public void setRentalPeriod(String period) {
        driver.findElement(rentalPeriodInput).click();
        List<WebElement> options = driver.findElements(rentalPeriodOptions);
        for (WebElement o : options) {
            if (o.getText().equals(period)) {
                o.click();
                break;
            }
        }
    }

    public void choiceBlackScooter() {
        driver.findElement(blackScooterCheckBox).click();
    }

    public void choiceGreyScooter() {
        driver.findElement(greyScooterCheckBox).click();
    }

    public void setComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void clickYesButton() {
        driver.findElement(yesButton).click();
    }

    public void checkOrderPlacedWindow() {
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.visibilityOf(driver.findElement(orderPlacedWindow)));
        assertTrue(driver.findElement(orderPlacedWindow).getText().contains("Заказ оформлен"));
    }

    public void setForWhomData(String name, String lastName, String address, String metro, String telephone) {
        setName(name);
        setLasName(lastName);
        setAddress(address);
        setMetroInput(metro);
        setTelephone(telephone);
    }

    public void setAboutRentData(String date, String period, String color, String comment) {
        setDate(date);
        setRentalPeriod(period);
        switch (color) {
            case "чёрный жемчуг":
                choiceBlackScooter();
                break;
            case "серая безысходность":
                choiceGreyScooter();
                break;

            default:
                throw new IllegalStateException("Указан несуществующий цвет " + color);
        }
        setComment(comment);
    }

}
