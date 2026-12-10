package tests;

import org.junit.jupiter.api.*;
import pages.CartPage;
import user.UserFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pages.BasePage.DASHBOARD_URL;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductsTest extends BaseTest {
    List<String> goodsList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light");

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(UserFactory.withAdminPermission());

    }

    @DisplayName("Проверка счетчика корзины")
    @Test
    public void checkCartCounter() {
        assertEquals(DASHBOARD_URL, driver.getCurrentUrl());
        for (String goods : goodsList) {
            productsPage.clickBtnAddToCart(goods);
        }
        assertTrue(productsPage.visibleCartCounter());
        assertEquals(2, productsPage.getTextCartCounter());
    }

    @DisplayName("Проверка наличия товаров в корзине")
    @Test
    public void checkCartPage() throws InterruptedException {
        for (String goods : goodsList) {
            productsPage.clickBtnAddToCart(goods);
        }
        productsPage.clickShoppingCart();
        Thread.sleep(3000);
        assertEquals(goodsList, cartPage.getProductsNames());
    }
}
