package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;

public final class LoggingConfig implements RequestConfig{

    @Override
    public void apply(RequestSpecBuilder builder) {

        builder.addFilter(new RequestLoggingFilter(LogDetail.ALL));
        builder.addFilter(new ResponseLoggingFilter(LogDetail.ALL));
    }
}
