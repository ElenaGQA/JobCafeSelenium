package Pages;

import Locators.AboutPageLocators;

public class AboutPage extends BasePage {

    public boolean isPageHeaderVisible() {
        return elementExistsByXpath(AboutPageLocators.ABOUT_PAGE_LOGO);
    }
}
