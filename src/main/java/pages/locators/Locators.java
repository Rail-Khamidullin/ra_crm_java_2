package pages.locators;

import org.openqa.selenium.By;

public class Locators {

    // локатор универсальной таблицы
    public static By UNIVERSAL_TABLE = By.xpath(".//table[@class = 'table-pQ5hnL table-sticky-header-ITpuV0']");

    // локатор заголовка сущности
    public static By headerEntity(String nameHeader) {
        return By.xpath(".//span[text()='" + nameHeader + "']");
    }

    // локатор названия блока в выбранной сущности
    public static By tabName(String nameTab) {
        return By.xpath(".//div[text()='" + nameTab + "']");
    }

    // локатор названия сущности слева в столбце
    public static By nameEntity(String name) {
        return By.xpath(".//a[text() = '" + name + "']");
    }

    // локатор кнопки действия в сущности
    public static By actionButton(String name) {
        return By.xpath(".//span[text()='" + name + "']");
    }

    // локатор для выбора блока в сущности
    public static By openSubmenu(String name) {
        return By.xpath(".//span[text()='" + name + "']");
    }

    public static final By error = By.xpath("//*[@class='ant-message-custom-content ant-message-error']");
}
