package builder;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import requestConfig.RequestConfig;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class ApiRequestSpecBuilder {

        private final List<RequestConfig> configurations;

        private ApiRequestSpecBuilder() {
            this.configurations = new ArrayList<>();
        }

        public static ApiRequestSpecBuilder spec() {
            return new ApiRequestSpecBuilder();
        }

        public ApiRequestSpecBuilder add(RequestConfig configuration) {

            configurations.add(Objects.requireNonNull(configuration, "Request Configuration cannot be null"));
            return this;
        }

        public RequestSpecification build() {

            RequestSpecBuilder builder = new RequestSpecBuilder();

//            System.out.println("Configurations : " + configurations.size());
            configurations.forEach(config -> {
//                System.out.println(config.getClass().getSimpleName());
                config.apply(builder);
            });

            return builder.build();
        }
}
