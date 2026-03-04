package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);
    }

    /**
      TC04 - Verify Inventory Page Elements After Login
     */
    @Test(description = "TC04 - Verify inventory page title is 'Swag Labs'")
    public void verifyPageTitle() {
        Assert.assertEquals(inventoryPage.getPageTitle(), "Swag Labs",
                "Page title should be 'Swag Labs'");
    }

    @Test(description = "TC05 - Verify cart icon is displayed on inventory page")
    public void verifyCartIconDisplayed() {
        Assert.assertTrue(inventoryPage.isCartIconDisplayed(),
                "Cart icon should be visible on the inventory page");
    }

    @Test(description = "TC06 - Verify 6 products are displayed on the inventory page")
    public void verifyProductCount() {
        Assert.assertEquals(inventoryPage.getProductCount(), 6,
                "Inventory page should display exactly 6 products");
    }

    /**
      TC07 - Verify Social Links
      Steps: Click each social icon → verify the opened URL
     */
    @Test(description = "TC07 - Verify LinkedIn social link opens correct URL")
    public void verifyLinkedInLink() {
        String url = inventoryPage.clickLinkedinAndGetUrl();
        Assert.assertTrue(url.contains("linkedin"),
                "LinkedIn icon should open a URL containing 'linkedin'");
    }

    @Test(description = "TC08 - Verify Facebook social link opens correct URL")
    public void verifyFacebookLink() {
        String url = inventoryPage.clickFacebookAndGetUrl();
        Assert.assertTrue(url.contains("facebook"),
                "Facebook icon should open a URL containing 'facebook'");
    }

    @Test(description = "TC09 - Verify Twitter/X social link opens correct URL")
    public void verifyTwitterLink() {
        String url = inventoryPage.clickTwitterAndGetUrl();
        Assert.assertTrue(url.contains("x.com"),
                "Twitter icon should open a URL containing 'x.com'");
    }
}
