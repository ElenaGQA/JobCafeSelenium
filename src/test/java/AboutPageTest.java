import Pages.AboutPage;
import Pages.MainPage;
import Utils.SharedDriver;
import Utils.UseCaseBase;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AboutPageTest extends UseCaseBase {

    private WebDriver webDriver;
    private AboutPage aboutPage;
    private MainPage mainPage;

    @BeforeAll
    public static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    public void setup() {
        webDriver = new ChromeDriver();
        webDriver.manage().window().maximize();
        SharedDriver.webDriver = webDriver;

        mainPage = new MainPage();
        mainPage.setWebDriver(webDriver);

        mainPage.navigateToBasePage();
        aboutPage = mainPage.navigateToAboutUsPage();
    }

    @AfterEach
    public void tearDown() {
            webDriver.quit();
    }

    @Test
    public void isPageHeaderVisible() {
        assert aboutPage.isPageHeaderVisible();
    }
}

