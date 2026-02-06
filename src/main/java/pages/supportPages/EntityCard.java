package pages.supportPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntityCard {

    // метод, который проверяет наличие кнопок в карточке
    public static boolean buttonIsVisible(WebDriver driver, String[] array) {
        int quantityButtons = 0;
        try {
            for (int i = 0; array.length > i; i++) {
                By buttonLocator = By.xpath(".//span[text()='" + array[i] + "']");
                boolean status = BasePage.elementIsDisplayed(driver, buttonLocator, 5);
                if (Boolean.TRUE.equals(status)) {
                    quantityButtons++;
                }
                if (quantityButtons == array.length) {
                    return true;
                }
            }
        } catch (Exception e) {
            System.err.println("Кнопка из массива под номером '" + quantityButtons + "' не найдена или неактивна: " + e.getMessage());
        }
        return false;
    }
}
