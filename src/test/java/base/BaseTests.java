package base;

import dto.request.UserRequest;
import dto.response.UserCreateResponse;
import org.junit.After;
import org.junit.Before;

import static helper.UserApiHelper.deleteUser;
import static helper.UserApiHelper.postCreateUser;
import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.apache.http.HttpStatus.SC_OK;
import static random.RandomData.getRandomUser;

public class BaseTests {

    protected UserRequest user;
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
        deleteUser(userCreateResponse.getAccessToken()).then()
                .log().all()
                .statusCode(SC_ACCEPTED);
    }
}
