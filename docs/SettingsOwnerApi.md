# docspace-api-sdk.org.openapitools.client.api.OwnerApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**sendOwnerChangeInstructions**](SettingsOwnerApi.md#sendOwnerChangeInstructions) | **POST** /api/2.0/settings/owner | Start the portal owner change |
| [**updatePortalOwner**](SettingsOwnerApi.md#updatePortalOwner) | **PUT** /api/2.0/settings/owner | Confirm the portal owner change |



## sendOwnerChangeInstructions

> OwnerChangeInstructionsWrapper sendOwnerChangeInstructions(ownerIdSettingsRequestDto)

Start the portal owner changeStarts moving the portal to another owner. The portal sends a confirmation letter to the portal owner's email  address. Ownership moves only after `PUT api/2.0/settings/owner` with the link from this letter. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A DocSpace  admin who is not the portal owner gets 200 with `status` 0 and a refusal text. The call also returns `status` 0  for an unknown or inactive new owner. So read `status`, not the HTTP code. On success, `status` is 1. The  `message` then shows the owner's address as an HTML `mailto:` link. Do not repeat the call. Each successful call  sends a new letter with a new link. Earlier links keep working until ownership moves. A link works for seven days  by default. The call returns 400 if `ownerId` is missing or the owner's email address is not confirmed. To check  the address, read `activationStatus` from `GET api/2.0/people/@self`. It also returns 403 if the new owner is a  guest. To change a user type instead, use `PUT api/2.0/people/type/{type}`.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/send-owner-change-instructions/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **ownerIdSettingsRequestDto** | [**OwnerIdSettingsRequestDto**](OwnerIdSettingsRequestDto.md)|  | [optional] |

### Return type

[**OwnerChangeInstructionsWrapper**](OwnerChangeInstructionsWrapper.md)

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
import org.openapitools.client.api.OwnerApi;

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


        OwnerApi apiInstance = new OwnerApi(defaultClient);
        OwnerIdSettingsRequestDto ownerIdSettingsRequestDto = new OwnerIdSettingsRequestDto(); // OwnerIdSettingsRequestDto | 
        try {
            OwnerChangeInstructionsWrapper result = apiInstance.sendOwnerChangeInstructions(ownerIdSettingsRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OwnerApi#sendOwnerChangeInstructions");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The outcome of the request: `status` 1 with the address the instructions were sent to, or `status` 0 with a localized refusal when the transfer cannot be started |  * X-RateLimit-Limit -  <br>  * X-RateLimit-Remaining -  <br>  * X-RateLimit-Reset -  <br>  |
| **400** | The request body cannot be read or has no `ownerId`, or the portal owner's own email address has not been confirmed yet, so no instructions can be sent |  -  |
| **403** | The caller does not hold the portal-settings right of a DocSpace administrator, or the user named as the new owner is a guest |  -  |
| **401** | Unauthorized |  -  |
| **429** | Too Many Requests. |  * Retry-After -  <br>  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## updatePortalOwner

> updatePortalOwner(ownerIdSettingsRequestDto)

Confirm the portal owner changeCompletes the portal owner change that `POST api/2.0/settings/owner` started. The user in `ownerId` becomes the  portal owner. Sign the request with the confirmation link from that letter, not with a session. A signed-in  caller without this link gets 403, even the portal owner. A caller with neither a session nor this link gets  401. Pass the link's `type`, `key`, `uid`, and `encemail` parameters in the `confirm` header. An invalid or  expired link returns 401. A link expires after seven days by default. It also becomes invalid when its address  no longer belongs to the portal owner. A deleted or disabled `uid` account has the same effect. To check that  the link still works, use `POST api/2.0/authentication/confirm`. The call changes data, and a repeated call with  the same link returns 401. If the new owner is not a DocSpace admin yet, the call makes them one first. The  previous owner keeps their account and role but loses the owner's rights. The call returns no body. To read the  new `ownerId`, use `GET api/2.0/settings` as a signed-in user. After this call, a new transfer needs the new  owner. If no user has the ID in `ownerId`, the call returns 404. If the new owner is a guest or not active, the  call returns 403. It also returns 403 if the `encemail` of the link does not name the portal owner. If  promoting the new owner needs a paid seat that the portal lacks, the call returns 402. It also returns 402 in  that case if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Then ownership does  not move. Without `ownerId`, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/update-portal-owner/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **ownerIdSettingsRequestDto** | [**OwnerIdSettingsRequestDto**](OwnerIdSettingsRequestDto.md)|  | [optional] |

### Return type

null (empty response body)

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
import org.openapitools.client.api.OwnerApi;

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


        OwnerApi apiInstance = new OwnerApi(defaultClient);
        OwnerIdSettingsRequestDto ownerIdSettingsRequestDto = new OwnerIdSettingsRequestDto(); // OwnerIdSettingsRequestDto | 
        try {
            apiInstance.updatePortalOwner(ownerIdSettingsRequestDto);
        } catch (ApiException e) {
            System.err.println("Exception when calling OwnerApi#updatePortalOwner");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The portal owner has been changed to the user named in the request |  * X-RateLimit-Limit -  <br>  * X-RateLimit-Remaining -  <br>  * X-RateLimit-Reset -  <br>  |
| **400** | The request body cannot be read or has no `ownerId` |  -  |
| **401** | The caller is not signed in and sent no owner change link, or the link is invalid or expired, its address no longer belongs to the portal owner, or its `uid` account is deleted or disabled |  -  |
| **402** | The user named as the new owner is a regular user, and promoting them to DocSpace administrator needs a paid seat the portal has run out of, or the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows |  -  |
| **403** | The caller is signed in but sent no owner change link, whatever their role, or sent a valid confirmation link of another type; the user in `ownerId` is a guest or not active; or the `encemail` of the link does not name the portal owner |  -  |
| **404** | No user has the ID in `ownerId` |  -  |
| **429** | Too Many Requests. |  * Retry-After -  <br>  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |

