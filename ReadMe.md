
# ConfigManager

> **Purpose:** A Singleton utility that loads `config.properties` once and and provides a centralized way to access configuration values throughout the framework.

---

## Architecture

```text
 config.properties
        │
        ▼
 ConfigManager (Singleton)
        │
        ▼
 getProp("key")
        │
        ▼
 Any Class in Framework
```

---

## Working Principle

* Loads `config.properties` only once during application startup.
* Stores all properties in memory using `Properties`.
* Exposes a single global instance via `getInstance()`.
* Any class can retrieve configuration values using `getProp(key)`.
* Prevents repeated file reads and duplicate object creation.

---


### Singleton

```text
ConfigManager
      │
Load Once
      │
 ┌────┼────┐
 │    │    │
Test Test Test
```

✔ Faster startup
✔ Lower memory usage
✔ Centralized configuration

---

## Where is it Used?

* API Client
* WebDriver Factory
* Database Utility
* Authentication Manager
* Test Data Loader

Instead of hardcoding values:

```java
ConfigManager.getInstance().getProp("baseUrl");
```

---

## Key Design Decisions

| Feature             | Why?                                  |
| ------------------- |---------------------------------------|
| Singleton           | Single source of configuration        |
| Private Constructor | Prevent external instantiation        |
| Properties          | Native Java support for key-value configuration |
| Try-with-Resources  | Automatic resource cleanup with Runtime Exception      |


---

# DTO (Data Transfer Objects)

> **Purpose:** DTOs act as the **contract** between your automation framework and REST APIs. They **encapsulate request payloads and response bodies**, eliminating manual JSON construction and parsing.

---

## Architecture

```text
                REST API
                   │
        ┌──────────┴──────────┐
        │                     │
        ▼                     ▼
 TokenRequest          TokenResponse
(Request Payload)     (Response Payload)
        │                     ▲
        └──────────┬──────────┘
                   │
          RestAssuredClient
                   │
             Test Classes
```

---

# Relationship Between Classes

```text
TokenRequest
      │
      │ Serialize
      ▼
 REST API
      ▲
      │ Deserialize
      │
TokenResponse
```
---

# Where Are They Used?

Typical flow inside an automation framework

```text
Test Class
     │
     ▼
Build TokenRequest
     │
     ▼
RestAssuredClient
     │
     ▼
OAuth API
     │
     ▼
TokenResponse
     │
     ▼
Assertions / Reuse Token
```

---

# Best Example

```java
// RequestDTO
TokenRequest request = TokenRequest.builder()
        .grantType("client_credentials")
        .clientId(config.getProp("clientId"))
        .clientSecret(config.getProp("clientSecret"))
        .build();

// RestAssuredClient
client.withBody(request)
      .post("/oauth2/token");


//ResponseDTO
TokenResponse response =
client.getResponseBody(TokenResponse.class);

String accessToken = response.getAccessToken();
```
---

# Why Use DTOs?

| Benefit         | Description                                 |
| --------------- |---------------------------------------------|
| Type Safety     | Avoids raw JSON manipulation                |
| Readability     | Java objects are easier to understand       |
| Maintainability | API changes are isolated to DTOs            |
| Reusability     | Same DTO can be used across multiple tests  |
| Serialization   | Java → JSON automatically    **(Request)**  |
| Deserialization | JSON → Java automatically    **(Response)** |

---

# Key Annotations

| Annotation                                    | Purpose                                                           |
| --------------------------------------------- |-------------------------------------------------------------------|
| `@Data`                                       | Generates getters, setters, equals, hashCode, toString            |
| `@Builder`                                    | Implements Builder Pattern                                        |
| `@NoArgsConstructor`                          | Required by Jackson during deserialization                        |
| `@AllArgsConstructor`                         | Creates parameterized constructor                                 |
| `@JsonProperty`                               | Maps Java fields to JSON keys     (naming convention - json/java) |
| `@JsonIgnoreProperties(ignoreUnknown = true)` | Ignores unexpected response fields (missed speicifying in the dto) |

---
