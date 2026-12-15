package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

import static pages.BasePage.DASHBOARD_URL;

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

    @Step("Авторизовываемся под кредами: {user.email}, {user.password}")
    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getEmail());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
    }

    public boolean errorIsVisible() {
        return driver.findElement(errorMessage).isDisplayed();
    }

    @Step("Открываем нужную страницу")
    public void open() {
        driver.get(DASHBOARD_URL);
    }

    public String errorText() {
        return driver.findElement(errorMessage).getText();
    }
}
