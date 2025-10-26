package helper;

import base.BaseApi;
import dto.request.User;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiHelper extends BaseApi {

    public static final String USER_REGISTER = "/auth/register";
    public static final String USER_LOGIN = "/auth/login";
    public static final String USER_DELETE = "/auth/user";


    @Step("Создание пользователя")
    public static Response postCreateUser(User user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_REGISTER);

    }

    @Step("Получение токена при создании пользователя")
    public static String getToken(User user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_REGISTER)
                .then()
                .extract().path("accessToken");
    }

    @Step("Авторизация пользователя")
    public static Response postLoginUser(User user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_LOGIN);
    }

    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .header("Authorization", "Bearer " + accessToken)
                .spec(getBaseSpec())
                .when()
                .delete(USER_DELETE);
    }
}