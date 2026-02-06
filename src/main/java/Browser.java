
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Browser {

    public enum BrowserName {
        CHROME,
        FIREFOX
    }

    //выбор драйвера браузера по его названию
    public static WebDriver getWebDriver(BrowserName browserName) {
        switch (browserName) {
            case CHROME:
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--window-size=1920,1080");
                return new ChromeDriver(options);
            case FIREFOX:
                return new FirefoxDriver();
            default: throw new RuntimeException("Введите значение константы BROWSER_NAME: chrome или firefox");
        }
    }

    // уменьшение масштаба экрана для лучшей наглядности и отображения всех элементов
    public static void screenZoom(WebDriver driver, double size) {
        new Actions(driver)
                .keyDown(Keys.CONTROL)
                .sendKeys(Keys.SUBTRACT)
                .keyUp(Keys.CONTROL)
                .perform();

        ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='" + size + "'");
    }
}
