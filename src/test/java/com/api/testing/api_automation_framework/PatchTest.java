
package com.api.testing.api_automation_framework;

import com.api.testing.api_automation_framework.base.BaseTest;
import com.api.testing.api_automation_framework.payloads.UserPayload;
import com.api.testing.api_automation_framework.utils.ResponseValidator;

import org.testng.annotations.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PatchTest extends BaseTest {

    @Test
    public void partialUpdateUser() {

        Response response =
            given()
                .body(UserPayload.partialUpdateUser())

            .when()
                .patch("/users/1");

        System.out.println("Status Code: "
                + response.getStatusCode());

        System.out.println("Response Body: "
                + response.asPrettyString());

        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentType(response);
        ResponseValidator.validateResponseTime(response, 5000);
        response.then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("name", equalTo("Hanisika QA Engineer"));
    }
}
