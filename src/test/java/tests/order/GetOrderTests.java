package tests.order;

import dto.request.OrderRequest;
import dto.response.GetOrdersResponse;
import dto.response.OrderCreateResponse;
import dto.response.OrdersItemResponse;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import java.util.List;
import java.util.stream.Collectors;

import static constants.ExpectedResult.SUCCESS_TRUE;
import static helper.OrderApiHelper.*;
import static helper.UserApiHelper.deleteUser;
import static helper.UserApiHelper.getToken;
import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.*;
import static random.RandomData.getRandomUser;

public class GetOrderTests {

    private OrderRequest order;

    @Test
    @DisplayName("Проверка успешного получения списка заказов без авторизации")
    public void checkGetOrdersWithoutAuth() {
        var response = getOrders().then()
                .log().all()
                .statusCode(SC_OK)
                .extract().as(GetOrdersResponse.class);

        assertEquals(SUCCESS_TRUE, response.getSuccess());
        assertFalse(response.getOrders().isEmpty());
    }

    @Test
    @DisplayName("Проверка успешного получения заказа c авторизации")
    public void checkCreateOrdersWithAuth() {
        List<String> ingredientsIdOrder = getIngredientsId();
        order = OrderRequest.builder()
                .ingredients(ingredientsIdOrder)
                .build();

        String accessToken = getToken(getRandomUser());

        String orderId = postCreateOrder(order, accessToken).then()
                .log().all()
                .statusCode(SC_OK)
                .extract().as(OrderCreateResponse.class).getOrder().getId();

        var response = getUserOrders(accessToken).then()
                .log().all()
                .statusCode(SC_OK)
                .extract().as(GetOrdersResponse.class);

        OrdersItemResponse orderResponse = response.getOrders()
                .stream()
                .filter(ordersResponse -> ordersResponse.getId().equals(orderId))
                        .findFirst().orElse(null);

        deleteUser(accessToken).then()
                .log().all()
                .statusCode(SC_ACCEPTED);
        assertEquals(SUCCESS_TRUE, response.getSuccess());
        assertNotNull(orderResponse);
        assertEquals(ingredientsIdOrder, orderResponse.getIngredients());
        assertEquals(orderId, orderResponse.getId());
    }
}
