
import api.UserJSON;
import io.qameta.allure.junit4.DisplayName;
import jdk.jfr.Description;
import org.jspecify.annotations.Nullable;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.MeetingsPage;
import pages.supportPages.SupportREST;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;


public class TestMeetings extends BaseTest {

    private WebDriver driver;
    // токен для API запросов
    private String token;
    // инициализация REST запросов
    SupportREST supportREST = new SupportREST();

    @Before
    public void startUp() {
        // создаём драйвер для браузера Chrome и устанавливаем размер окна
        driver = Browser.getWebDriver(InitialData.BROWSER_NAME);
        // авторизация в СРМ
        super.authCRM(driver);
        super.setUp();
        // получение токена
        token = supportREST.getToken(new UserJSON(InitialData.REGISTRATION_EMAIL,
                InitialData.REGISTRATION_PASSWORD,
                InitialData.REMEMBER_ME));
    }

    @Test
    @DisplayName("Дела")
    @Description("Проверка создания дела")
    public void meetingsTest() {
        // установка масштаба экрана
        Browser.screenZoom(driver, 0.8);
        MeetingsPage meetingsPage = new MeetingsPage(driver);

        try {
            // выбор сущности "Дела"
            meetingsPage.tapToMeeting("Дела");
            // выбор кнопки 'Создать Дело' в сущности Дела
            meetingsPage.tapActionButton();
            // заполнение обязательных полей для создания дела
            meetingsPage.choiceType();
            meetingsPage.choiceCategory();
            meetingsPage.choiceDateDay();
            Thread.sleep(2000);
            meetingsPage.choiceDateTime();
            meetingsPage.setTextOnlineUrl();
            meetingsPage.setRelationWith();
            meetingsPage.tapToButtonCreateMeeting();

            // проверка отображения всех кнопок созданного дела
            Boolean buttonIsVisible = meetingsPage.checkButtonsPage();
            assertEquals("Все ли кнопки отображаются", true, buttonIsVisible);

            // взятие название дела и сверяем его с названием дела в БД
            String nameMeeting = meetingsPage.getNameMeeting();
            assertEquals("Название дела должно быть: '" + nameMeeting + "'",
                    nameMeeting, supportREST.getNameMeeting(token));

            meetingsPage.tapToMeeting("Дела");

            // проверка наличия созданного дела в таблице с делами
            String idMeeting = meetingsPage.getIdMeetingOnTable();
            assertEquals("Дело отображается в таблице сущности 'Дела'",
                    idMeeting, String.valueOf(supportREST.getIdMeeting(token)));

        } catch (Exception e) {
            throw new AssertionError("Тест на создание дела упал на шаге: " + e.getMessage(), e);
        }
    }

    @After
    public void tearDown() {
        // получение id созданного дела
        int id = supportREST.getIdMeeting(token);
        // удаление дела
        supportREST.deleteMeeting(token, id);
        // закрытие браузера
        this.driver.quit();
    }
}
