import Pages.MainPage;
import Utils.SharedDriver;
import Utils.UseCaseBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class MainPageTest extends UseCaseBase {

    private MainPage mainPage;

    @BeforeEach
    public void setup() {
        WebDriver webDriver = SharedDriver.webDriver;
        
        mainPage = new MainPage();
        mainPage.setWebDriver(webDriver);

        mainPage.navigateToBasePage();
    }

    @Test
    public void isPageHeaderVisible() {
        assert mainPage.isPageHeaderVisible();
    }

    @Test
    public void isServiceMenuVisible() {
        assert mainPage.isMakeItFreshBannerVisible();
        assert mainPage.isMeasureBannerVisible();
        assert mainPage.isBrewBannerVisible();
        assert mainPage.isEnjoyVisible();
    }
}

