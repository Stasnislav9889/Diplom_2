package helper;

import base.BaseApi;
import dto.request.OrderRequest;
import dto.response.DataItemResponse;
import dto.response.IngredientsResponse;
import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;
import java.util.stream.Collectors;

import static constants.ApiUrls.*;
import static io.restassured.RestAssured.given;

public class OrderApiHelper extends BaseApi {

    @Step("Получить список ингредиентов")
    public static Response getIngredients() {
        return given().spec(getBaseSpec())
                .when()
                .get(INGREDIENTS);
    }

    @Step("Получить список заказов")
    public static Response getOrders() {
        return given().spec(getBaseSpec())
                .log().all()
                .when()
                .get(ORDERS_ALL);
    }

    @Step("Получить список у пользователя")
    public static Response getUserOrders(String accessToken) {
        return given().spec(getBaseSpec())
                .header("Authorization", accessToken)
                .log().all()
                .when()
                .get(ORDERS);
    }

    @Step("Создать заказ")
    public static Response postCreateOrder(OrderRequest order) {
        return given().spec(getBaseSpec())
                .body(order)
                .log().all()
                .when()
                .post(ORDERS);
    }

    @Step("Создать заказ с accessToken")
    public static Response postCreateOrder(OrderRequest order, String accessToken) {
        return given().spec(getBaseSpec())
                .header("Authorization", accessToken)
                .body(order)
                .log().all()
                .when()
                .post(ORDERS);
    }

    public  static List<String> getIngredientsId() {
        var ingredientsList = getIngredients().then()
                .extract().as(IngredientsResponse.class);

        return ingredientsList.getData()
                .stream()
                .map(DataItemResponse::getId)
                .collect(Collectors.toList());
    }
}
