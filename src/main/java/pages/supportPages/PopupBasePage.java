package pages.supportPages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PopupBasePage {

    // всплывающее окно с ошибкой доступа до сервера
    public static void serverError(WebDriver driver, By locator, int timeSearchError, int timeWaitHidingError) {

        try {
            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(timeSearchError))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));

            if (element.isDisplayed()) {
                new WebDriverWait(driver, Duration.ofSeconds(timeWaitHidingError))
                        .until(ExpectedConditions.invisibilityOfElementLocated(locator));
            }
        } catch (TimeoutException e) {
            System.out.println("Элемент не появился в течение " + timeSearchError + " секунд");
        }
        System.out.println("5 - Завершение обработки ошибки");
    }
}
