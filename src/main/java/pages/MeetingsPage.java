package pages;

import constants.ArraysEntities;
import constants.Constants;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.date.Date;
import pages.locators.Locators;
import pages.supportPages.BasePage;
import pages.supportPages.EntityCard;
import java.util.Arrays;
import static constants.Constants.INTEREST;
import static pages.supportPages.BasePage.scrollToButton;

// Дела
public class MeetingsPage {

    private final WebDriver driver;

    // локатор поля Тип
    private static final By TYPE_SELECT = By.xpath("//div[contains(@class, 'ant-select-selector') " +
            "and .//input[@id='type']]");
    // локатор кнопки выбора типа дела
    private static final By MEETING = By.xpath("//div[contains(@class, 'ant-select-item-option') " +
            "and contains(., 'Встреча')]");
    // локатор поля категория
    private static final By CATEGORY = By.xpath("//div[contains(@class, 'ant-select-selector') " +
            "and .//input[@id = 'category']]");
    // локатор выбора типа встречи
    private static final By ONLINE_MEETING = By.xpath("//div[contains(@class, 'ant-select-item-option')" +
            " and contains(., 'Онлайн встреча')]");
    // локатор поля с выбором даты встречи
    private static final By DATE_DAY = By.xpath("//div[contains(@class, 'ant-picker-input')" +
            " and .//input[@id = 'timeSlot_date']]");
    // локатор выбора дня встречи
    private static final By DATE_DAY_SLOT = By.xpath("//td[@title='" + Date.currentDate() + "']");
    // локатор поля выбора времени встречи
    private static final By DATE_TIME = By.xpath("//div[contains(@class, 'ant-select-selector') and .//input[@id='timeSlot_timeRange']]");
    // локатор выбора слота со временем
    private static final By DATE_TIME_SLOT = By.xpath("//div[contains(@class, 'ant-select-item-option')" +
            " and @title = '12:00 — 13:00']");
    // поле для заполнения url ссылки на встречу
    private static final By ONLINE_URL_FIELD = By.xpath(".//input[@id = 'o=n=l=i=n=e=U=r=l']");
    // локатор поля 'С кем'
    private static final By RELATION_WITH = By.xpath(".//input[@id = 'relationWith']");
    // выбор пользователя из списка 'С кем'
    private static final By INTEREST_MEETING = By.xpath("//div[@class='rc-virtual-list-holder']" +
            "//div[contains(@class, 'ant-select-item-option') and contains(., '" + INTEREST + "')]");
    // локатор кнопки 'Создать дело'
    private static final By CREATE_MEETING_BUTTON = By.xpath("//button[.//span[text()='Создать дело']]");
    // локатор id дела в таблице с делами
    private static final By ID_MEETING_ON_TABLE = By.xpath(".//tr[@class = 'clickable-JNIQAI']//td[@data-cell-name='id']/div");
    // локатор наименования дела
    private static final By MEETING_NAME = By.xpath("//div[@class='ant-page-header-heading']//div[@class='page-header-title-content-WVt9FJ']");

    public MeetingsPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Выбор сущности 'Дела'")
    public void tapToMeeting(String nameEntity) {
        By entityLocator = Locators.nameEntity(nameEntity);
        // проверка, является ли сущность сервисом
        boolean isService = Arrays.stream(ArraysEntities.serviceEntities)
                .anyMatch(service -> service.getNameEntity().equals(nameEntity));

        if (isService) {
            // если это сервис - скроллим и открываем меню "Сервисы"
            By servicesMenuLocator = Locators.openSubmenu("Сервисы");
            scrollToButton(driver, servicesMenuLocator);
            BasePage.tapToEntity(driver, servicesMenuLocator, 2);
            System.out.println("Открыли меню 'Сервисы'");
            // задержку для раскрытия меню
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        // скроллим и тапаем по сущности
        scrollToButton(driver, entityLocator);
        BasePage.tapToEntity(driver, entityLocator, 2);
        System.out.println("Выбрали сущность: " + nameEntity);
    }

    @Step("Выбор кнопки 'Создать Дело' в сущности Дела")
    public void tapActionButton() {
        BasePage.tapToEntity(driver, Locators.actionButton("Создать Дело"), 5);
    }

    @Step("Выбор типа встречи")
    public void choiceType() {
        try {
            // клик по селекту, чтобы открыть dropdown
            BasePage.tapToEntity(driver, TYPE_SELECT, 5);
            // ожидание появления dropdown и выбор варианта
            BasePage.tapToEntity(driver, MEETING, 5);
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось выбрать тип встречи", e);
        }
    }

    @Step("Выбор категории встречи")
    public void choiceCategory() {
        try {
            BasePage.tapToEntity(driver, CATEGORY, 5);
            BasePage.tapToEntity(driver, ONLINE_MEETING, 5);
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось выбрать категорию встречи", e);
        }
        BasePage.scrollToButton(driver, TYPE_SELECT);
    }

    @Step("Выбор даты встречи")
    public void choiceDateDay() {
        try {
            Date.choiceCurrentDate(driver, DATE_DAY, DATE_DAY_SLOT);
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось выбрать поле 'Дата встречи'", e);
        }
        BasePage.scrollToButton(driver, TYPE_SELECT);
    }

    @Step("Выбор временного слота для встречи")
    public void choiceDateTime() {
        BasePage.scrollToButton(driver, TYPE_SELECT);
        try {
            // проверка, что поле НЕ disabled
            WebElement timeRangeField = driver.findElement(DATE_TIME);
            boolean isDisabled = timeRangeField.getAttribute("disabled") != null;

            // если не disabled, то происходит тап
            if (!isDisabled) {
                timeRangeField.click();
                BasePage.tapToEntity(driver, DATE_TIME_SLOT, 5);
            } else {
                System.out.println("Поле disabled, клик невозможен.");
            }
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось выбрать временной слот", e);
        }
    }

    @Step("Заполнение поля url онлайн встречи")
    public void setTextOnlineUrl() {
        try {
            BasePage.tapToEntity(driver, ONLINE_URL_FIELD, 5);
            driver.findElement(ONLINE_URL_FIELD).sendKeys(Constants.ONLINE_URL);
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось ввести url встречи", e);
        }
    }

    @Step("Заполнение поля 'С кем'")
    public void setRelationWith() {
        try {
            BasePage.tapToEntity(driver, RELATION_WITH, 5);
            driver.findElement(RELATION_WITH).sendKeys(INTEREST);
            BasePage.tapToEntity(driver, INTEREST_MEETING, 5);
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось заполнить поле 'С кем'", e);
        }
    }

    @Step("Выбор кнопки 'Создать дело' на странице создания дела")
    public void tapToButtonCreateMeeting() {
        try {
            BasePage.tapToEntity(driver, CREATE_MEETING_BUTTON, 5);
        } catch (TimeoutException e) {
            throw new RuntimeException("Не удалось выбрать кнопку 'Создать дело' на странице создания дела", e);
        }
    }

    @Step("Выбор кнопки 'Создать дело' на странице создания дела")
    public boolean checkButtonsPage() {
        return EntityCard.buttonIsVisible(driver, ArraysEntities.meetingButton);
    }

    @Step("Достаём текст названия дела")
    public String getNameMeeting() {
        return BasePage.getTextElement(driver, MEETING_NAME, 5);
    }

    @Step("Достаём id дела в таблице")
    public String getIdMeetingOnTable() {
        return BasePage.getTextElement(driver, ID_MEETING_ON_TABLE, 5);
    }
}
