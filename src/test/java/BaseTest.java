

import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;
import org.openqa.selenium.WebDriver;
import pages.AuthPage;

public class BaseTest {

    public void authCRM(WebDriver driver) {
        // указание URI для браузера
        driver.get(InitialData.AUTH_PAGE_URL);

        // авторизация в СРМ системе
        AuthPage authPage = new AuthPage(driver);
        authPage.authentication(InitialData.REGISTRATION_EMAIL, InitialData.REGISTRATION_PASSWORD);
        System.out.println("0 - авторизация");
    }

    // отказ от сертификата и укзаание URI для всех REST запросов
    public void setUp() {
        try {
            WebDriverManager.chromedriver().setup();

            RestAssured.config = RestAssured.config()
                    .sslConfig(io.restassured.config.SSLConfig.sslConfig().relaxedHTTPSValidation());
            RestAssured.baseURI = InitialData.AUTH_PAGE_URL;
        } catch (Exception e) {
            System.err.println("!!! FAILED TO INIT DRIVER !!!");
            e.printStackTrace(); // Эта строка ОЧЕНЬ важна!
            throw new RuntimeException("Driver initialization failed", e);
        }
    }
}
