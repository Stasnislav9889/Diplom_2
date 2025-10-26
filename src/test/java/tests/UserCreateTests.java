package tests;

import base.BaseTests;
import dto.response.ResponseMessage;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static constants.ExpectedResult.SUCCESS_FALSE;
import static constants.ExpectedResult.USER_ALREADY_EXISTS;
import static helper.ApiHelper.postCreateUser;
import static org.junit.Assert.assertEquals;

public class UserCreateTests extends BaseTests {

    @Test
    @DisplayName("Проверка успешного создания пользователя")
    public void createUserTest() {
        assertEquals(userCreateResponse.getUser().getName(), user.getName());
        assertEquals(userCreateResponse.getUser().getEmail(), user.getEmail());
    }

    @Test
    @DisplayName("Проверка сообщения об ошибке при повторном создании пользователя")
    public void duplicateCourierCreationFailsTest() {
        ResponseMessage response = postCreateUser(user).then()
                .extract()
                .as(ResponseMessage.class);

        assertEquals(SUCCESS_FALSE, response.getSuccess());
        assertEquals(USER_ALREADY_EXISTS, response.getMessage());
    }
}
