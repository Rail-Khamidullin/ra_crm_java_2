import io.qameta.allure.junit4.DisplayName;
import jdk.jfr.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.AuthPage;
import pages.DashboardPage;
import pages.MainPage;
import pages.PopupWindowsPage;
import static constants.Constants.NAME_PROFILE;
import static org.junit.Assert.assertEquals;

public class TestAuth {

    private WebDriver driver;

    @Before
    public void startUp() {
        // Создаём драйвер для браузера Chrome и устанавливаем размер окна
        driver = Browser.getWebDriver(InitialData.BROWSER_NAME);
        driver.get(InitialData.AUTH_PAGE_URL);
        driver.manage().window().maximize();
    }

    @Test
    @DisplayName("Авторизация пользователя")
    @Description("Авторизация пользователя через кнопку «Войти»")
    public void byMainWindowTest() {
        AuthPage authPage = new AuthPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        MainPage mainPage = new MainPage(driver);
        PopupWindowsPage popupWindowsPage = new PopupWindowsPage(driver);

        try {
            popupWindowsPage.waitHiddenErrorPopup();
            // авторизация в СРМ системе
            authPage.authentication(InitialData.REGISTRATION_EMAIL, InitialData.REGISTRATION_PASSWORD);

            // проверка, что пользователь находится в сущности дашборды
            String actualText = dashboardPage.getCreateDashboardText();
            assertEquals("Текст конпки должен быть 'Создать дашборд'", "Создать дашборд", actualText);

            // проверка отображения имени пользователя
            String nameProfile = mainPage.getNameProfile();
            System.out.println(nameProfile);
            assertEquals("Имя логина должно быть " + NAME_PROFILE, NAME_PROFILE, nameProfile);
        } catch (Exception e) {
            throw new AssertionError("Тест авторизации упал на шаге: " + e.getMessage(), e);
        }
    }

    @After
    public void tearDown() {
        // закрытие браузера
        this.driver.quit();
    }
}
