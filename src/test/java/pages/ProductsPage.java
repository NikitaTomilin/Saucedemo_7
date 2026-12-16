package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By shoppingCartBadge = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By shoppingCartLihk = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Добавляем товар в корзину")
    public void clickBtnAddToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
    }

    public boolean visibleCartCounter() {
        return driver.findElement(shoppingCartBadge).isDisplayed();
    }

    public int getTextCartCounter() {
        return Integer.parseInt(driver.findElement(shoppingCartBadge).getText());
    }

    public String checkCounterColor() {
        return driver.findElement(shoppingCartBadge).getCssValue("background-color");
    }

    public void clickShoppingCart() {
        driver.findElement(shoppingCartLihk).click();
    }
}
