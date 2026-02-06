package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    private WebDriver driver;

    // локатор кнопки с текстом "Создать дашборд"
    private static final By CREATE_DASHBOARD = By.xpath(".//span[text() = 'Создать дашборд']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Проверка отображение кнопки 'Создать дашборд'")
    public String getCreateDashboardText() {
        // ожидание 5 сек.
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(CREATE_DASHBOARD));
        return driver.findElement(CREATE_DASHBOARD).getText();
    }

}
