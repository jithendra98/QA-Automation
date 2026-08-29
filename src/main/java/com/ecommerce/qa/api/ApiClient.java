package com.ecommerce.qa.api;

import com.ecommerce.qa.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * REST API client wrapper around REST Assured.
 * Provides convenience methods for making API requests
 * to the AutomationExercise API endpoints.
 */
public class ApiClient {

    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);

    private final String baseUrl;

    public ApiClient() {
        this.baseUrl = ConfigReader.getAEApiBaseUrl();
        RestAssured.baseURI = this.baseUrl;
        logger.info("API Client initialized with base URL: {}", baseUrl);
    }

    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
        RestAssured.baseURI = baseUrl;
    }

    /**
     * Performs a GET request to the specified endpoint.
     */
    public Response get(String endpoint) {
        logger.info("GET {}{}", baseUrl, endpoint);
        Response response = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                .when()
                    .get(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a GET request with query parameters.
     */
    public Response get(String endpoint, Map<String, String> queryParams) {
        logger.info("GET {}{} with params: {}", baseUrl, endpoint, queryParams);
        RequestSpecification request = RestAssured
                .given()
                    .relaxedHTTPSValidation();

        queryParams.forEach(request::queryParam);

        Response response = request.when().get(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a POST request with form parameters.
     */
    public Response post(String endpoint, Map<String, String> formParams) {
        logger.info("POST {}{} with params: {}", baseUrl, endpoint, formParams);
        RequestSpecification request = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                    .contentType("application/x-www-form-urlencoded");

        formParams.forEach(request::formParam);

        Response response = request.when().post(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a POST request without parameters.
     */
    public Response post(String endpoint) {
        logger.info("POST {}{}", baseUrl, endpoint);
        Response response = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                .when()
                    .post(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a PUT request with form parameters.
     */
    public Response put(String endpoint, Map<String, String> formParams) {
        logger.info("PUT {}{} with params: {}", baseUrl, endpoint, formParams);
        RequestSpecification request = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                    .contentType("application/x-www-form-urlencoded");

        formParams.forEach(request::formParam);

        Response response = request.when().put(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a PUT request without parameters.
     */
    public Response put(String endpoint) {
        logger.info("PUT {}{}", baseUrl, endpoint);
        Response response = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                .when()
                    .put(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a DELETE request with form parameters.
     */
    public Response delete(String endpoint, Map<String, String> formParams) {
        logger.info("DELETE {}{} with params: {}", baseUrl, endpoint, formParams);
        RequestSpecification request = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                    .contentType("application/x-www-form-urlencoded");

        formParams.forEach(request::formParam);

        Response response = request.when().delete(endpoint);
        logResponse(response);
        return response;
    }

    /**
     * Performs a DELETE request without parameters.
     */
    public Response delete(String endpoint) {
        logger.info("DELETE {}{}", baseUrl, endpoint);
        Response response = RestAssured
                .given()
                    .relaxedHTTPSValidation()
                .when()
                    .delete(endpoint);
        logResponse(response);
        return response;
    }

    private void logResponse(Response response) {
        logger.info("Response Status: {} | Time: {}ms",
                response.getStatusCode(), response.getTime());
        logger.debug("Response Body: {}", response.getBody().asString());
    }
}
