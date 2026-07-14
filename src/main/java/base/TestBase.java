package base;

import factory.RequestSpecificationFactory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;

public abstract class TestBase {

    protected static RequestSpecification requestSpecification;

//    @BeforeSuite(alwaysRun = true)
//    public void setup() {
//
//        requestSpecification = factory.RequestSpecificationFactory.defaultSpec();
//    }

    public static void main(String[] args) {
        requestSpecification = RequestSpecificationFactory.defaultSpec();

        Response res = RestAssured.given().spec(requestSpecification).log().all().when().get("/api");
        Assert.assertEquals(res.getStatusCode(), 200);
    }
}