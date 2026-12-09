
package com.api.testing.api_automation_framework.base;

import org.testng.annotations.BeforeClass;
import io.restassured.RestAssured;
import com.api.testing.api_automation_framework.utils.RequestSpec;

public class BaseTest {

    @BeforeClass
    public void setup() {

        RestAssured.requestSpecification =
                RequestSpec.getRequestSpec();

        System.out.println(
                "API Request Specification configured successfully"
        );
    }
}
