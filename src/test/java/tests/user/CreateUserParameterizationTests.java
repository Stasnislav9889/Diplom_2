package tests.user;

import dto.request.UserRequest;
import dto.response.ResponseMessage;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static constants.ExpectedResult.REQUIRED_FIELDS_ERROR_MESSAGE;
import static constants.ExpectedResult.SUCCESS_FALSE;
import static helper.UserApiHelper.postCreateUser;
import static org.junit.Assert.assertEquals;
import static random.RandomData.getRandomUser;

@RunWith(Parameterized.class)
public class CreateUserParameterizationTests {

    private String name;
    private String password;
    private String email;

    public CreateUserParameterizationTests(String name, String password, String email) {
        this.name = name;
        this.password = password;
        this.email = email;
    }

    @Parameterized.Parameters(name = "Тест: name={0}, password={1}, email={2}")
    public static Collection<Object[]> invalidCredentialsData() {
        UserRequest user = getRandomUser();
        String name = user.getName();
        String password = user.getPassword();
        String email = user.getEmail();
        return Arrays.asList(new Object[][]{
                {null, password, email},
                {"", password, email},
                {name, null, email},
                {name, "", email},
                {name, password, null},
                {name, password, ""},
                {null, null, null},
                {"", "", ""}
        });
    }

    @Test
    @DisplayName("Проверка сообщения при передаче пустых значений")
    public void checkErrorMessageWhenCreateWithoutValues() {
        var invalidUser = UserRequest.builder()
                .name(name)
                .password(password)
                .email(email).build();
        var response = postCreateUser(invalidUser).then()
                .extract().as(ResponseMessage.class);

        assertEquals(SUCCESS_FALSE, response.getSuccess());
        assertEquals(REQUIRED_FIELDS_ERROR_MESSAGE, response.getMessage());
    }
}
