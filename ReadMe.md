## config.ConfigManager
### Singleton: (Configuration Management, Logging, Resource Management, Caching)
> *restricts a class to a single instance and provides a global access point to it*
---
- #### Eager initialization: (instance is created at the time of class loading)

```java 
import config.ConfigManager;

private static final ConfigManager instance = new ConfigManager();
```

- #### lazy initialization: (instance is created only when it is needed)
```java 
// in getInstance() --> global access point
if (instance == null) { instance = new LazySingleton(); }
```

- #### Thread-Safe Singleton: (only one thread can create the instance at a time)

```java 
import config.ConfigManager;

public static synchronized ConfigManager getInstance() { ...}
```

### Note:
inner static helper class to create the instance, ensuring thread safety without synchronization.
```java
private static class SingletonHelper { private static final BillPughSingleton INSTANCE = new BillPughSingleton(); }
```
___
## DTO
### Builder: (Immutable DTO, DB Query Builders, Response Wrappers, Request Construction)
> *allows for constructing complex objects step by step, separating the construction process from the object's creation*

| Component | Responsibility                         | Short Snippet                                                                        |
|-----------|----------------------------------------|--------------------------------------------------------------------------------------|
| **Product** | Object to be created (`RequestDTO`)    | ```public class LoginRequest { }```                                                  |
| **Builder** | Collects object data step-by-step      | ```public static class Builder { }```                                                |
| **Fluent Method** | Sets field value and returns `this`    | ```public Builder username(String username) ;this.username = username;return this;}``` |
| **`build()`** | Validates and creates the final object | ```public LoginRequest build() ;return new LoginRequest(this);}```                   |
| **Private Constructor** | Restricts direct object creation       | ```private LoginRequest(Builder builder) { }```                                      |
| **`builder()`** | Entry point to the Builder             | ```public static Builder builder() ;return new Builder();}```                        |

---

### Lombok & Jackson Annotations Cheat Sheet

| Annotation | Purpose                                              | Generated / Effect |
|------------|------------------------------------------------------|--------------------|
| `@Data` | Generates boilerplate code                           | `@Getter`, `@Setter`, `equals()`, `hashCode()`, `toString()`, `@RequiredArgsConstructor` |
| `@Builder` | Implements Builder Pattern                           | `builder()`, Builder class, fluent methods, `build()`  |
| `@AllArgsConstructor` | Generates constructor with all fields (Serialization) | `Class(field1, field2...)` |
| `@NoArgsConstructor` | Generates no-argument constructor (De-Serialization) | `Class()` |
| `@JsonIgnoreProperties(ignoreUnknown = true)` | Ignores unknown JSON properties during deserialization | Prevents `UnrecognizedPropertyException` |
| `@JsonProperty("field")` | Maps Java field to JSON property                     | Supports different JSON and Java names |

### Note:
> @Data provides @Setters which makes fields mutable in request Dto, so use @Value (Immutable class (final fields, getters, constructor, equals(), hashCode(), toString()))
___

## RequestSpecBuilder
```text
                                Headers
                                   │
                                  SSL
                                   │           
                                Timeout
                                   │
                                Logging
                                   │
                                Filters
                                   │
                              Content Type
                                   │
                                Base URI
                                   ^
                           builder.ApiRequestSpecBuilder
                                   ^
                           RequestSpecification
                                   ^
                          requestConfig.RequestConfig Interface                                                       
```

### requestConfig.RequestConfig Interface
> - Contract every configuration class promises
> - Polymorphism { apply(FilterConfig), apply(LogConfig) }
```java 
public interface requestConfig.RequestConfig {
    void apply(RequestSpecBuilder builder);
}
```

### requestConfig.BaseUriConfig



