package tests.user;

import base.BaseParameterizationTests;
import dto.request.UserRequest;
import dto.response.ResponseMessage;
import dto.response.UserCreateResponse;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static constants.ExpectedResult.*;
import static helper.UserApiHelper.patchUserData;
import static org.apache.http.HttpStatus.SC_OK;
import static org.apache.http.HttpStatus.SC_UNAUTHORIZED;
import static org.junit.Assert.assertEquals;
import static random.RandomData.getRandomUser;

@RunWith(Parameterized.class)
public class ChangeUserDataParameterizationTest extends BaseParameterizationTests {

    public static final String INVALID_ACCESS_TOKEN = "";

    private String name;
    private String password;
    private String email;

    public ChangeUserDataParameterizationTest(String name, String password, String email) {
        this.name = name;
        this.password = password;
        this.email = email;
    }

    @Parameterized.Parameters(name = "Тест: name={0}, password={1}, email={2}")
    public static Collection<Object[]> invalidCredentialsData() {
        UserRequest randomUser = getRandomUser();
        String name = user.getName();
        String password = user.getPassword();
        String email = user.getEmail();
        return Arrays.asList(new Object[][]{
                {randomUser.getName(), password, email},
                {name, randomUser.getPassword(), email},
                {name, password, randomUser.getEmail()},
        });
    }

    @Test
    @DisplayName("Проверка успешного изменения данных пользователя с авторизацией")
    public void checkChangeUserDataWithAuthorisation() {
        var testUser = UserRequest.builder()
                .name(name)
                .password(password)
                .email(email).build();
        var response = patchUserData(testUser, userCreateResponse.getAccessToken()).then()
                .statusCode(SC_OK)
                .extract().as(UserCreateResponse.class);

        assertEquals(SUCCESS_TRUE, response.getSuccess());
        assertEquals(testUser.getName(), response.getUser().getName());
        assertEquals(testUser.getEmail(), response.getUser().getEmail());
    }

    @Test
    @DisplayName("Проверка сообщения об ошибке при изменения данных пользователя без авторизацией")
    public void checkChangeUserDataWithoutAuthorisation() {
        var testUser = UserRequest.builder()
                .name(name)
                .password(password)
                .email(email).build();
        var response = patchUserData(testUser, INVALID_ACCESS_TOKEN).then()
                .statusCode(SC_UNAUTHORIZED)
                .extract().as(ResponseMessage.class);

        assertEquals(SUCCESS_FALSE, response.getSuccess());
        assertEquals(SHOULD_BE_AUTHORISED, response.getMessage());
    }
}
