
package com.api.testing.api_automation_framework;

import com.api.testing.api_automation_framework.base.BaseTest;
import com.api.testing.api_automation_framework.payloads.UserPayload;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import com.api.testing.api_automation_framework.utils.ResponseValidator;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostTest extends BaseTest{

    @Test
    public void createUser() {
        Response response =
            given()
                .body(UserPayload.createUser())

            .when()
                .post("/users");

        // Print response details
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asPrettyString());
        
        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateContentType(response);
        ResponseValidator.validateResponseTime(response, 5000);

        // Validate response
        response.then()
            .statusCode(201)
            .body("name", equalTo("Hanisika"))
            .body("username", equalTo("hanisika_qa"))
            .body("email", equalTo("hanisika@example.com"))
            .body("id", notNullValue());
    }
}
