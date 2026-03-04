package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {

    private WebDriver driver;
    private By cartIcon      = By.cssSelector(".shopping_cart_link");
    private By productItems  = By.cssSelector(".inventory_item");
    private By productNames  = By.cssSelector(".inventory_item_name");
    private By cartBadge     = By.cssSelector(".shopping_cart_badge");
    private By burgerMenu    = By.id("react-burger-menu-btn");
    private By logoutLink    = By.id("logout_sidebar_link");
    private By linkedinIcon  = By.cssSelector(".social_linkedin");
    private By facebookIcon  = By.cssSelector(".social_facebook");
    private By twitterIcon   = By.cssSelector(".social_twitter");

    public InventoryPage(WebDriver driver) {

        this.driver = driver;
    }
    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(productItems).size();
    }

    public void addProductToCartByName(String productName) {
        List<WebElement> names = driver.findElements(productNames);
        for (WebElement name : names) {
            if (name.getText().equals(productName)) {
                WebElement item = name.findElement(By.xpath("./ancestor::div[@class='inventory_item']"));
                item.findElement(By.cssSelector(".btn_inventory")).click();
                return;
            }
        }
    }

    public String getButtonTextByProductName(String productName) {
        List<WebElement> names = driver.findElements(productNames);
        for (WebElement name : names) {
            if (name.getText().equals(productName)) {
                WebElement item = name.findElement(By.xpath("./ancestor::div[@class='inventory_item']"));
                return item.findElement(By.cssSelector(".btn_inventory")).getText();
            }
        }
        return "";
    }

    public int getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) return 0;
        return Integer.parseInt(badges.get(0).getText());
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

    public void logout() {
        driver.findElement(burgerMenu).click();
        driver.findElement(logoutLink).click();
    }

    public String clickLinkedinAndGetUrl() {
        driver.findElement(linkedinIcon).click();
        return switchToNewTabAndGetUrl();
    }

    public String clickFacebookAndGetUrl() {
        driver.findElement(facebookIcon).click();
        return switchToNewTabAndGetUrl();
    }

    public String clickTwitterAndGetUrl() {
        driver.findElement(twitterIcon).click();
        return switchToNewTabAndGetUrl();
    }

    private String switchToNewTabAndGetUrl() {
        String originalHandle = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        String url = driver.getCurrentUrl();
        driver.close();
        driver.switchTo().window(originalHandle);
        return url;
    }
}
