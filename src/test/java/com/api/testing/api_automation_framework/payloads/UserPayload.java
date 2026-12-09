
package com.api.testing.api_automation_framework.payloads;

public class UserPayload {

    public static String createUser() {

        return "{"
                + "\"name\":\"Hanisika\","
                + "\"username\":\"hanisika_qa\","
                + "\"email\":\"hanisika@example.com\""
                + "}";
    }

    public static String updateUser() {

        return "{"
                + "\"name\":\"Hanisika Updated\","
                + "\"username\":\"hanisika_qa\","
                + "\"email\":\"hanisika.updated@example.com\""
                + "}";
    }

    public static String partialUpdateUser() {

        return "{"
                + "\"name\":\"Hanisika QA Engineer\""
                + "}";
    }
}
