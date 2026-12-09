
package com.api.testing.api_automation_framework;

import com.api.testing.api_automation_framework.base.BaseTest;
import com.api.testing.api_automation_framework.payloads.UserPayload;
import org.testng.annotations.Test;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import com.api.testing.api_automation_framework.utils.ResponseValidator;
public class PutTest extends BaseTest {

    @Test
    public void updateUser() {

        Response response =
            given()
                .body(UserPayload.updateUser())

            .when()
                .put("/users/1");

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
            .body("name", equalTo("Hanisika Updated"))
            .body("username", equalTo("hanisika_qa"))
            .body("email", equalTo("hanisika.updated@example.com"));
    }
}
