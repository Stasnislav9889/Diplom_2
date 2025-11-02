package tests.order;

import dto.request.OrderRequest;
import dto.response.OrderCreateResponse;
import dto.response.ResponseMessage;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import java.util.List;

import static constants.ExpectedResult.*;
import static helper.OrderApiHelper.getIngredientsId;
import static helper.OrderApiHelper.postCreateOrder;
import static helper.UserApiHelper.deleteUser;
import static helper.UserApiHelper.getToken;
import static org.apache.http.HttpStatus.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static random.RandomData.getInvalidHash;
import static random.RandomData.getRandomUser;

public class CreateOrderTests {

    private OrderRequest order;

    @Test
    @DisplayName("Проверка успешного создания заказа без авторизации")
    public void checkCreateOrdersWithoutAuth() {
        order = OrderRequest.builder()
                .ingredients(getIngredientsId())
                .build();
        var response = postCreateOrder(order).then()
                .log().all()
                .statusCode(SC_OK)
                .extract().as(OrderCreateResponse.class);

        assertEquals(SUCCESS_TRUE, response.getSuccess());
    }

    @Test
    @DisplayName("Проверка успешного создания заказа c авторизации")
    public void checkCreateOrdersWithAuth() {
        order = OrderRequest.builder()
                .ingredients(getIngredientsId())
                .build();
        String accessToken = getToken(getRandomUser());

        var response = postCreateOrder(order, accessToken).then()
                .log().all()
                .statusCode(SC_OK)
                .extract().as(OrderCreateResponse.class);

        deleteUser(accessToken).then()
                .log().all()
                .statusCode(SC_ACCEPTED);

        assertEquals(SUCCESS_TRUE, response.getSuccess());
    }

    @Test
    @DisplayName("Проверка сообщения об ошибке при отправке пустого массива с ингредиентами")
    public void checkErrorMessageWhenCreateOrdersWithoutIngredients() {
        order = OrderRequest.builder()
                .ingredients(List.of())
                .build();
        var response = postCreateOrder(order).then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .extract().as(ResponseMessage.class);

        assertEquals(SUCCESS_FALSE, response.getSuccess());
        assertEquals(INGREDIENT_MUST_BE_PROVIDED, response.getMessage());
    }

    @Test
    @DisplayName("Проверка InternalServerError при невалидного значения")
    public void checkInternalServerErrorWhenInvalidIngredients() {
        order = OrderRequest.builder()
                .ingredients(List.of(getInvalidHash(), getInvalidHash()))
                .build();
        var response = postCreateOrder(order).then()
                .log().all()
                .statusCode(SC_INTERNAL_SERVER_ERROR)
                .extract().asString();

        assertTrue(response.contains(INTERNAL_SERVER_ERROR));
    }
}
