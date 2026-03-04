package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends BaseTest {

    private InventoryPage inventoryPage;
    private CartPage cartPage;

    private static final String PRODUCT_1 = "Sauce Labs Backpack";
    private static final String PRODUCT_2 = "Sauce Labs Bolt T-Shirt";
    private static final String PRODUCT_3 = "Sauce Labs Onesie";

    @BeforeMethod
    public void loginFirst() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
    }

    /**
      TC10 - Verify Cart Is Empty
     */
    @Test(description = "TC10 - Verify cart is empty after login without adding items")
    public void verifyCartIsEmpty() {
        inventoryPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty when no items have been added");
    }

    /**
      TC11 - Add 3 Specific Products
     */
    @Test(description = "TC11 - Verify 3 specific products are added to the cart")
    public void verifyAddThreeProducts() {
        inventoryPage.addProductToCartByName(PRODUCT_1);
        inventoryPage.addProductToCartByName(PRODUCT_2);
        inventoryPage.addProductToCartByName(PRODUCT_3);

        inventoryPage.goToCart();

        Assert.assertTrue(cartPage.isItemInCart(PRODUCT_1),
                PRODUCT_1 + " should be in the cart");
        Assert.assertTrue(cartPage.isItemInCart(PRODUCT_2),
                PRODUCT_2 + " should be in the cart");
        Assert.assertTrue(cartPage.isItemInCart(PRODUCT_3),
                PRODUCT_3 + " should be in the cart");
        Assert.assertEquals(cartPage.getCartItemCount(), 3,
                "Cart should contain exactly 3 items");
    }

    /**
      TC12 - Remove One Product From Cart
     */
    @Test(description = "TC12 - Verify removing a product from cart updates inventory buttons")
    public void verifyRemoveProductFromCart() {

        inventoryPage.addProductToCartByName(PRODUCT_1);
        inventoryPage.addProductToCartByName(PRODUCT_2);
        inventoryPage.addProductToCartByName(PRODUCT_3);


        inventoryPage.goToCart();
        cartPage.removeItemByName(PRODUCT_2);


        cartPage.continueShopping();


        Assert.assertEquals(inventoryPage.getButtonTextByProductName(PRODUCT_2), "Add to cart",
                PRODUCT_2 + " button should show 'Add to cart' after removal");
        Assert.assertEquals(inventoryPage.getButtonTextByProductName(PRODUCT_1), "Remove",
                PRODUCT_1 + " button should still show 'Remove'");
        Assert.assertEquals(inventoryPage.getButtonTextByProductName(PRODUCT_3), "Remove",
                PRODUCT_3 + " button should still show 'Remove'");
    }
}
