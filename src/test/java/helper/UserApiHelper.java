package helper;

import base.BaseApi;
import dto.request.UserRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static constants.ApiUrls.*;
import static io.restassured.RestAssured.given;

public class UserApiHelper extends BaseApi {

    @Step("Создание пользователя")
    public static Response postCreateUser(UserRequest user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_REGISTER);

    }

    @Step("Получение токена при создании пользователя")
    public static String getToken(UserRequest user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_REGISTER)
                .then()
                .extract().path("accessToken");
    }

    @Step("Авторизация пользователя")
    public static Response postLoginUser(UserRequest user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_LOGIN);
    }

    @Step("Изменить данные пользователя")
    public static Response patchUserData(UserRequest user, String accessToken) {
        return given()
                .spec(getBaseSpec())
                .header("Authorization", accessToken)
                .body(user)
                .when()
                .patch(USER_DATA);
    }

    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .spec(getBaseSpec())
                .header("Authorization", accessToken)
                .when()
                .delete(USER_DATA);
    }
}