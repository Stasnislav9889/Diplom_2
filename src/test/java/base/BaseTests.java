package base;

import dto.request.User;
import dto.response.UserCreateResponse;
import org.junit.After;
import org.junit.Before;

import static helper.ApiHelper.deleteUser;
import static helper.ApiHelper.postCreateUser;
import static org.apache.http.HttpStatus.SC_OK;
import static random.RandomData.getRandomUser;

public class BaseTests {

    protected User user;
    protected UserCreateResponse userCreateResponse;

    @Before
    public void setUp() {
        createUserBeforeTest();
    }

    @After
    public void tearDown() {
        deleteUserAfterTest();
    }

    private void createUserBeforeTest() {
        user = getRandomUser();
        userCreateResponse = postCreateUser(user).then()
                .statusCode(SC_OK)
                .extract().body().as(UserCreateResponse.class);
    }

    private void deleteUserAfterTest() {
        deleteUser(userCreateResponse.getAccessToken()).then();
    }
}
