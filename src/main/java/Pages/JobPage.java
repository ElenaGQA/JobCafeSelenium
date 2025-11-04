package Pages;

import Locators.JobPageLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class JobPage extends BasePage {

    public void clickSearchButton() {
        clickElementByXpath(JobPageLocators.SEARCH_BUTTON);

        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.xpath(JobPageLocators.JOB_CARD)),
                ExpectedConditions.presenceOfElementLocated(By.xpath(JobPageLocators.NO_RESULTS_FOUND_MESSAGE))));
    }

    public void clickResetButton() {
        clickElementByXpath(JobPageLocators.RESET_BUTTON);
    }

    public String getInputValue(String xpath) {
        WebElement element = webDriver.findElement(By.xpath(xpath));
        return element.getAttribute("value");
    }

    public void typeCity(String city) {
        sendTextToElementByXpath(JobPageLocators.LOCATION_INPUT, city);
    }

    public void typeJobTitle(String jobTitle) {
        sendTextToElementByXpath(JobPageLocators.POSITION_INPUT, jobTitle);
    }

    public void typeCompanyName(String companyName) {
        sendTextToElementByXpath(JobPageLocators.COMPANY_INPUT, companyName);
    }

    public boolean verifySearchResultsContain(String... searchData) {
        try {
            if (elementExistsByXpath(JobPageLocators.NO_RESULTS_FOUND_MESSAGE)) {
                return false;
            }

            List<WebElement> jobCards = webDriver.findElements(By.xpath(JobPageLocators.JOB_CARD));
            if (jobCards.isEmpty()) {
                return false;
            }

            for (WebElement jobCard : jobCards) {
                String cardText = jobCard.getAttribute("textContent").trim().toLowerCase();
                if (cardText.isEmpty()) {
                    cardText = jobCard.getText().trim().toLowerCase();
                }

                for (String searchTerm : searchData) {
                    String normalizedSearchTerm = searchTerm.toLowerCase().trim();
                    if (!cardText.contains(normalizedSearchTerm)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyNoResultsFound() {
        return elementExistsByXpath(JobPageLocators.NO_RESULTS_FOUND_MESSAGE) &&
                elementExistsByXpath(JobPageLocators.TRY_DIFFERENT_SEARCH_CRITERIA_MESSAGE);
    }

    public boolean verifyAllInputsAreEmpty() {
        String locationValue = getInputValue(JobPageLocators.LOCATION_INPUT);
        String positionValue = getInputValue(JobPageLocators.POSITION_INPUT);
        String companyValue = getInputValue(JobPageLocators.COMPANY_INPUT);

        return locationValue.isEmpty() &&
                positionValue.isEmpty() &&
                companyValue.isEmpty();
    }

}
