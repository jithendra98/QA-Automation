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
import java.util.UUID;

/**
 * API test class for User Account endpoints on AutomationExercise API.
 * Tests login verification, account creation, and method validation.
 *
 * Note: AutomationExercise may occasionally serve Cloudflare challenge pages.
 * Tests detect this and skip gracefully rather than producing false failures.
 */
public class UserApiTests {

    private static final Logger logger = LoggerFactory.getLogger(UserApiTests.class);
    private ApiClient apiClient;
    private boolean apiAvailable = true;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        apiClient = new ApiClient();
        // Pre-check if API is accessible
        try {
            Response check = apiClient.get("/productsList");
            String body = check.getBody().asString();
            if (body.contains("Please wait") || body.contains("Cloudflare") || body.contains("challenge")) {
                logger.warn("AutomationExercise API is behind Cloudflare challenge. User API tests will be skipped.");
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

    @Test(groups = {"api", "negative"}, priority = 1,
            description = "API: POST verify login with invalid credentials")
    public void testVerifyLoginInvalid() {
        checkApiAvailability();
        Map<String, String> params = new HashMap<>();
        params.put("email", "nonexistent@test.com");
        params.put("password", "wrongpassword");

        Response response = apiClient.post("/verifyLogin", params);

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("User not found") || response.getStatusCode() == 404,
                "Should indicate user not found for invalid credentials. Body: " + body.substring(0, Math.min(200, body.length())));

        logger.info("POST /verifyLogin (invalid) - Correctly returned 'User not found'");
    }

    @Test(groups = {"api", "negative"}, priority = 2,
            description = "API: POST verify login without email parameter")
    public void testVerifyLoginMissingEmail() {
        checkApiAvailability();
        Map<String, String> params = new HashMap<>();
        params.put("password", "testpassword");

        Response response = apiClient.post("/verifyLogin", params);

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("email or password parameter is missing") || response.getStatusCode() == 400,
                "Should indicate missing email parameter. Body: " + body.substring(0, Math.min(200, body.length())));

        logger.info("POST /verifyLogin (missing email) - Correctly returned error");
    }

    @Test(groups = {"api", "negative"}, priority = 3,
            description = "API: DELETE to verify login - verify 405 not supported")
    public void testDeleteVerifyLogin() {
        checkApiAvailability();
        Response response = apiClient.delete("/verifyLogin");

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("This request method is not supported") || response.getStatusCode() == 405,
                "Should indicate DELETE method is not supported. Body: " + body.substring(0, Math.min(200, body.length())));

        logger.info("DELETE /verifyLogin - Correctly rejected");
    }

    @Test(groups = {"api", "regression"}, priority = 4,
            description = "API: POST create user account and verify creation")
    public void testCreateUserAccount() {
        checkApiAvailability();
        String uniqueEmail = "apitest_" + UUID.randomUUID().toString().substring(0, 8) + "@test.com";

        Map<String, String> params = new HashMap<>();
        params.put("name", "API Test User");
        params.put("email", uniqueEmail);
        params.put("password", "Test@1234");
        params.put("title", "Mr");
        params.put("birth_date", "15");
        params.put("birth_month", "6");
        params.put("birth_year", "1995");
        params.put("firstname", "API");
        params.put("lastname", "Tester");
        params.put("company", "Test Corp");
        params.put("address1", "123 Test Street");
        params.put("address2", "Suite 100");
        params.put("country", "United States");
        params.put("zipcode", "90001");
        params.put("state", "California");
        params.put("city", "Los Angeles");
        params.put("mobile_number", "1234567890");

        Response response = apiClient.post("/createAccount", params);

        String body = response.getBody().asString();
        Assert.assertTrue(
                body.contains("User created") || response.getStatusCode() == 201,
                "Should confirm user was created. Body: " + body.substring(0, Math.min(200, body.length())));

        logger.info("POST /createAccount - User created successfully: {}", uniqueEmail);

        // Cleanup: delete the created account
        Map<String, String> deleteParams = new HashMap<>();
        deleteParams.put("email", uniqueEmail);
        deleteParams.put("password", "Test@1234");
        apiClient.delete("/deleteAccount", deleteParams);
        logger.info("Cleanup: Deleted test account {}", uniqueEmail);
    }

    @Test(groups = {"api", "regression"}, priority = 5,
            description = "API: Verify response headers for API endpoints")
    public void testResponseHeaders() {
        checkApiAvailability();
        Response response = apiClient.get("/productsList");

        Assert.assertNotNull(response.getHeader("Content-Type"),
                "Content-Type header should be present");

        String server = response.getHeader("Server");
        logger.info("Server header: {}", server);

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(groups = {"api", "negative"}, priority = 6,
            description = "API: POST verify login with empty parameters")
    public void testVerifyLoginEmptyParams() {
        checkApiAvailability();
        Map<String, String> params = new HashMap<>();
        params.put("email", "");
        params.put("password", "");

        Response response = apiClient.post("/verifyLogin", params);

        String body = response.getBody().asString();
        Assert.assertFalse(body.contains("User exists"),
                "Empty credentials should not authenticate");

        logger.info("POST /verifyLogin (empty params) - Correctly rejected");
    }
}
