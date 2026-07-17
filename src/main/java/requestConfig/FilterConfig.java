package requestConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.Filter;

import java.util.List;
import java.util.Objects;

public final class FilterConfig implements RequestConfig{

    private final List<Filter> filters;

    public FilterConfig(List<Filter> filters) {
        this.filters = Objects.requireNonNull(filters);
    }

    @Override
    public void apply(RequestSpecBuilder builder) {
        filters.forEach(builder::addFilter);
    }
}
