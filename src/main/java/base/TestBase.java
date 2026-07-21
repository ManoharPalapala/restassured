package base;

import client.RestClient;
import constant.AuthEndpoint;
import factory.RequestSpecificationFactory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import manager.SessionManager;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import service.AuthService;
import service.UserService;

public abstract class TestBase {

    protected static RequestSpecification requestSpecification;

//    @BeforeSuite(alwaysRun = true)
//    public void setup() {
//
//        requestSpecification = factory.RequestSpecificationFactory.defaultSpec();
//    }

    public static void main(String[] args) {

        new AuthService().generateAccessToken();
        System.out.println("Token: "+SessionManager.getAccessToken());

        Response response = new UserService().getUser();
        System.out.println(response.getStatusCode());
        System.out.println(response.getBody());

    }
}