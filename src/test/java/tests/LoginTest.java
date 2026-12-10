package tests;

import enums.TitleNaming;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import utils.PropertyReader;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withAdminPermission;

public class LoginTest extends BaseTest {
    @ParameterizedTest(name = "user {0}, pass {1}")
    @CsvSource({
            "saucedemo.wrongUser,saucedemo.wrongPassword,WRONG_CREDENTIALS",
            "saucedemo.wrongUser,saucedemo.password,WRONG_CREDENTIALS",
            "saucedemo.user,saucedemo.emptyPassword,EMPTY_PASSWORD",
            "saucedemo.emptyLogin,saucedemo.emptyPassword,EMPTY_USERNAME"
    })
    public void loginUserAndPass(String usernameProperty, String passwordProperty, TitleNaming expectedError) {

        loginPage.open();
        loginPage.login(
                PropertyReader.getProperty(usernameProperty),
                PropertyReader.getProperty(passwordProperty)
        );

        assertTrue(loginPage.errorIsVisible());
        assertEquals(loginPage.errorText(), expectedError.getMessage());
    }

    @Test
    public void correctLogin() throws InterruptedException {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertEquals(productsPage.currentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.currentUrl().contains("inventory.html"));
        Thread.sleep(4000);
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(), "Заголовок страницы не соответствует");
    }
}
