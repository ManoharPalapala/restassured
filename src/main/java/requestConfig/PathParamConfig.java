package requestConfig;

import io.restassured.builder.RequestSpecBuilder;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class PathParamConfig implements RequestConfig{

        private final Map<String, ?> pathParams;

        public PathParamConfig(Map<String, ?> queryParams) {
            this.pathParams = new LinkedHashMap<>(Objects.requireNonNull(queryParams, "Path Params cannot be null"));
        }

        public void apply(RequestSpecBuilder builder) {
            Objects.requireNonNull(builder, "RequestSpecification cannot be null");
            builder.addQueryParams(pathParams);
            pathParams.forEach(builder::addPathParam);
        }
    }

