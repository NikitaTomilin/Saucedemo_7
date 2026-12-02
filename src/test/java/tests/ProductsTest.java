package tests;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.BasePage.DASHBOARD_URL;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {
    @Order(2)
    @DisplayName("Проверка входа в систему")
    @Test
    public void loginStandardUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");
    }

    @Order(1)
    @DisplayName("Проверка счетчика корзины")
    @Test
    public void checkCartCounter() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertEquals(DASHBOARD_URL, driver.getCurrentUrl());
        productsPage.clickTextAddToCart();
        productsPage.clickTextAddToCart();
        assertTrue(productsPage.visibleCartCounter());
        assertEquals(productsPage.getTextCartCounter(), "2");
    }
}
