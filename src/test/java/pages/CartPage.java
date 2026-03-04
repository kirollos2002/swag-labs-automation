package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {

    private WebDriver driver;
    private By cartItems         = By.cssSelector(".cart_item");
    private By cartItemNames     = By.cssSelector(".inventory_item_name");
    private By removeButtons     = By.cssSelector(".cart_button");
    private By continueShopBtn   = By.id("continue-shopping");
    private By checkoutBtn       = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public List<String> getCartItemNames() {
        return driver.findElements(cartItemNames)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    // Remove a specific item by name
    public void removeItemByName(String productName) {
        List<WebElement> names = driver.findElements(cartItemNames);
        for (WebElement name : names) {
            if (name.getText().equals(productName)) {
                WebElement cartItem = name.findElement(By.xpath("./ancestor::div[@class='cart_item']"));
                cartItem.findElement(By.cssSelector(".cart_button")).click();
                return;
            }
        }
    }

    public boolean isItemInCart(String productName) {
        return getCartItemNames().contains(productName);
    }

    public void continueShopping() {
        driver.findElement(continueShopBtn).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
