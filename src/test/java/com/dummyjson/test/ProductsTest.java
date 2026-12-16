package com.dummyjson.test;

import com.dummyjson.BaseTest;
import com.dummyjson.objects.request.ProductsRequest;
import com.dummyjson.objects.response.ProductsListResponse;
import com.dummyjson.objects.response.ProductsResponse;
import com.dummyjson.services.AuthService;
import com.dummyjson.utils.ProductFactory;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.*;

public class ProductsTest extends BaseTest {

    @DataProvider(name = "productIds")
    public Object[][] productIds() {
        return new Object[][]{
                {1},
                {11},
                {30}
        };
    }

    @Test(dataProvider = "productIds", groups = {"smoke", "regression"})
    public void productById(int id) {

        Response response = productsService.productById(id);

        response.then().statusCode(SC_OK);


        ProductsResponse product = response.as(ProductsResponse.class);
        assertTrue(product.getId() != null && product.getId().equals(id) &&
                        product.getPrice() != null && product.getPrice() > 0 &&
                        product.getTitle() != null && !product.getTitle().isEmpty(),
                "Returned ID should match requested ID, price should be greater than 0, and title should not be empty.");

    }
    @Test(groups = {"smoke", "regression"})
    public void listProductsWithAuthorization() {

        Response response = productsService.listProducts(AuthService.getToken());

        response.then().statusCode(SC_OK);

        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertFalse(productsList.getProducts().isEmpty(), "Users list should not be empty");
        assertValidProductsList(response);
        }

    @Test(groups = {"smoke", "regression"})
    public void addProduct() {

        ProductsRequest payload = ProductFactory.validProduct();

        Response response = productsService.addProduct(payload);

        response.then().statusCode(SC_CREATED);
        ProductsResponse product = response.as(ProductsResponse.class);
        assertNotNull(product.getId(), "Returned ID should not be null");
        assertTrue(product.getId() > 0, "Returned ID should be greater than 0");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(product.getTitle(), payload.getTitle(), "Title mismatch");
        softAssert.assertEquals(product.getPrice(), payload.getPrice(), "Price mismatch");
        softAssert.assertEquals(product.getDiscountPercentage(), payload.getDiscountPercentage(), "Discount percentage mismatch");
        softAssert.assertEquals(product.getStock(), payload.getStock(), "Stock mismatch");
        softAssert.assertEquals(product.getRating(), payload.getRating(), "Rating mismatch");
        softAssert.assertEquals(product.getThumbnail(), payload.getThumbnail(), "Thumbnail mismatch");
        softAssert.assertEquals(product.getDescription(), payload.getDescription(), "Description mismatch");
        softAssert.assertEquals(product.getBrand(), payload.getBrand(), "Brand mismatch");
        softAssert.assertEquals(product.getCategory(), payload.getCategory(), "Category mismatch");
        softAssert.assertAll();
    }

    @Test(groups = {"smoke", "regression"})
    public void listProducts(){

        Response response = productsService.listProducts();
        response.then().statusCode(SC_OK);

        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertFalse(productsList.getProducts().isEmpty());
        assertValidProductsList(response);
    }

    private void assertValidProductsList(Response response) {
        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertFalse(productsList.getProducts().isEmpty(), "Products list should not be empty");
        assertTrue(productsList.getProducts().stream().allMatch(product ->
                product.getId() != null && product.getId() > 0 &&
                        product.getPrice() != null && product.getPrice() > 0 &&
                        product.getTitle() != null && !product.getTitle().isEmpty()
        ), "All products should have an ID, price and title");
    }

}