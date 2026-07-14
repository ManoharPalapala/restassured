package factory;

import builder.ApiRequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import requestConfig.BaseUriConfig;
import config.ConfigManager;
import requestConfig.ContentTypeConfig;

public final class RequestSpecificationFactory {

    private RequestSpecificationFactory() {
    }

    public static RequestSpecification defaultSpec() {

        ConfigManager config = ConfigManager.getInstance();
        ApiRequestSpecBuilder builder = new ApiRequestSpecBuilder();

        builder.add(new BaseUriConfig(config.getProperty("base.uri")));

        builder.add(new ContentTypeConfig(ContentType.JSON, ContentType.JSON));

        return builder.build();
    }



}