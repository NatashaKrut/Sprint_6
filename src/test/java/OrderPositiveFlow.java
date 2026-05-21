import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pages.MainPage;
import pages.OrderPage;

public class OrderPositiveFlow {
    private WebDriver driver;


    public void createDriver(String browser) {
        switch (browser) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                driver = new FirefoxDriver(firefoxOptions);
                break;
            default: throw new AssertionError("Неизвестный браузер");
        }
        driver.get("https://qa-scooter.education-services.ru/");
    }

    @Test
    public void checkPositiveFlowFromOrderButtonAbove() {
        createDriver("chrome");
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButtonAbove();
        OrderPage orderPage = new OrderPage(driver);
        orderPage.setForWhomData("Мария", "Петрова", "ул Ленина, д 6", "Проспект Мира", "+79005552200");
        orderPage.clickNextButton();
        orderPage.setAboutRentData("31.05.2026", "трое суток", "серая безысходность", "Оставить у двери");
        orderPage.clickOrderButton();
        orderPage.clickYesButton();
        orderPage.checkOrderPlacedWindow();
    }

    @Test
    public void checkPositiveFlowFromOrderButtonBelow() {
        createDriver("chrome");
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOnCookiesButton();
        mainPage.scrollToOrderButtonBelow();
        mainPage.clickOrderButtonBelow();
        OrderPage orderPage = new OrderPage(driver);
        orderPage.setForWhomData("Мария", "Петрова", "ул Ленина, д 6", "Проспект Мира", "+79005552200");
        orderPage.clickNextButton();
        orderPage.setAboutRentData("31.05.2026", "трое суток", "серая безысходность", "Оставить у двери");
        orderPage.clickOrderButton();
        orderPage.clickYesButton();
        orderPage.checkOrderPlacedWindow();
    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }
}
