package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    private WebDriver driver;

    // локатор сущности с текстом "Дашборды"
    private static final By DASHBOARDS = By.xpath(".//a[text() = 'Дашборды']");
    // локатор области выбора профиля (правый угол сверху)
    private static final By PROFILE = By.xpath("(.//div[@class = 'user-name-G1lUST']/div)[1]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Проверка, что имя профиля соответствует авторизованному пользователю")
    public String getNameProfile() {
        return driver.findElement(PROFILE).getText();
    }

    @Step("Проверка, что сущность 'Дашборды' выделена")
    public String getColorTextEntity() {
        String textColorRGBA = driver.findElement(DASHBOARDS).getCssValue("color");
        return convertRgbaToHex(textColorRGBA);
    }

    // конвертер цвета из Hex в rgba
    public String convertRgbaToHex(String rgba) {
        if (rgba.startsWith("rgba")) {
            String[] values = rgba.replace("rgba(", "").replace(")", "").split(",");
            int r = Integer.parseInt(values[0].trim());
            int g = Integer.parseInt(values[1].trim());
            int b = Integer.parseInt(values[2].trim());
            return String.format("#%02x%02x%02x", r, g, b);
        }
        return rgba;
    }
}
