package tests.user;

import base.BaseTests;
import dto.response.ResponseMessage;
import dto.response.UserCreateResponse;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static constants.ExpectedResult.EMAIL_OR_PASSWORD_ARE_INCORRECT;
import static constants.ExpectedResult.SUCCESS_FALSE;
import static helper.UserApiHelper.postLoginUser;
import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.junit.Assert.assertEquals;
import static random.RandomData.getRandomUser;

public class LoginUserTests extends BaseTests {

    @Test
    @DisplayName("Проверка успешной авторизации")
    public void checkSuccessfulAuthorization() {
        var actualResponse = postLoginUser(user)
                .then()
                .statusCode(SC_OK)
                .extract()
                .body().as(UserCreateResponse.class);

        assertEquals(user.getName(), actualResponse.getUser().getName());
        assertEquals(user.getEmail(), actualResponse.getUser().getEmail());
    }

    @Test
    @DisplayName("Проверка сообщения об ошибке при передаче невалидных данных")
    public void checkErrorMessageWhenAuthWithInvalidValues() {
        var actualResponse = postLoginUser(getRandomUser())
                .then()
                .log()
                .all()
                .statusCode(SC_UNAUTHORIZED)
                .extract()
                .body().as(ResponseMessage.class);

        assertEquals(SUCCESS_FALSE, actualResponse.getSuccess());
        assertEquals(EMAIL_OR_PASSWORD_ARE_INCORRECT, actualResponse.getMessage());
    }
}
