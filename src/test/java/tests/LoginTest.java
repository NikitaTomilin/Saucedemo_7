package tests;

import io.qameta.allure.*;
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

    static Stream<Arguments> incorrectData() {
        User standardUser = UserFactory.withStandardUser();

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

    @Feature("Авторизация")
    @Epic("SauceDemo")
    @Story("Неуспешная авторизация")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Tomilin Nikita")
    @Description("Проверка отображения соответствующих ошибок при вводе некорректных учетных данных")
    @ParameterizedTest
    @MethodSource("incorrectData")
    public void incorrectLogin(User user, String expectedMessage) {
        loginPage.open();
        loginPage.login(user);

        assertEquals(expectedMessage, loginPage.errorText());
    }

    @Feature("Авторизация")
    @Epic("SauceDemo")
    @Story("Успешная авторизация")
    @Severity(SeverityLevel.BLOCKER)
    @Owner("Tomilin Nikita")
    @Description("Проверка успешного входа пользователя и перехода на страницу товаров")
    @Test
    public void correctLogin() {
        loginPage.open();
        loginPage.login(UserFactory.withStandardUser());

        assertEquals(
                productsPage.currentUrl(),
                "https://www.saucedemo.com/inventory.html"
        );
        assertTrue(productsPage.currentUrl().contains("inventory.html"));
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(
                PRODUCTS.getDisplayName(),
                productsPage.getTitleText(),
                "Заголовок страницыыфва не соответствует"
        );
    }
}
