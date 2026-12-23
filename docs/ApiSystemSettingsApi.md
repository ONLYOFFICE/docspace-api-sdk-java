# docspace-api-sdk.org.openapitools.client.api.SettingsApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**checkApiSystemDomain**](ApiSystemSettingsApi.md#checkApiSystemDomain) | **POST** /apisystem/settings/checkdomain | Check the domain name |
| [**getApiSystemSettings**](ApiSystemSettingsApi.md#getApiSystemSettings) | **GET** /apisystem/settings/get | Get settings |
| [**saveApiSystemSettings**](ApiSystemSettingsApi.md#saveApiSystemSettings) | **POST** /apisystem/settings/save | Save settings |



## checkApiSystemDomain

> DomainCheckResponseDto checkApiSystemDomain(domainModel)

Check the domain nameChecks whether a host name points to this server.  The call resolves `hostName` through DNS and compares the addresses with the addresses of the server.  It returns `value` as true if any address matches. If a lookup fails, `value` is false.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The call is read-only. The call returns 400 if the body cannot be read.  It also returns 400 if `hostName` is empty, too long, or not a DNS host name.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-api-system-domain/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **domainModel** | [**DomainModel**](DomainModel.md)|  | [optional] |

### Return type

[**DomainCheckResponseDto**](DomainCheckResponseDto.md)

### Authorization

[Basic](../README.md#Basic), [OAuth2](../README.md#OAuth2), [ApiKeyBearer](../README.md#ApiKeyBearer), [asc_auth_key](../README.md#asc_auth_key), [Bearer](../README.md#Bearer), [OpenId](../README.md#OpenId)

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.SettingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8092");
        
        // Configure HTTP basic authorization: Basic
        HttpBasicAuth Basic = (HttpBasicAuth) defaultClient.getAuthentication("Basic");
        Basic.setUsername("YOUR USERNAME");
        Basic.setPassword("YOUR PASSWORD");

        // Configure OAuth2 access token for authorization: OAuth2
        OAuth OAuth2 = (OAuth) defaultClient.getAuthentication("OAuth2");
        OAuth2.setAccessToken("YOUR ACCESS TOKEN");

        // Configure API key authorization: ApiKeyBearer
        ApiKeyAuth ApiKeyBearer = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyBearer");
        ApiKeyBearer.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyBearer.setApiKeyPrefix("Token");

        // Configure API key authorization: asc_auth_key
        ApiKeyAuth asc_auth_key = (ApiKeyAuth) defaultClient.getAuthentication("asc_auth_key");
        asc_auth_key.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //asc_auth_key.setApiKeyPrefix("Token");

        // Configure HTTP bearer authorization: Bearer
        HttpBearerAuth Bearer = (HttpBearerAuth) defaultClient.getAuthentication("Bearer");
        Bearer.setBearerToken("BEARER TOKEN");


        SettingsApi apiInstance = new SettingsApi(defaultClient);
        DomainModel domainModel = new DomainModel(); // DomainModel | 
        try {
            DomainCheckResponseDto result = apiInstance.checkApiSystemDomain(domainModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SettingsApi#checkApiSystemDomain");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### HTTP request headers

- **Content-Type**: application/json, application/xml, text/xml, application/*+xml
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | True if success |  -  |
| **400** | The request body cannot be read, or `hostName` is empty, longer than 255 characters or not a DNS host name |  -  |
| **401** | The caller is not a DocSpace admin of the portal at the request address, and the request is not signed with the machine key |  -  |
| **403** | The method is available on a server installation only |  -  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## getApiSystemSettings

> PortalSettingResponseDto getApiSystemSettings(portalName, tenantId, key, value)

Get settingsReturns the stored value of one portal setting by its `key`. Name the portal by `portalName` or `tenantId`.  A `tenantId` of -1 means the whole installation. Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call is read-only. If the setting is not stored, the answer has no `settings` field.  The call returns 400 if `portalName` or `key` is too long, or no portal is named or found.  It also returns 400 if `key` is empty.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-system-settings/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **portalName** | **String**| The portal name. | [optional] |
| **tenantId** | **Integer**| The tenant ID. | [optional] |
| **key** | **String**| The settings parameter key. | [optional] |
| **value** | **String**| The settings parameter value. | [optional] |

### Return type

[**PortalSettingResponseDto**](PortalSettingResponseDto.md)

### Authorization

[Basic](../README.md#Basic), [OAuth2](../README.md#OAuth2), [ApiKeyBearer](../README.md#ApiKeyBearer), [asc_auth_key](../README.md#asc_auth_key), [Bearer](../README.md#Bearer), [OpenId](../README.md#OpenId)

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.SettingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8092");
        
        // Configure HTTP basic authorization: Basic
        HttpBasicAuth Basic = (HttpBasicAuth) defaultClient.getAuthentication("Basic");
        Basic.setUsername("YOUR USERNAME");
        Basic.setPassword("YOUR PASSWORD");

        // Configure OAuth2 access token for authorization: OAuth2
        OAuth OAuth2 = (OAuth) defaultClient.getAuthentication("OAuth2");
        OAuth2.setAccessToken("YOUR ACCESS TOKEN");

        // Configure API key authorization: ApiKeyBearer
        ApiKeyAuth ApiKeyBearer = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyBearer");
        ApiKeyBearer.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyBearer.setApiKeyPrefix("Token");

        // Configure API key authorization: asc_auth_key
        ApiKeyAuth asc_auth_key = (ApiKeyAuth) defaultClient.getAuthentication("asc_auth_key");
        asc_auth_key.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //asc_auth_key.setApiKeyPrefix("Token");

        // Configure HTTP bearer authorization: Bearer
        HttpBearerAuth Bearer = (HttpBearerAuth) defaultClient.getAuthentication("Bearer");
        Bearer.setBearerToken("BEARER TOKEN");


        SettingsApi apiInstance = new SettingsApi(defaultClient);
        String portalName = "myportal"; // String | The portal name.
        Integer tenantId = 1; // Integer | The tenant ID.
        String key = "SmtpSettings"; // String | The settings parameter key.
        String value = "sample value"; // String | The settings parameter value.
        try {
            PortalSettingResponseDto result = apiInstance.getApiSystemSettings(portalName, tenantId, key, value);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SettingsApi#getApiSystemSettings");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Settings |  -  |
| **400** | A query value is longer than 255 characters, neither `portalName` nor `tenantId` is given, no portal matches them, or `key` is empty |  -  |
| **401** | The caller is not a DocSpace admin of the portal at the request address, and the request is not signed with the machine key |  -  |
| **403** | The method is available on a server installation only |  -  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## saveApiSystemSettings

> PortalSettingResponseDto saveApiSystemSettings(settingsModel)

Save settingsSaves the value of one portal setting by its `key` and returns the saved value.  Name the portal by `portalName` or `tenantId`. A `tenantId` of -1 means the whole installation.  Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call replaces the stored value, and you can repeat it with the same body.  The call returns 400 if the body cannot be read, or `portalName` or `key` is too long.  It also returns 400 if no portal is named or found, or `key` or `value` is empty.  It also returns 400 if `key` is `BaseDomain` and `value` is not a DNS host name.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/save-api-system-settings/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **settingsModel** | [**SettingsModel**](SettingsModel.md)|  | [optional] |

### Return type

[**PortalSettingResponseDto**](PortalSettingResponseDto.md)

### Authorization

[Basic](../README.md#Basic), [OAuth2](../README.md#OAuth2), [ApiKeyBearer](../README.md#ApiKeyBearer), [asc_auth_key](../README.md#asc_auth_key), [Bearer](../README.md#Bearer), [OpenId](../README.md#OpenId)

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.SettingsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8092");
        
        // Configure HTTP basic authorization: Basic
        HttpBasicAuth Basic = (HttpBasicAuth) defaultClient.getAuthentication("Basic");
        Basic.setUsername("YOUR USERNAME");
        Basic.setPassword("YOUR PASSWORD");

        // Configure OAuth2 access token for authorization: OAuth2
        OAuth OAuth2 = (OAuth) defaultClient.getAuthentication("OAuth2");
        OAuth2.setAccessToken("YOUR ACCESS TOKEN");

        // Configure API key authorization: ApiKeyBearer
        ApiKeyAuth ApiKeyBearer = (ApiKeyAuth) defaultClient.getAuthentication("ApiKeyBearer");
        ApiKeyBearer.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //ApiKeyBearer.setApiKeyPrefix("Token");

        // Configure API key authorization: asc_auth_key
        ApiKeyAuth asc_auth_key = (ApiKeyAuth) defaultClient.getAuthentication("asc_auth_key");
        asc_auth_key.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //asc_auth_key.setApiKeyPrefix("Token");

        // Configure HTTP bearer authorization: Bearer
        HttpBearerAuth Bearer = (HttpBearerAuth) defaultClient.getAuthentication("Bearer");
        Bearer.setBearerToken("BEARER TOKEN");


        SettingsApi apiInstance = new SettingsApi(defaultClient);
        SettingsModel settingsModel = new SettingsModel(); // SettingsModel | 
        try {
            PortalSettingResponseDto result = apiInstance.saveApiSystemSettings(settingsModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling SettingsApi#saveApiSystemSettings");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### HTTP request headers

- **Content-Type**: application/json, application/xml, text/xml, application/*+xml
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Settings |  -  |
| **400** | The request body cannot be read or a field is longer than 255 characters, neither `portalName` nor `tenantId` is given, no portal matches them, `key` or `value` is empty, or the `value` of `BaseDomain` is not a DNS host name |  -  |
| **401** | The caller is not a DocSpace admin of the portal at the request address, and the request is not signed with the machine key |  -  |
| **403** | The method is available on a server installation only |  -  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |

