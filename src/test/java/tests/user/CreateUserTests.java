package tests.user;

import base.BaseTests;
import dto.response.ResponseMessage;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static constants.ExpectedResult.SUCCESS_FALSE;
import static constants.ExpectedResult.USER_ALREADY_EXISTS;
import static helper.UserApiHelper.postCreateUser;
import static org.junit.Assert.assertEquals;

public class CreateUserTests extends BaseTests {

    @Test
    @DisplayName("Проверка успешного создания пользователя")
    public void createUserTest() {
        assertEquals(userCreateResponse.getUser().getName(), user.getName());
        assertEquals(userCreateResponse.getUser().getEmail(), user.getEmail());
    }

    @Test
    @DisplayName("Проверка сообщения об ошибке при повторном создании пользователя")
    public void checkErrorMessageWhenDuplicateCourierCreation() {
        var response = postCreateUser(user).then()
                .extract()
                .as(ResponseMessage.class);

        assertEquals(SUCCESS_FALSE, response.getSuccess());
        assertEquals(USER_ALREADY_EXISTS, response.getMessage());
    }
}
