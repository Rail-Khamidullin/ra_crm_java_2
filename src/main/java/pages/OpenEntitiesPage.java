package pages;

import constants.ArraysEntities;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.locators.Locators;
import pages.supportPages.BasePage;
import pages.supportPages.EntityAndDescription;
import java.util.Arrays;
import static pages.locators.Locators.UNIVERSAL_TABLE;
import static pages.supportPages.BasePage.returnHeaderTab;
import static pages.supportPages.BasePage.scrollToButton;

public class OpenEntitiesPage {

    private final WebDriver driver;

    public OpenEntitiesPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Выбор сущности в столбце слева {nameEntity}")
    public void tapToEntity(String nameEntity) {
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

    @Step("Проверка отображение кнопки действия в выбранной сущности")
    public String getActionButtonText(String actionButton) {
        if (!actionButton.isBlank()) {
            By ACTION_BUTTON = Locators.actionButton(actionButton);
            return BasePage.getTextElement(driver, ACTION_BUTTON, 5);
        }
        return actionButton;
    }

    @Step("Проверка отображения универсальной таблицы")
    public Boolean tableIsDisplayed(boolean visible) {
        if (Boolean.TRUE.equals(visible)) {
            return BasePage.elementIsDisplayed(driver, UNIVERSAL_TABLE, 5);
        }
        return false;
    }

    @Step("Проверка название хедера в сущности")
    public String getHeaderNameText(String header) {
        System.out.println("Проверяем header: " + header);

        // проверяем текущую вкладку
        if (header.trim().equalsIgnoreCase(EntityAndDescription.SETTLEMENTS.getHeader())) {          // заселение
            System.out.println(returnHeaderTab(header, driver, ArraysEntities.tabsSettlements));
            return returnHeaderTab(header, driver, ArraysEntities.tabsSettlements);
        } else if (header.trim().equalsIgnoreCase(EntityAndDescription.INFOMETRICS.getHeader())) {   // инфометрика
            System.out.println(returnHeaderTab(header, driver, ArraysEntities.tabsInfometrics));
            return returnHeaderTab(header, driver, ArraysEntities.tabsInfometrics);
        } else if (header.trim().equalsIgnoreCase(EntityAndDescription.IMPORT.getHeader())) {        // импорт
            System.out.println(returnHeaderTab(header, driver, ArraysEntities.tabsImport));
            return returnHeaderTab(header, driver, ArraysEntities.tabsImport);
        } else if (header.trim().equalsIgnoreCase(EntityAndDescription.CALENDAR.getHeader())) {      // календарь
            System.out.println(returnHeaderTab(header, driver, ArraysEntities.tabsCalendar));
            return returnHeaderTab(header, driver, ArraysEntities.tabsCalendar);
        } else if (header.trim().equalsIgnoreCase(EntityAndDescription.NOTIFICATIONS.getHeader())) {
            return returnHeaderTab(header, driver, ArraysEntities.tabsNotifications);
        }

        // если сущность не содержит блоки, то используем стандартную проверку
        try {
            return BasePage.getTextElement(driver, Locators.headerEntity(header), 5);
        } catch (Exception e) {
            return "Ошибка при получении заголовка: " + e.getMessage();
        }
    }

    @Step("Проверка открытия блоков в сущности, если они есть")
    public boolean checkOpenTabs(String nameEntity) {
        if (nameEntity.equals(EntityAndDescription.SETTLEMENTS.getNameEntity())) {          // заселение
            return BasePage.openTabs(driver, ArraysEntities.tabsSettlements, nameEntity,
                    EntityAndDescription.SETTLEMENTS.getNameEntity());
        } else if (nameEntity.equals(EntityAndDescription.INFOMETRICS.getNameEntity())) {   // инфометрика
            return BasePage.openTabs(driver, ArraysEntities.tabsInfometrics, nameEntity,
                    EntityAndDescription.INFOMETRICS.getNameEntity());
        } else if (nameEntity.equals(EntityAndDescription.IMPORT.getNameEntity())) {        // импорт
            return BasePage.openTabs(driver, ArraysEntities.tabsImport, nameEntity,
                    EntityAndDescription.IMPORT.getNameEntity());
        } else if (nameEntity.equals(EntityAndDescription.CALENDAR.getNameEntity())) {      // календарь
            return BasePage.openTabs(driver, ArraysEntities.tabsCalendar, nameEntity,
                    EntityAndDescription.CALENDAR.getNameEntity());
        } else if (nameEntity.equals(EntityAndDescription.NOTIFICATIONS.getNameEntity())) {      // календарь
            return BasePage.openTabs(driver, ArraysEntities.tabsNotifications, nameEntity,
                    EntityAndDescription.NOTIFICATIONS.getNameEntity());
        } else {
            return false;
        }
    }

    @Step("Проверка, что сущность выбрана")
    public String getColorTextEntity(String nameEntity) {
        By NAME_ENTITY = Locators.nameEntity(nameEntity);
        WebElement meetingElement = driver.findElement(NAME_ENTITY);
        return BasePage.getElementColorHex(meetingElement);
    }
}


