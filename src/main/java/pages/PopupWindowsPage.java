package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.supportPages.PopupBasePage;

public class PopupWindowsPage {

    private WebDriver driver;

    // локатор всплывающего окна с предупреждением о потере соединения
    private static final By SERVER_ERROR = By.xpath(".//p[text() = 'В настоящий момент соединение с сервером потеряно!']");

    public PopupWindowsPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ожидание скрытия окна предупреждения")
    public void waitHiddenErrorPopup() {
        PopupBasePage.serverError(driver, SERVER_ERROR, 5, 7);
    }
}
