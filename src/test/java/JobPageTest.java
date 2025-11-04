import Pages.JobPage;
import Pages.MainPage;
import Utils.SharedDriver;
import Utils.UseCaseBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.openqa.selenium.WebDriver;

public class JobPageTest extends UseCaseBase {

    private JobPage jobPage;
    private MainPage mainPage;

    @BeforeEach
    public void setup() {
        WebDriver webDriver = SharedDriver.webDriver;
        
        mainPage = new MainPage();
        mainPage.setWebDriver(webDriver);

        mainPage.navigateToBasePage();
        jobPage = mainPage.navigateToFindJobPage();
        jobPage.setWebDriver(webDriver);
    }

    @ParameterizedTest
    @CsvSource({
            "Toronto",
            "Tel Aviv",
            "Chicago",
            "New York"
    })
    public void verifySearchForLocationFilter(String cityName) {
        jobPage.typeCity(cityName);
        jobPage.clickSearchButton();
        assertTrue(jobPage.verifySearchResultsContain(cityName));
    }

    @ParameterizedTest
    @CsvSource({
            "QA",
            "Developer",
            "Project Manager"
    })
    public void verifySearchForPositionFilter(String positionName) {
        jobPage.typeJobTitle(positionName);
        jobPage.clickSearchButton();
        assertTrue(jobPage.verifySearchResultsContain(positionName));
    }

    @ParameterizedTest
    @CsvSource({
            "Apple",
            "Facebook",
            "Google"
    })
    public void verifySearchForCompanyFilter(String companyName) {
        jobPage.typeCompanyName(companyName);
        jobPage.clickSearchButton();
        assertTrue(jobPage.verifySearchResultsContain(companyName));
    }

    @Test
    public void verifySearchForManagerPositionsInGoogleUSA() {
        jobPage.typeJobTitle("manager");
        jobPage.typeCompanyName("Google");
        jobPage.typeCity("USA");
        jobPage.clickSearchButton();
        assertTrue(jobPage.verifySearchResultsContain("manager", "USA", "Google"));
    }

    @Test
    public void verifyNoResultsFoundForInvalidPosition() {
        jobPage.typeJobTitle("abracadabra");
        jobPage.clickSearchButton();
        assertTrue(jobPage.verifyNoResultsFound());
    }

    @Test
    public void verifyResetButtonClearsAllInputs() {
        jobPage.typeCity("Toronto");
        jobPage.typeJobTitle("QA Engineer");
        jobPage.typeCompanyName("Google");
        jobPage.clickResetButton();
        assertTrue(jobPage.verifyAllInputsAreEmpty());
    }

}
