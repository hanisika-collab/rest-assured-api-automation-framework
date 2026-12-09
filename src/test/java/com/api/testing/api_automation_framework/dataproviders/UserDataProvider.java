
package com.api.testing.api_automation_framework.dataproviders;

import org.testng.annotations.DataProvider;

public class UserDataProvider {

    @DataProvider(name = "userIds")
    public Object[][] getUserIds() {

        return new Object[][] {
            {1, 200},
            {2, 200},
            {3, 200},
            {9999, 404}
        };
    }
}
