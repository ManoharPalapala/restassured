package validator;

import io.restassured.response.Response;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public final class ResponseValidator {

    private ResponseValidator() {throw new AssertionError("Utility class cannot be initiated");}


    public static void verifyStatusCode(Response response, int expectedStatusCode) {
        assertThat(response.statusCode(), equalTo(expectedStatusCode));
    }

    public static void verifyResponseTime(Response response, long expectedTime) {
        assertThat(response.time(), lessThan(expectedTime));
    }

    public static void verifyHeader(Response response, String header, String expectedValue) {
        assertThat(response.getHeader(header), equalTo(expectedValue));
    }



}
