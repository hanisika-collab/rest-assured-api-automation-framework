
package com.api.testing.api_automation_framework;

import com.api.testing.api_automation_framework.base.BaseTest;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import com.api.testing.api_automation_framework.utils.ResponseValidator;
import static io.restassured.RestAssured.*;

public class DeleteTest extends BaseTest {

    @Test
    public void deleteUser() {

        Response response =
            given()

            .when()
                .delete("/users/1");

        System.out.println("Status Code: "
                + response.getStatusCode());

        System.out.println("Response Body: "
                + response.asPrettyString());
        
        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateContentType(response);
        ResponseValidator.validateResponseTime(response, 5000);

        response.then()
            .statusCode(200);
    }
}
