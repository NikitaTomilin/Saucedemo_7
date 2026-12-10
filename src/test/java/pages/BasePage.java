package pages;

import org.openqa.selenium.WebDriver;
import utils.PropertyReader;

public abstract class BasePage {
    public static final String AUTHORIZATION_URL = PropertyReader.getProperty("saucedemo.url");
    public static final String DATA_TEST_PATTERN = "[data-test = '%s']";
    public static final String DASHBOARD_URL = "https://www.saucedemo.com/inventory.html";
    WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
}
