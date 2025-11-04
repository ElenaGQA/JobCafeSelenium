package Locators;

public class JobPageLocators {

    public static final String SEARCH_BUTTON = "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'search')]";
    public static final String RESET_BUTTON = "//button[text()='reset']";

    public static final String LOCATION_INPUT = "//input[@name='location']";
    public static final String POSITION_INPUT = "//input[@name='position']";
    public static final String COMPANY_INPUT = "//input[@name='company']";

    public static final String NO_RESULTS_FOUND_MESSAGE = "//div[@class='error-indicator']//span[@class='boom']";
    public static final String TRY_DIFFERENT_SEARCH_CRITERIA_MESSAGE = "//div[@class='error-indicator']//span[contains(text(), 'Please try different search criteria')]";
    public static final String JOB_CARD = "//ul[@class='entry-meta']//li[@class='entry-content']";
    public static final String JOB_CARD_POSITION_FIELD = "//ul[@class='entry-meta']//li//h2[@class='post-item clearfix']";
    public static final String JOB_CARD_COMPANY_FIELD = "//ul[@class='entry-meta']//li//p/b";

}
