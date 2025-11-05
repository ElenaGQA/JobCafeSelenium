import Pages.AboutPage;
import Pages.MainPage;
import Utils.SharedDriver;
import Utils.UseCaseBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class AboutPageTest extends UseCaseBase {

    private AboutPage aboutPage;
    private MainPage mainPage;

    @BeforeEach
    public void setup() {
        WebDriver webDriver = SharedDriver.webDriver;

        mainPage = new MainPage();
        mainPage.setWebDriver(webDriver);

        mainPage.navigateToBasePage();
        aboutPage = mainPage.navigateToAboutUsPage();
        aboutPage.setWebDriver(webDriver);
    }


    @Test
    public void isPageHeaderVisible() {
        assert aboutPage.isPageHeaderVisible();
    }
}

