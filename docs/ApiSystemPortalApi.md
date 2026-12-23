# docspace-api-sdk.org.openapitools.client.api.PortalApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**changeStatus**](ApiSystemPortalApi.md#changeStatus) | **PUT** /apisystem/portal/status | Change a portal status |
| [**checkExistingNamePortal**](ApiSystemPortalApi.md#checkExistingNamePortal) | **POST** /apisystem/portal/validateportalname | Validate the portal name |
| [**createDocumentServerLicenseQuotaReport**](ApiSystemPortalApi.md#createDocumentServerLicenseQuotaReport) | **POST** /apisystem/portal/licensequota/report | Generate the Document Server license quota report |
| [**getDocumentServerLicenseQuota**](ApiSystemPortalApi.md#getDocumentServerLicenseQuota) | **GET** /apisystem/portal/licensequota | Get an Document Server license quota |
| [**getPortals**](ApiSystemPortalApi.md#getPortals) | **GET** /apisystem/portal/get | Get portals |
| [**provision**](ApiSystemPortalApi.md#provision) | **POST** /apisystem/portal/provision | Provision a portal with an OAuth provider |
| [**register**](ApiSystemPortalApi.md#register) | **POST** /apisystem/portal/register | Register a portal |
| [**registerByEmail**](ApiSystemPortalApi.md#registerByEmail) | **POST** /apisystem/portal/registerbyemail | Register a portal by email |
| [**registerByOAuth**](ApiSystemPortalApi.md#registerByOAuth) | **POST** /apisystem/portal/registerbyoauth | Register a portal by OAuth |
| [**remove**](ApiSystemPortalApi.md#remove) | **DELETE** /apisystem/portal/remove | Remove a portal |
| [**signInToPortal**](ApiSystemPortalApi.md#signInToPortal) | **POST** /apisystem/portal/signin | Sign in to the portal |



## changeStatus

> PortalStatusResponseDto changeStatus(tenantModel)

Change a portal statusChanges a portal activation status with a value specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/change-status/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalStatusResponseDto**](PortalStatusResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        TenantModel tenantModel = new TenantModel(); // TenantModel | 
        try {
            PortalStatusResponseDto result = apiInstance.changeStatus(tenantModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#changeStatus");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, neither `portalName` nor `tenantId` is given, or no portal matches them |  -  |
| **403** | The method is available on a server installation only |  -  |
| **401** | Unauthorized |  -  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## checkExistingNamePortal

> PortalNameValidationResponseDto checkExistingNamePortal(tenantModel)

Validate the portal nameChecks if the specified name is available to create a portal.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/check-existing-name-portal/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalNameValidationResponseDto**](PortalNameValidationResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        TenantModel tenantModel = new TenantModel(); // TenantModel | 
        try {
            PortalNameValidationResponseDto result = apiInstance.checkExistingNamePortal(tenantModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#checkExistingNamePortal");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, or `portalName` is empty, already taken, too short or holds characters a portal address may not have, or could not be checked |  -  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## createDocumentServerLicenseQuotaReport

> LicenseQuotaReportResponseDto createDocumentServerLicenseQuotaReport(useCache)

Generate the Document Server license quota reportGenerates the Document Server license quota report.  Raises the `file.created` webhook for the report file it saves into the caller's personal section, unless there is no license quota data to report.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/create-document-server-license-quota-report/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **useCache** | **Boolean**|  | [optional] [default to true] |

### Return type

[**LicenseQuotaReportResponseDto**](LicenseQuotaReportResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        Boolean useCache = true; // Boolean | 
        try {
            LicenseQuotaReportResponseDto result = apiInstance.createDocumentServerLicenseQuotaReport(useCache);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#createDocumentServerLicenseQuotaReport");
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
| **200** | URL to the xlsx report file |  -  |
| **403** | The method is available on a server installation only |  -  |
| **401** | Unauthorized |  -  |
| **500** | Internal Server Error. |  -  |
| **400** | Bad Request. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## getDocumentServerLicenseQuota

> LicenseQuotaResponseDto getDocumentServerLicenseQuota(useCache)

Get an Document Server license quotaReturns an Document Server license quota.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-document-server-license-quota/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **useCache** | **Boolean**|  | [optional] [default to true] |

### Return type

[**LicenseQuotaResponseDto**](LicenseQuotaResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        Boolean useCache = true; // Boolean | 
        try {
            LicenseQuotaResponseDto result = apiInstance.getDocumentServerLicenseQuota(useCache);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#getDocumentServerLicenseQuota");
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
| **200** | Ok |  -  |
| **403** | The method is available on a server installation only |  -  |
| **401** | Unauthorized |  -  |
| **500** | Internal Server Error. |  -  |
| **400** | Bad Request. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## getPortals

> PortalListResponseDto getPortals(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth, statistics)

Get portalsReturns a list of all the portals registered for the user with the email address specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portals/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **portalName** | **String**| The portal name. | [optional] |
| **tenantId** | **Integer**| The tenant ID. | [optional] |
| **affiliateId** | **String**| The affiliate ID. | [optional] |
| **partnerId** | **String**| The partner ID. | [optional] |
| **campaign** | **String**| The portal campaign. | [optional] |
| **firstName** | **String**| The first name of the portal owner. | [optional] |
| **email** | **String**| The email address of the portal owner. | [optional] |
| **industry** | **Integer**| The tenant industry. | [optional] |
| **language** | **String**| The portal language. | [optional] |
| **lastName** | **String**| The last name of the portal owner. | [optional] |
| **module** | **String**| The name for the storage module to be configured. | [optional] |
| **password** | **String**| The password of the portal owner. | [optional] |
| **passwordHash** | **String**| The password hash. | [optional] |
| **phone** | **String**| The phone numberr of the portal owner. | [optional] |
| **recaptchaResponse** | **String**| The user's response to the CAPTCHA challenge. | [optional] |
| **recaptchaType** | [**RecaptchaType**](.md)| The type of CAPTCHA validation used. | [optional] [enum: 0, 1, 2, 3] |
| **region** | **String**| The portal region. | [optional] |
| **awsRegion** | **String**| The portal AWS region. | [optional] |
| **status** | [**TenantStatus**](.md)| The tenant status. | [optional] [enum: 0, 1, 2, 3, 4, 5, 6, 7] |
| **skipWelcome** | **Boolean**| Specifies whether to send the welcome email to the user or not. | [optional] |
| **timeZoneName** | **String**| The portal time zone name. | [optional] |
| **spam** | **Boolean**| Specifies if the ONLYOFFICE newsletter is allowed or not. | [optional] |
| **calls** | **Boolean**| Specifies if the calls are available for the current tenant or not. | [optional] |
| **appKey** | **String**| The application key. | [optional] |
| **limitedAccessSpace** | **Boolean**| Specifies whether the access to the space management is limited or not. | [optional] |
| **thirdPartyProfile** | **String**| The serialized third party profile. | [optional] |
| **provider** | **String**| The type of authentication provider (e.g., internal, Google, Azure). | [optional] |
| **accessToken** | **String**| The access token used for authentication with external providers. | [optional] |
| **codeOAuth** | **String**| The authorization code used for obtaining OAuth tokens. | [optional] |
| **statistics** | **Boolean**|  | [optional] |

### Return type

[**PortalListResponseDto**](PortalListResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        String portalName = "myportal"; // String | The portal name.
        Integer tenantId = 1; // Integer | The tenant ID.
        String affiliateId = "af123456"; // String | The affiliate ID.
        String partnerId = "partner123"; // String | The partner ID.
        String campaign = "personal"; // String | The portal campaign.
        String firstName = "John"; // String | The first name of the portal owner.
        String email = "john.doe@example.com"; // String | The email address of the portal owner.
        Integer industry = 0; // Integer | The tenant industry.
        String language = "en-US"; // String | The portal language.
        String lastName = "Doe"; // String | The last name of the portal owner.
        String module = "files"; // String | The name for the storage module to be configured.
        String password = "yourPassword1!"; // String | The password of the portal owner.
        String passwordHash = "VGhpcyBpcyBhIHRlc3Q="; // String | The password hash.
        String phone = "+15551234567"; // String | The phone numberr of the portal owner.
        String recaptchaResponse = "03AGdBq24rvY..."; // String | The user's response to the CAPTCHA challenge.
        RecaptchaType recaptchaType = RecaptchaType.fromValue("0"); // RecaptchaType | The type of CAPTCHA validation used.
        String region = "us-east"; // String | The portal region.
        String awsRegion = "us-east-1"; // String | The portal AWS region.
        TenantStatus status = TenantStatus.fromValue("0"); // TenantStatus | The tenant status.
        Boolean skipWelcome = false; // Boolean | Specifies whether to send the welcome email to the user or not.
        String timeZoneName = "UTC"; // String | The portal time zone name.
        Boolean spam = true; // Boolean | Specifies if the ONLYOFFICE newsletter is allowed or not.
        Boolean calls = true; // Boolean | Specifies if the calls are available for the current tenant or not.
        String appKey = "app-key-123"; // String | The application key.
        Boolean limitedAccessSpace = false; // Boolean | Specifies whether the access to the space management is limited or not.
        String thirdPartyProfile = "{\"id\":\"12345\",\"provider\":\"google\"}"; // String | The serialized third party profile.
        String provider = "google"; // String | The type of authentication provider (e.g., internal, Google, Azure).
        String accessToken = "ya29.a0AfH6SMBx..."; // String | The access token used for authentication with external providers.
        String codeOAuth = "4/0AY0e-g7..."; // String | The authorization code used for obtaining OAuth tokens.
        Boolean statistics = true; // Boolean | 
        try {
            PortalListResponseDto result = apiInstance.getPortals(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth, statistics);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#getPortals");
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
| **200** | Ok |  -  |
| **400** | A query value is longer than its limit or `email` is malformed |  -  |
| **403** | The method is available on a server installation only |  -  |
| **500** | A server failure while reading the portals or their statistics |  -  |
| **401** | Unauthorized |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## provision

> PortalRegistrationResponseDto provision(provisionPortalRequestDto)

Provision a portal with an OAuth providerRegisters a new portal and immediately configures the specified OAuth provider, so the owner can sign in  without a password. Supports any provider registered in the system.  Provider keys are matched to the consumer's managed keys by conventional suffix (clientId, clientSecret,  baseUrl, redirectUrl/redirectUri).

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/provision/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **provisionPortalRequestDto** | [**ProvisionPortalRequestDto**](ProvisionPortalRequestDto.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        ProvisionPortalRequestDto provisionPortalRequestDto = new ProvisionPortalRequestDto(); // ProvisionPortalRequestDto | 
        try {
            PortalRegistrationResponseDto result = apiInstance.provision(provisionPortalRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#provision");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, `provisionProvider` or its `name`, `clientId` or `clientSecret` is missing, `email` is empty, the provider is not a known sign-in provider, the first or last name is not a valid user name, the portal address is already taken, no free portal address could be generated, too many registrations came from this network address, the reCAPTCHA response is invalid, or `password` does not meet the password policy |  -  |
| **500** | A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered |  -  |
| **401** | Unauthorized |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## register

> PortalRegistrationResponseDto register(tenantModel)

Register a portalCreates a portal with its owner account from the request body. The answer has a sign-in link for the owner in  `reference` and the new portal in `tenant`. The call changes data. Do not repeat it. A repeated call with the  same `portalName` returns 400. The call returns 400 if a field is invalid or too long. A password that breaks  the password policy also returns 400. It also returns 400 for a taken portal name or a wrong reCAPTCHA  response. Too many registrations from one network address also return 400. If the server fails while saving  the portal or after it, the call returns 500. A portal saved before that failure stays registered.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/register/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        TenantModel tenantModel = new TenantModel(); // TenantModel | 
        try {
            PortalRegistrationResponseDto result = apiInstance.register(tenantModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#register");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, `email` is empty, the password does not meet the password policy, the first name is empty or the first and last names do not form a valid user name, the portal address is already taken, no free portal address could be generated, too many registrations came from this network address, or the reCAPTCHA response is invalid |  -  |
| **500** | A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered |  -  |
| **401** | Unauthorized |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## registerByEmail

> PortalRegistrationResponseDto registerByEmail(tenantModel)

Register a portal by emailRegisters a new portal by email with the parameters specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-email/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        TenantModel tenantModel = new TenantModel(); // TenantModel | 
        try {
            PortalRegistrationResponseDto result = apiInstance.registerByEmail(tenantModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#registerByEmail");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, `email` is empty and no third-party profile supplied one, `password` does not meet the password policy, the portal address is already taken, no free portal address could be generated, or too many registrations came from this network address |  -  |
| **500** | A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered |  -  |
| **401** | Unauthorized |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## registerByOAuth

> PortalRegistrationResponseDto registerByOAuth(tenantModel)

Register a portal by OAuthRegisters a new portal by OAuth with the parameters specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-oauth/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalRegistrationResponseDto**](PortalRegistrationResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        TenantModel tenantModel = new TenantModel(); // TenantModel | 
        try {
            PortalRegistrationResponseDto result = apiInstance.registerByOAuth(tenantModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#registerByOAuth");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, `provider` is empty, `accessToken` and `codeOAuth` are both empty, the provider returned no profile or no email address, `password` does not meet the password policy, the portal address is already taken, no free portal address could be generated, or too many registrations came from this network address |  -  |
| **500** | A server failure while saving the portal or in a step after it, such as sending the welcome email; a portal saved before the failure stays registered |  -  |
| **401** | Unauthorized |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## remove

> PortalRemovalResponseDto remove(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth)

Remove a portalDeletes a portal with a name specified in the request.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/remove/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **portalName** | **String**| The portal name. | [optional] |
| **tenantId** | **Integer**| The tenant ID. | [optional] |
| **affiliateId** | **String**| The affiliate ID. | [optional] |
| **partnerId** | **String**| The partner ID. | [optional] |
| **campaign** | **String**| The portal campaign. | [optional] |
| **firstName** | **String**| The first name of the portal owner. | [optional] |
| **email** | **String**| The email address of the portal owner. | [optional] |
| **industry** | **Integer**| The tenant industry. | [optional] |
| **language** | **String**| The portal language. | [optional] |
| **lastName** | **String**| The last name of the portal owner. | [optional] |
| **module** | **String**| The name for the storage module to be configured. | [optional] |
| **password** | **String**| The password of the portal owner. | [optional] |
| **passwordHash** | **String**| The password hash. | [optional] |
| **phone** | **String**| The phone numberr of the portal owner. | [optional] |
| **recaptchaResponse** | **String**| The user's response to the CAPTCHA challenge. | [optional] |
| **recaptchaType** | [**RecaptchaType**](.md)| The type of CAPTCHA validation used. | [optional] [enum: 0, 1, 2, 3] |
| **region** | **String**| The portal region. | [optional] |
| **awsRegion** | **String**| The portal AWS region. | [optional] |
| **status** | [**TenantStatus**](.md)| The tenant status. | [optional] [enum: 0, 1, 2, 3, 4, 5, 6, 7] |
| **skipWelcome** | **Boolean**| Specifies whether to send the welcome email to the user or not. | [optional] |
| **timeZoneName** | **String**| The portal time zone name. | [optional] |
| **spam** | **Boolean**| Specifies if the ONLYOFFICE newsletter is allowed or not. | [optional] |
| **calls** | **Boolean**| Specifies if the calls are available for the current tenant or not. | [optional] |
| **appKey** | **String**| The application key. | [optional] |
| **limitedAccessSpace** | **Boolean**| Specifies whether the access to the space management is limited or not. | [optional] |
| **thirdPartyProfile** | **String**| The serialized third party profile. | [optional] |
| **provider** | **String**| The type of authentication provider (e.g., internal, Google, Azure). | [optional] |
| **accessToken** | **String**| The access token used for authentication with external providers. | [optional] |
| **codeOAuth** | **String**| The authorization code used for obtaining OAuth tokens. | [optional] |

### Return type

[**PortalRemovalResponseDto**](PortalRemovalResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        String portalName = "myportal"; // String | The portal name.
        Integer tenantId = 1; // Integer | The tenant ID.
        String affiliateId = "af123456"; // String | The affiliate ID.
        String partnerId = "partner123"; // String | The partner ID.
        String campaign = "personal"; // String | The portal campaign.
        String firstName = "John"; // String | The first name of the portal owner.
        String email = "john.doe@example.com"; // String | The email address of the portal owner.
        Integer industry = 0; // Integer | The tenant industry.
        String language = "en-US"; // String | The portal language.
        String lastName = "Doe"; // String | The last name of the portal owner.
        String module = "files"; // String | The name for the storage module to be configured.
        String password = "yourPassword1!"; // String | The password of the portal owner.
        String passwordHash = "VGhpcyBpcyBhIHRlc3Q="; // String | The password hash.
        String phone = "+15551234567"; // String | The phone numberr of the portal owner.
        String recaptchaResponse = "03AGdBq24rvY..."; // String | The user's response to the CAPTCHA challenge.
        RecaptchaType recaptchaType = RecaptchaType.fromValue("0"); // RecaptchaType | The type of CAPTCHA validation used.
        String region = "us-east"; // String | The portal region.
        String awsRegion = "us-east-1"; // String | The portal AWS region.
        TenantStatus status = TenantStatus.fromValue("0"); // TenantStatus | The tenant status.
        Boolean skipWelcome = false; // Boolean | Specifies whether to send the welcome email to the user or not.
        String timeZoneName = "UTC"; // String | The portal time zone name.
        Boolean spam = true; // Boolean | Specifies if the ONLYOFFICE newsletter is allowed or not.
        Boolean calls = true; // Boolean | Specifies if the calls are available for the current tenant or not.
        String appKey = "app-key-123"; // String | The application key.
        Boolean limitedAccessSpace = false; // Boolean | Specifies whether the access to the space management is limited or not.
        String thirdPartyProfile = "{\"id\":\"12345\",\"provider\":\"google\"}"; // String | The serialized third party profile.
        String provider = "google"; // String | The type of authentication provider (e.g., internal, Google, Azure).
        String accessToken = "ya29.a0AfH6SMBx..."; // String | The access token used for authentication with external providers.
        String codeOAuth = "4/0AY0e-g7..."; // String | The authorization code used for obtaining OAuth tokens.
        try {
            PortalRemovalResponseDto result = apiInstance.remove(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#remove");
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
| **200** | Ok |  -  |
| **400** | A query value is longer than its limit or `email` is malformed, neither `portalName` nor `tenantId` is given, no portal matches them, or the portal is the last one with full space access |  -  |
| **403** | The method is available on a server installation only |  -  |
| **401** | Unauthorized |  -  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## signInToPortal

> PortalSignInResponseDto signInToPortal(tenantModel)

Sign in to the portalReturns the portals of the installation where an account has the email address and password hash of the body.  Each item has a sign-in link for that portal. With a third-party profile in the body, the call lists the portals  of that profile instead. Anyone can call it without signing in. The call changes no data and does not sign the  caller in. It counts each call as an attempt of the network address. After too many attempts, the call needs a  reCAPTCHA response. Without  one, the call returns 403. With a wrong one, it returns 401. If no portal has an account with these  credentials, the call returns 401. If `email` or `passwordHash` is empty, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/sign-in-to-portal/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **tenantModel** | [**TenantModel**](TenantModel.md)|  | [optional] |

### Return type

[**PortalSignInResponseDto**](PortalSignInResponseDto.md)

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
import org.openapitools.client.api.PortalApi;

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


        PortalApi apiInstance = new PortalApi(defaultClient);
        TenantModel tenantModel = new TenantModel(); // TenantModel | 
        try {
            PortalSignInResponseDto result = apiInstance.signInToPortal(tenantModel);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling PortalApi#signInToPortal");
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
| **200** | Ok |  -  |
| **400** | The request body cannot be read, a field is longer than its limit or `email` is malformed, or no third-party profile was resolved and `email` or `passwordHash` is empty |  -  |
| **401** | No portal has an account with this email address and password hash, or too many attempts came from this network address and the reCAPTCHA response is invalid |  -  |
| **403** | Too many attempts came from this network address and no reCAPTCHA response was sent |  -  |
| **500** | A server failure while looking up the portals |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |

