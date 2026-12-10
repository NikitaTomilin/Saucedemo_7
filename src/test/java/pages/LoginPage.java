package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

/**
 * Страница авторизации
 */
public class LoginPage {
    private final By loginInput = By.cssSelector("[data-test='username']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By submitBtn = By.cssSelector("[data-test='login-button']");
    private final By errorMessage = By.cssSelector(".error-message-container");
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
    }

    public void login(String user, String password) {
        driver.findElement(loginInput).sendKeys(user);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitBtn).click();
    }


    public boolean errorIsVisible() {
        return driver.findElement(errorMessage).isDisplayed();
    }

    public void open() {
        driver.get("https://www.saucedemo.com");
    }

    public String errorText() {
        return driver.findElement(errorMessage).getText();
    }
}
