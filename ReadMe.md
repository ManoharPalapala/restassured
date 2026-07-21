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

public static synchronized ConfigManager getInstance() { return new ConfigManager();}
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

## Section-3: RequestSpecBuilder & RequestSpecification (How should the request be configured)

### Overview

> - decouple HTTP request configuration
> - centralize request chaining {given().baseUri().header().contentType()} using builder based architecture
> - Keep test classes independent of request-building logic


```text
Execution Flow:

                                TestBase
                                    │
                                    ▼
                                RequestSpecificationFactory (C) {factory pattern}
                                    │
                                    ▼
                                ApiRequestSpecBuilder (C) {builder pattern}
                                    │
                                    ▼
                                RequestConfig (I) Implementations {strategy pattern}
                                (BaseUriConfig (C), ContentTypeConfig (C), ...)
                                    │
                                    ▼
                                RequestSpecBuilder (REST Assured)
                                    │
                                    ▼
                                RequestSpecification
                                    │
                                    ▼
                                given().spec(requestSpecification)
```

### 1. RequestConfig (Interface)
> common contract for every request configuration

```java
// apply() Functional Interface
public interface RequestConfig { void apply(RequestSpecBuilder builder); }
```

### 2. RequestConfigClass
> Encapsulates request params {BaseUri (uri, path), headers (x-for, auth)}
> - Example: BaseUriConfig 

- Method Overriding
    ```java
    public final class BaseUriConfig implements RequestConfig{
        
        @Override
        public void apply(RequestSpecBuilder builder) {
    
            Objects.requireNonNull(builder, "RequestSpecBuilder cannot be null");
            builder.setBaseUri(baseUri);
    
            if (!basePath.isEmpty()) {
                builder.setBasePath(basePath);
            }
        }
    } 
    ```

- Constructor Overloading (Method Overloading)
    ```java
    public BaseUriConfig(String baseUri) {
            this(baseUri, null);
        }
        
    
    public BaseUriConfig(String baseUri, String basePath) {
    
        this.baseUri = Objects.requireNonNull(baseUri, "Base URI cannot be null").trim();
        this.basePath = basePath == null ? "" : basePath.trim();
    }
    ```

### 3. ApiRequestSpecBuilder
> - framework wrapper around REST Assured's RequestSpecBuilder
> - Fluent API and Configuration ordering

- Collect configurations
    ```java
    public ApiRequestSpecBuilder add(RequestConfig configuration) {

            configurations.add(Objects.requireNonNull(configuration, "Configuration cannot be null"));
            return this;
        }
  ```

- Execute configurations and Return RequestSpecification object
    ```java
  public RequestSpecification build() {

            RequestSpecBuilder builder = new RequestSpecBuilder();
            configurations.forEach(config -> config.apply(builder));
            return builder.build();
        }
   ```

### 4. RequestSpecificationFactory
> - centralizes reusable RequestSpecification objects (uri, headers, ssl, proxy)

- Assemble required configurations
    ```java
  public static RequestSpecification defaultSpec() {

        ConfigManager config = ConfigManager.getInstance();
        ApiRequestSpecBuilder builder = new ApiRequestSpecBuilder();

        builder.add(new BaseUriConfig(config.getProperty("base.uri")));

        builder.add(new ContentTypeConfig(ContentType.JSON, ContentType.JSON));

        return builder.build();
    } 
    ```
15/7/2026 (added below files)
- requestConfig
  - HeaderConfig
  - BasicAuthConfig
  - BearerAuthConfig
  - LoggingConfig
  - FilterConfig

- requestSpecificationfactory
  - loginSpec
  - userSpec

## Section 4: RestClient (How should the request be executed)
> - execution engine of the framework
> - encapsulates all REST Assured HTTP methods and provides a single point for executing API requests
> - Serialize request bodies & Return Response objects

```java
public Response // returns response
        post // encapsulate http methods
        (RequestSpecification specification // accepts pre-configured req spec
                     , String endpoint, Object body) {

        return RestAssured
                .given()                           //   --
                .spec(validate(specification))     //  serialize
                .body(body)                        //  request
                .when()                            //  --
                .post(endpoint);
    }
```


## Section 5: Services (What business operation is being performed)

> - represents business operations of an API
> - Build request DTOs & Deserialize responses into DTOs
> - Select the correct RequestSpecification
> - Invoke RestClient
    
```java
private final RestClient client = RestClient.getInstance(); // invoke restClient
// login - business operation
    public TokenResponse login(TokenRequest request) {

        Response response = client.post(
                RequestSpecificationFactory.loginSpec(), // correct requestSpec from ApiClient Wrapper
                LOGIN_ENDPOINT,
                request                               // build request
        );
        return response.as(TokenResponse.class);      // deserialize response
    }
```

## Section 6: Endpoints
> - centralizes every API endpoint used by the framework
> - privatize class so no other class can extend
> - privatize constructor and throw error if any class tries to create object.

## Section 7: Session Manager
> - stores runtime session information that needs to be shared across multiple API requests
```java
 private SessionManager() {
        throw new AssertionError("Utility class cannot be instantiated.");
    }

    private static final ThreadLocal<String> ACCESS_TOKEN = new ThreadLocal<>();

    public static void setAccessToken(String token) {ACCESS_TOKEN.set(token);}

    public static String getAccessToken() {return ACCESS_TOKEN.get();}

    public static void clearToken() {ACCESS_TOKEN.remove();}
```

## Section 8: ResponseSpecificationFactory
> - centralizes reusable HTTP response by defining common response validations
> - validate protocol-level expectations (statusCode, Time, ContentType, Headers)

```java
public static ResponseSpecification successSpec_200() { // reusable ResponseSpecification objects
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectResponseTime(lessThan(5000L))
        .build();
    }
```
```text
Other methods: CacheHeadersSpec, CorsHeadersSpec, JsonSchemaSpec, ChunkedTransferSpec, CookieSpec, ETagSpec, KeepAliveSpec, OAuthResponseSpec, HealthCheckSpec, FileDownloadSpec, MultipartResponseSpec
```


## Section 9: ResponseValidator
> - reusable validation methods for response content
> - validate business data (jsonData, schema, cookie, size, FieldNotNull)

```java
public static void verifyHeader(Response response, String header, String expectedValue) {
        assertThat(response.getHeader(header), equalTo(expectedValue));
    }
```

```text
Note: Other validation methods:
verifyETag(), verifyCacheControl(), verifyEncoding(), verifyResponseContains(), verifyUUID(), verifyRateLimit(), verifyRedirect()
```



















