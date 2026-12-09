
package com.api.testing.api_automation_framework;

import com.api.testing.api_automation_framework.base.BaseTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import com.api.testing.api_automation_framework.dataproviders.UserDataProvider;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import io.restassured.response.Response;
import com.api.testing.api_automation_framework.utils.ResponseValidator;
import static org.hamcrest.Matchers.notNullValue;
public class GetTest extends BaseTest {


@Test
public void verifyUserDetails() {

    given()
    .when()
    	.get("/users/1")
    .then()
        .statusCode(200)
        .contentType("application/json")
        
        .body("id", equalTo(1))
        .body("name", equalTo("Leanne Graham"))
        .body("username", equalTo("Bret"))
        .body("email", equalTo("Sincere@april.biz"));

}






@Test(dataProvider = "userIds",
      dataProviderClass = UserDataProvider.class)
public void verifyMultipleUsers(int userId, int expectedStatusCode) {

    Response response =
        given()
        .when()
            .get("/users/" + userId);

    ResponseValidator.validateStatusCode(response, expectedStatusCode);

    ResponseValidator.validateContentType(response);

    ResponseValidator.validateResponseTime(response, 5000);

    if (expectedStatusCode == 200) {
        response.then()
            .body("id", equalTo(userId))
            .body("name", notNullValue())
            .body("email", notNullValue());
    }
    System.out.println(
        "User ID: " + userId +
        " | Expected Status: " + expectedStatusCode
    );
}



}

