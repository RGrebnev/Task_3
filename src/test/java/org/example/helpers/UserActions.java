package org.example.helpers;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Random;

import static io.restassured.RestAssured.given;

public class UserActions {
    private static final String BASE_URI = "https://qa-stellarburgers.education-services.ru/";
    private final String endpointCreateUser = "/api/auth/register";
    private final String endpointLoginUser = "/api/auth/login";
    private final String endpointUserData = "/api/auth/user";

    @Step("Создать пользователя")
    public User createUser() {
        User user = new User();
        user.setEmail("email" + new Random().nextInt(100000) + "@example.com");
        user.setPassword("pass_" + new Random().nextInt(10000));
        user.setName("name_" + new Random().nextInt(100000));
        return user;
    }

    @Step("Зарегистрировать пользователя")
    public void signUpUser(User user) {
        RestAssured.baseURI = BASE_URI;
        given()
                .header("Content-type", "application/json")
                .body(user)
                .when()
                .post(endpointCreateUser)
                .then()
                .statusCode(200);
    }

    @Step("Удалить пользователя")
    public void deleteUser(User user) {
        if(user == null) return;
        RestAssured.baseURI = BASE_URI;
        String accessToken = null;
        Response response = given()
                    .header("Content-type", "application/json")
                    .body(user)
                    .when()
                    .post(endpointLoginUser);
        if (response.getStatusCode() == 200) {
            accessToken = response.jsonPath().getString("accessToken");
            if(accessToken != null) {
                given()
                        .header("Content-type", "application/json")
                        .header("Authorization", accessToken)
                        .body(user)
                        .when()
                        .delete(endpointUserData)
                        .then().statusCode(202);
                System.out.println("Test user deleted");
            }
        }
    }
}
