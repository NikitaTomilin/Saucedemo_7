package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import user.User;
import user.UserFactory;

import java.util.stream.Stream;

import static enums.PageTitle.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    static Stream incorrectData() {
        User standardUser = UserFactory.withStandardPermission();
        return Stream.of(
                Arguments.of(
                        UserFactory.withLockedOutPermission(),
                        "Epic sadface: Sorry, this user has been locked out."
                ),
                Arguments.of(
                        new User("", standardUser.getPassword()),
                        "Epic sadface: Username is required"
                ),
                Arguments.of(
                        new User(standardUser.getEmail(), ""),
                        "Epic sadface: Password is required"
                ),
                Arguments.of(
                        new User("", ""),
                        "Epic sadface: Username is required"
                ),

                Arguments.of(
                        new User(standardUser.getEmail(), "qwerty123"),
                        "Epic sadface: Username and password do not match any user in this service"
                )
        );
    }

    @ParameterizedTest
    @MethodSource("incorrectData")
    public void incorrectLogin(User user, String expectedMessage) {
        loginPage.open();
        loginPage.login(user);

        assertEquals(expectedMessage, loginPage.errorText());
    }

    @Test
    public void correctLogin() {
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());
        assertEquals(productsPage.currentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.currentUrl().contains("inventory.html"));
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(), "Заголовок страницы не соответствует");
    }
}
