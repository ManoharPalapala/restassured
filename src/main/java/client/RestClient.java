package client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;
import java.util.Objects;

public final class RestClient {

    private static final RestClient INSTANCE = new RestClient();

    private RestClient() {}

    public static RestClient getInstance() {
        return INSTANCE;
    }

    public Response get(RequestSpecification specification, String endpoint) {

        return RestAssured
                .given()
                .spec(validate(specification))
                .when()
                .get(endpoint);
    }

    public Response delete(RequestSpecification specification, String endpoint) {

        return RestAssured
                .given()
                .spec(validate(specification))
                .when()
                .delete(endpoint);
    }

    public Response post(RequestSpecification specification, String endpoint, Object body) {

        return RestAssured
                .given()
                    .spec(validate(specification))
                    .body(body)
                .when()
                    .post(endpoint);
    }

    public Response post(RequestSpecification specification, String endpoint, Map<String, String> formParams) {

        return RestAssured
                .given()
                    .log().all()
                    .spec(validate(specification))
                    .formParams(formParams)
                .when()
                    .post(endpoint);
    }

    public Response put(RequestSpecification specification, String endpoint, Object body) {

        return RestAssured
                .given()
                .spec(validate(specification))
                .body(body)
                .when()
                .put(endpoint);
    }

    public Response patch(RequestSpecification specification, String endpoint, Object body) {

        return RestAssured
                .given()
                .spec(validate(specification))
                .body(body)
                .when()
                .patch(endpoint);
    }

    private RequestSpecification validate(RequestSpecification specification) {
        return Objects.requireNonNull(specification, "RequestSpecification should not be null");
    }
}
