package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {
    @ParameterizedTest(name = "user {0}, pass {1}")
    @CsvSource({
            "1234,1234,'Epic sadface: Username and password do not match any user in this service'",
            "1234,secret_sauce,'Epic sadface: Username and password do not match any user in this service'",
            "standart_user,'','Epic sadface: Password is required',",
            "'','','Epic sadface: Username is required'"
    })

    public void loginUserAndPass(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.errorIsVisible());
        assertEquals(loginPage.errorText(), expectedError);
    }
}
