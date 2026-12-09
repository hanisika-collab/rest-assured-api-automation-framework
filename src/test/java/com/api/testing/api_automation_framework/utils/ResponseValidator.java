
package com.api.testing.api_automation_framework.utils;

import org.testng.Assert;

import io.restassured.response.Response;

public class ResponseValidator {

    public static void validateStatusCode(
            Response response, int expectedStatusCode) {

        Assert.assertEquals(
            response.getStatusCode(),
            expectedStatusCode,
            "Status code validation failed"
        );
    }

    public static void validateContentType(Response response) {

        Assert.assertTrue(
            response.getContentType().contains("application/json"),
            "Content-Type validation failed"
        );
    }

    public static void validateResponseTime(
            Response response, long maxTimeInMillis) {

        Assert.assertTrue(
            response.getTime() < maxTimeInMillis,
            "Response time exceeded the expected limit"
        );
    }
}
