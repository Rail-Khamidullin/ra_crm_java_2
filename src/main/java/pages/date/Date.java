package pages.date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.supportPages.BasePage;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Date {

    // выбор даты встречи
    public static void choiceCurrentDate(WebDriver driver, By datePickerLocator, By dateSlot) {
        // клик по полю, чтобы открыть календарь
        BasePage.tapToEntity(driver, datePickerLocator, 5);
        // ожидание появления нужной даты и клик
        WebElement dateCell = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(dateSlot));
        // скрол и клик через JS (на случай перекрытия)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", dateCell);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dateCell);
    }

    // передаём текущую дату
    public static String currentDate() {
        // получение текущей даты
        LocalDate currentDate = LocalDate.now();
        System.out.println("Текущая дата: " + currentDate);
        // форматирование даты
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formatterDate = currentDate.format(formatter);
        return formatterDate;
    }
}
