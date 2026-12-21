package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class verifyProductDetail extends BaseTest {

    @DataProvider(name = "productIndexes")
    public Object[][] productIndexes() {

        return new Object[][]{
                {0},
                {1},
                {2}
        };
    }



    @Test(dataProvider = "productIndexes")
    public void verifyProductDetails(int index) {

        ProductsPage products = new ProductsPage(driver);

        products.openProducts();

        Assert.assertTrue(
                products.isAllProductsDisplayed()
        );

        Assert.assertTrue(
                products.areProductsVisible()
        );

        products.clickViewProduct(index);

        ProductDetailsPage details =
                new ProductDetailsPage(driver);

        Assert.assertTrue(
                details.isProductDetailsDisplayed(),
                "Product details are not displayed!"
        );
    }
}

