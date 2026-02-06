package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static pages.supportPages.BasePage.getTextElement;

public class AuthPage {

    private WebDriver driver;

    // локатор кнопки с текстом "Войти" на странице авторизации
    private static final By ENTER_BUTTON = By.xpath(".//span[text() = 'Войти']");
    // локатор поля ввода "Email"
    private static final By EMAIL = By.id("email");
    // локатор поля ввода "Пароль"
    private static final By PASSWORD = By.id("password");
    // локатор поля ввода "Пароль"
    private static final By WARNING = By.xpath(".//h1[text() = 'Подключение не защищено']");
    // локатор поля "Дополнительные настройки"
    private static final By DETAILS_BUTTON = By.id("details-button");
    // локатор поля "Перейти на сайт"
    private static final By FINAL_PARAGRAPH = By.id("proceed-link");
    // алерт при частой авторизации под одним и тем же пользователем (Вы отправляете слишком много запросов, попробуйте попытку позднее)
    private static final By ALERT_ENTER = By.xpath(".//div[@class = 'ant-alert-description']");

    public AuthPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Заполнение окна авторизации пользователя и выбор кнопки 'Войти'")
    public void authentication(String email, String password) {

        if (driver.findElement(WARNING).isDisplayed()) {
            driver.findElement(DETAILS_BUTTON).click();
            driver.findElement(FINAL_PARAGRAPH).click();
            if (getTextElement(driver, ENTER_BUTTON, 5).equals("Войти")) {
                authorization(email, password);
            }
        } else {
            if (getTextElement(driver, ENTER_BUTTON, 5).equals("Войти")) {
                authorization(email, password);
            }
        }
    }

    // ввод кредов
    public void authorization(String email, String password) {
        // заполнение полей авторизации
        driver.findElement(EMAIL).sendKeys(email);
        driver.findElement(PASSWORD).sendKeys(password);
        // в случае появление окна предупреждения, происходит ожидание (в сек.) до след. нажатия на кнопку
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(47));
        wait.until(ExpectedConditions.elementToBeClickable(ENTER_BUTTON)).click();

        // ожидание завершения авторизации
        try {
            wait.until(d -> {
                try {
                    return !driver.findElement(ENTER_BUTTON).isDisplayed();
                } catch (NoSuchElementException e) {
                    return true;
                }
            });
        } catch (TimeoutException e) {
            // если стандартное ожидание не сработало и вышло предупреждение о большом кол-ве запросов
            if (!driver.findElements(ALERT_ENTER).isEmpty()) {
                wait.until(ExpectedConditions.elementToBeClickable(ENTER_BUTTON)).click();
                }
            }
    }
}
