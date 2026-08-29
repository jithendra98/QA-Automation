package com.ecommerce.qa.apiTests;

import com.ecommerce.qa.api.ApiClient;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * API test class for Product-related endpoints on AutomationExercise API.
 * Validates status codes, response bodies, headers, and response times.
 *
 * Note: AutomationExercise may occasionally serve Cloudflare challenge pages.
 * Tests detect this and skip gracefully rather than producing false failures.
 */
public class ProductApiTests {

    private static final Logger logger = LoggerFactory.getLogger(ProductApiTests.class);
    private ApiClient apiClient;
    private boolean apiAvailable = true;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        apiClient = new ApiClient();
        // Pre-check if API is accessible (not blocked by Cloudflare)
        try {
            Response check = apiClient.get("/productsList");
            String body = check.getBody().asString();
            if (body.contains("Please wait") || body.contains("Cloudflare") || body.contains("challenge")) {
                logger.warn("AutomationExercise API is behind Cloudflare challenge. API tests will be skipped.");
                apiAvailable = false;
            }
        } catch (Exception e) {
            logger.warn("AutomationExercise API is not reachable: {}", e.getMessage());
            apiAvailable = false;
        }
    }

    private void checkApiAvailability() {
        if (!apiAvailable) {
            throw new SkipException("AutomationExercise API is behind Cloudflare challenge - test skipped");
        }
    }

    @Test(groups = {"api", "smoke"}, priority = 1,
            description = "API: GET all products list - verify 200 status and product data")
    public void testGetAllProducts() {
        checkApiAvailability();
        Response response = apiClient.get("/productsList");

        Assert.assertEquals(response.getStatusCode(), 200,
                "Status code should be 200");

        String body = response.getBody().asString();
        Assert.assertTrue(body.contains("products"),
                "Response should contain 'products' key");

        Assert.assertTrue(response.getTime() < 5000,
                "Response time should be under 5 seconds. Actual: " + response.getTime() + "ms");

        logger.info("GET /productsList - Products returned successfully");
    }

    @Test(groups = {"api", "negative"}, priority = 2,
            description = "API: POST to products list - verify 405 method not supported")
    public void testPostToProductsList() {
        checkApiAvailability();
        Response response = apiClient.post("/productsList");

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("This request method is not supported") || response.getStatusCode() == 405,
                "Should indicate POST method is not supported. Body: " + body.substring(0, Math.min(200, body.length())));

        logger.info("POST /productsList - Correctly rejected");
    }

    @Test(groups = {"api", "regression"}, priority = 3,
            description = "API: GET all brands list - verify brands data")
    public void testGetAllBrands() {
        checkApiAvailability();
        Response response = apiClient.get("/brandsList");

        Assert.assertEquals(response.getStatusCode(), 200,
                "Status code should be 200");

        String body = response.getBody().asString();
        Assert.assertTrue(body.contains("brands"),
                "Response should contain 'brands' key");

        String contentType = response.getContentType();
        Assert.assertNotNull(contentType, "Content-Type header should be present");

        logger.info("GET /brandsList - Brands returned successfully");
    }

    @Test(groups = {"api", "negative"}, priority = 4,
            description = "API: PUT to brands list - verify 405 method not supported")
    public void testPutToBrandsList() {
        checkApiAvailability();
        Response response = apiClient.put("/brandsList");

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("This request method is not supported") || response.getStatusCode() == 405,
                "Should indicate PUT method is not supported");

        logger.info("PUT /brandsList - Correctly rejected");
    }

    @Test(groups = {"api", "regression"}, priority = 5,
            description = "API: POST search product - verify search returns results")
    public void testSearchProduct() {
        checkApiAvailability();
        Map<String, String> params = new HashMap<>();
        params.put("search_product", "top");

        Response response = apiClient.post("/searchProduct", params);

        Assert.assertEquals(response.getStatusCode(), 200,
                "Status code should be 200");

        String body = response.getBody().asString();
        Assert.assertTrue(body.contains("products"),
                "Response should contain searched products");

        logger.info("POST /searchProduct - Search returned results");
    }

    @Test(groups = {"api", "negative"}, priority = 6,
            description = "API: POST search without parameter - verify 400 bad request")
    public void testSearchWithoutParameter() {
        checkApiAvailability();
        Response response = apiClient.post("/searchProduct");

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("search_product parameter is missing") || response.getStatusCode() == 400,
                "Should indicate missing search_product parameter");

        logger.info("POST /searchProduct without param - Correctly returned error");
    }

    @Test(groups = {"api", "regression"}, priority = 7,
            description = "API: Verify response time for products endpoint is acceptable")
    public void testProductsResponseTime() {
        checkApiAvailability();
        Response response = apiClient.get("/productsList");

        long responseTime = response.getTime();
        logger.info("Products endpoint response time: {}ms", responseTime);

        Assert.assertTrue(responseTime < 10000,
                "Response time should be under 10 seconds. Actual: " + responseTime + "ms");
    }
}
