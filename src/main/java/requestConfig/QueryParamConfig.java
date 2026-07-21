package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class QueryParamConfig implements RequestConfig{

    private final Map<String, ?> queryParams;

    public QueryParamConfig(Map<String, ?> queryParams) {
        this.queryParams = new LinkedHashMap<>(Objects.requireNonNull(queryParams, "Query Params cannot be null"));
    }

    public void apply(RequestSpecBuilder builder) {
        Objects.requireNonNull(builder, "RequestSpecification cannot be null");
        queryParams.forEach(builder::addQueryParam);
    }
}
