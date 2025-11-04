package Pages;

import Consts.Consts;
import Locators.MainPageLocators;

public class MainPage extends BasePage {

    public void navigateToBasePage() {
        webDriver.get(Consts.MAIN_URL);
    }

    public AboutPage navigateToAboutUsPage() {
        clickElementByXpath(MainPageLocators.MAIN_PAGE_ABOUT_US_BUTTON);
        return new AboutPage();
    }

    public JobPage navigateToFindJobPage() {
        clickElementByXpath(MainPageLocators.MAIN_PAGE_FIND_JOBS_BUTTON);
        return new JobPage();
    }

    public boolean isPageHeaderVisible() {
        return elementExistsByXpath(MainPageLocators.MAIN_PAGE_LOGO_IMAGE);
    }

    public boolean isMakeItFreshBannerVisible() {
        return elementExistsByXpath(MainPageLocators.MAIN_PAGE_MAKE_IT_FRESH_BANNER);
    }

    public boolean isMeasureBannerVisible() {
        return elementExistsByXpath(MainPageLocators.MAIN_PAGE_MEASURE_BANNER);
    }

    public boolean isBrewBannerVisible() {
        return elementExistsByXpath(MainPageLocators.MAIN_PAGE_BREW_BANNER);
    }

    public boolean isEnjoyVisible() {
        return elementExistsByXpath(MainPageLocators.MAIN_PAGE_ENJOY_BANNER);
    }


}
