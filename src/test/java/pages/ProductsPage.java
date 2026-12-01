package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By btnAddToCart = By.cssSelector(".btn.btn_primary.btn_small.btn_inventory");
    private final By shoppingCartBadge = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));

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

    public void checkTextAddToCart() {
        String textBtnAddToCart = driver.findElement(btnAddToCart).getText();
        assertEquals(textBtnAddToCart, "Add to cart");
        driver.findElement(btnAddToCart).click();
    }

    public boolean visibleCartCounter() {
        return driver.findElement(shoppingCartBadge).isDisplayed();
    }

    public String getTextCartCounter() {
        return driver.findElement(shoppingCartBadge).getText();
    }
}
