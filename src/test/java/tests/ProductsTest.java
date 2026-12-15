package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import user.UserFactory;

import java.time.Duration;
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
        loginPage.login(UserFactory.withStandardUser());
    }

    @Feature("Корзина")
    @Epic("SauceDemo")
    @Story("Отображение счетчика корзины")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Tomilin Nikita")
    @Description("Проверка увеличения счетчика корзины после добавления товаров")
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

    @Feature("Корзина")
    @Epic("SauceDemo")
    @Story("Отображение добавленных товаров")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Tomilin Nikita")
    @Description("Проверка наличия выбранных товаров на странице корзины")
    @DisplayName("Проверка наличия товаров в корзине")
    @Test
    public void checkCartPage() {

        for (String goods : goodsList) {
            productsPage.clickBtnAddToCart(goods);
        }

        productsPage.clickShoppingCart();

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.urlContains("cart.html"));

        assertEquals(goodsList, cartPage.getProductsNames());
    }
}
