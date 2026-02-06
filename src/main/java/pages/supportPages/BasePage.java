package pages.supportPages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.locators.Locators;
import java.time.Duration;
import static constants.Constants.TAP_SELECTED_FLAG;

public class BasePage {

    // клик по кнопке после ожидания отображения
    public static void tapToEntity(WebDriver driver, By locator, int timeoutSeconds) {
        // ожидание timeoutSeconds сек.
        WebElement element = elementWait(driver, timeoutSeconds, locator);
        element.click();
    }

    // проверка отображения элементов
    public static Boolean elementIsDisplayed(WebDriver driver, By locator, int timeoutSeconds) {
        // ожидание timeoutSeconds сек.
        WebElement element = elementWait(driver, timeoutSeconds, locator);
        return element.isDisplayed();
    }

    // получение текста элемента с ожиданием
    public static String getTextElement(WebDriver driver, By locator, int timeoutSeconds) {
        // ожидание timeoutSeconds сек.
        WebElement element = elementWait(driver, timeoutSeconds, locator);
        return element.getText();
    }

    // возвращает заголовок выбранной сущности
    public static String returnHeaderTab(String header, WebDriver driver, String[] arrayTabs) {

        for (String tab : arrayTabs) {
            By currentTabLocator = Locators.tabName(tab);
            try {
                WebElement currentTab = BasePage.elementWait(driver, 5, currentTabLocator);
                if (Boolean.TRUE.equals(BasePage.tabSelected(currentTab, TAP_SELECTED_FLAG))) {
                    return header; // возвращаем заголовок, если вкладка активна
                }
            } catch (Exception e) {
                System.err.println("Вкладка '" + tab + "' не найдена или неактивна: " + e.getMessage());
            }
        }
        return "Текст заголовка не найден";
    }

    // проверяем открытие блоков в сущностях
    public static Boolean openTabs(WebDriver driver, String[] tabs, String nameEntity, String entity) {
        // если это сущность содержит блоки, то используем проверку открытия блоков
        if (nameEntity.equals(entity)) {
            try {
                for (int i = 0; i < tabs.length; i++) {
                    // проверяем текущую вкладку
                    By currentTabLocator = Locators.tabName(tabs[i]);
                    WebElement currentTab = elementWait(driver, 5, currentTabLocator);

                    // если вкладка активна, переключаемся на следующую
                    if (Boolean.TRUE.equals(tabSelected(currentTab, TAP_SELECTED_FLAG))) {
                        if (i < tabs.length - 1) {
                            By nextTabLocator = Locators.tabName(tabs[i + 1]);
                            tapToEntity(driver, nextTabLocator, 3);
                            System.out.println("Успешно переключено на вкладку: " + tabs[i + 1]);
                        }

                        // проверяем, достигли ли последней вкладки
                        if (i == tabs.length - 1) {
                            System.out.println(tabSelected(currentTab, TAP_SELECTED_FLAG));
                            return tabSelected(currentTab, TAP_SELECTED_FLAG);
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println("Критическая ошибка: " + e.getMessage());
            }
        }
        return false;
    }

    // ожидание отображения элемента на экране
    public static WebElement elementWait(WebDriver driver, int time, By locator) {
        WebElement elementWait = new WebDriverWait(driver, Duration.ofSeconds(time))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
        return elementWait;
    }

    // получение цвета выбранной кнопки с конвертацией
    public static String getElementColorHex(WebElement element) {
        String textColorRGBA = element.getCssValue("color");
        return convertRgbaToHex(textColorRGBA);
    }

    // конвертер цвета из Hex в rgba
    public static String convertRgbaToHex(String rgba) {
        if (rgba.startsWith("rgba")) {
            String[] values = rgba.replace("rgba(", "").replace(")", "").split(",");
            int r = Integer.parseInt(values[0].trim());
            int g = Integer.parseInt(values[1].trim());
            int b = Integer.parseInt(values[2].trim());
            return String.format("#%02x%02x%02x", r, g, b);
        }
        return rgba;
    }

    // проверка, что блок выбран (пристуствует нижнее подчёркивание выбранного значения)
    public static Boolean tabSelected(WebElement element, String selectName) {
        Boolean isSelected = Boolean.parseBoolean(element.getAttribute(selectName));
        return isSelected;
    }

    // скролл до необходимого элемента
    public static void scrollToButton(WebDriver driver, By entity) {
        WebElement element = driver.findElement(entity);
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
