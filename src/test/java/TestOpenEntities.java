import io.qameta.allure.junit4.DisplayName;
import jdk.jfr.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import pages.*;
import pages.supportPages.EntityAndDescription;
import pages.OpenEntitiesPage;
import java.util.Arrays;
import java.util.Collection;
import static constants.Constants.TEXT_COLOR_ENTITY;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class TestOpenEntities extends BaseTest {

    private WebDriver driver;
    private final String nameEntity;        // название сущности в блоке слева
    private final Boolean tableIsVisible;   // есть ли таблица в сущности
    private final String actionButton;      // кнопка действия в сущности (например "Создать Контакт")
    private final String header;            // заголовок сущности
    private final Boolean tabs;             // есть ли блоки в сущности

    public TestOpenEntities(String nameEntity, Boolean tableIsVisible, String actionButton, String header, Boolean tabs) {
        this.nameEntity = nameEntity;
        this.tableIsVisible = tableIsVisible;
        this.actionButton = actionButton;
        this.header = header;
        this.tabs = tabs;
    }

    @Before
    public void startUp() {
        // создаём драйвер для браузера Chrome и устанавливаем размер окна
        driver = Browser.getWebDriver(InitialData.BROWSER_NAME);
        // авторизация в СРМ
        authCRM(driver);
    }

    @Parameterized.Parameters
    public static Collection<Object[]> setValue() {
        return Arrays.asList(
                // используем перечисление сущностей
                EntityAndDescription.DASHBOARDS.getValues(),
                EntityAndDescription.MEETINGS.getValues(),
                EntityAndDescription.CONTACTS.getValues(),
                EntityAndDescription.INTERESTS.getValues(),
                EntityAndDescription.DEALS.getValues(),
                EntityAndDescription.ADDITIONAL_AGREEMENTS.getValues(),
                EntityAndDescription.MORTGAGES.getValues(),
                EntityAndDescription.SETTLEMENTS.getValues(),
                EntityAndDescription.TRADE_IN.getValues(),
                EntityAndDescription.SBERCITY_PLUS.getValues(),
                EntityAndDescription.SCORING.getValues(),
                EntityAndDescription.INFOMETRICS.getValues(),
                EntityAndDescription.CHECKERBOARD.getValues(),
                EntityAndDescription.IMPORT.getValues(),
                EntityAndDescription.AGREEMENTS.getValues(),
                EntityAndDescription.CALENDAR.getValues(),
                EntityAndDescription.PAYMENTS.getValues(),
                EntityAndDescription.NOTIFICATIONS.getValues(),
                EntityAndDescription.REPORTS.getValues()
        );
    }

    @Test
    @DisplayName("Открытие сущностей")
    @Description("Проверка отображения сущности: Дела, Контакты, Лиды, Сделки," +
            "Доп. соглашения, Ипотека, Заселение, Трейд-ин" +
            "Сберсити+, Скоринг, Инфометрика, Каталог," +
            "Импорт ОН, Согласования, Календарь, Платежи, Уведомления, Отчёты")
    public void openEntitiesTest() {
        // установка масштаба экрана
        Browser.screenZoom(driver, 0.8);
        OpenEntitiesPage openEntitiesPage = new OpenEntitiesPage(driver);
        PopupWindowsPage popupWindowsPage = new PopupWindowsPage(driver);
        try {

            popupWindowsPage.waitHiddenErrorPopup();

            // выбор сущности в столбце слева
            openEntitiesPage.tapToEntity(nameEntity);

            // проверка отображение кнопки действия
            String actionButtonText = openEntitiesPage.getActionButtonText(actionButton);
            assertEquals("Текст конпки должен быть " + actionButton, actionButton, actionButtonText);

            // проверка отображение таблицы
            Boolean tableIsDisplayed = openEntitiesPage.tableIsDisplayed(tableIsVisible);
            assertEquals("Таблица должна отображаться " + tableIsVisible, tableIsVisible, tableIsDisplayed);

            // проверка отображение заголовка сущности
            String headerNameText = openEntitiesPage.getHeaderNameText(header);
            assertEquals("Текст заголовка должен быть " + header, header, headerNameText);

            // проверка, что кнопка сущности выбрана
            String getColor = openEntitiesPage.getColorTextEntity(nameEntity);
            assertEquals("Цвет выбранной кнопки = #107f8c ", TEXT_COLOR_ENTITY, getColor);

            // проверка открытия блоков внутри сущности, если такие имеются
            Boolean checkOpenTabs = openEntitiesPage.checkOpenTabs(nameEntity);
            assertEquals("Все ли блоки открываются", tabs, checkOpenTabs);

        } catch (Exception e) {
            throw new AssertionError("Тест сущности " + nameEntity + " упал на шаге: " + e.getMessage(), e);
        }
    }

    @After
    public void tearDown() {
        // закрытие браузера
        this.driver.quit();
    }
}
