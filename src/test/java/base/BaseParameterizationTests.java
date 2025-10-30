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

public class BaseParameterizationTests {

    protected static UserRequest user = getRandomUser();;
    protected static UserCreateResponse userCreateResponse;

    @Before
    public void setUp() {
        createUserBeforeTest();
    }

    @After
    public void tearDown() {
        deleteUserAfterTest();
    }

    private static void createUserBeforeTest() {
        userCreateResponse = postCreateUser(user).then()
                .statusCode(SC_OK)
                .extract().body().as(UserCreateResponse.class);
    }

    private static void deleteUserAfterTest() {
        deleteUser(userCreateResponse.getAccessToken()).then()
                .log().all()
                .statusCode(SC_ACCEPTED);;
    }
}
