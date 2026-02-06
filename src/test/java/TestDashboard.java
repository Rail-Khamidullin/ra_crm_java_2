import io.qameta.allure.junit4.DisplayName;
import jdk.jfr.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.AuthPage;
import pages.DashboardPage;
import pages.MainPage;
import static constants.Constants.TEXT_COLOR_ENTITY;
import static org.junit.Assert.assertEquals;

public class TestDashboard {

    private WebDriver driver;

    @Before
    public void startUp() {
        // Создаём драйвер для браузера Chrome и устанавливаем размер окна
        driver = Browser.getWebDriver(InitialData.BROWSER_NAME);
    }

    @Test
    @DisplayName("Дашборды")
    @Description("Проверка отображения сущности дашборды")
    public void byMainWindowTest() {
        driver.get(InitialData.AUTH_PAGE_URL);
        AuthPage authPage = new AuthPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        MainPage mainPage = new MainPage(driver);
        // авторизация в СРМ системе
        authPage.authentication(InitialData.REGISTRATION_EMAIL, InitialData.REGISTRATION_PASSWORD);

        // проверка, что пользователь находится в сущности дашборды
        String actualText = dashboardPage.getCreateDashboardText();
        assertEquals("Текст конпки должен быть 'Создать дашборд'", "Создать дашборд", actualText);

        // проверка цвета текста сущности "Дашборды", он показывает, что сущность выбрана
        String textColor = mainPage.getColorTextEntity();
        assertEquals("Цвет текста конпки должен быть #107f8c",TEXT_COLOR_ENTITY, textColor);
    }

    @After
    public void tearDown() {
        // закрытие браузера
        this.driver.quit();
    }
}
