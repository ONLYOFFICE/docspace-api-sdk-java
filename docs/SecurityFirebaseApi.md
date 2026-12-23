# docspace-api-sdk.org.openapitools.client.api.FirebaseApi

All URIs are relative to *https://your-docspace.onlyoffice.com*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**docRegisterPusnNotificationDevice**](SecurityFirebaseApi.md#docRegisterPusnNotificationDevice) | **POST** /api/2.0/settings/push/docregisterdevice | Register a push device |
| [**subscribeDocumentsPushNotification**](SecurityFirebaseApi.md#subscribeDocumentsPushNotification) | **PUT** /api/2.0/settings/push/docsubscribe | Set push subscription |



## docRegisterPusnNotificationDevice

> FirebaseDeviceWrapper docRegisterPusnNotificationDevice(firebaseRequestDto)

Register a push deviceRegisters a mobile device of the calling user for push notifications of the Documents app. First get the  device's Firebase token on the device. The call stores the token with the initial `isSubscribed` state. Any  signed-in user can call it, including a guest. Each registration belongs to the caller and the current portal.  The call changes data, and you can repeat it with the same body. If the token is already registered, the call  returns the stored registration unchanged. It then ignores `isSubscribed`. To turn an existing registration on  or off, use `PUT api/2.0/settings/push/docsubscribe`. In the response, `application` is always `doc`. Only a  subscribed device gets room activity messages, such as an invitation to a room or a new document. The  installation also needs Firebase credentials to send them. If `firebaseDeviceToken` is longer than 255  characters, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/doc-register-pusn-notification-device/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **firebaseRequestDto** | [**FirebaseRequestDto**](FirebaseRequestDto.md)|  | [optional] |

### Return type

[**FirebaseDeviceWrapper**](FirebaseDeviceWrapper.md)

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
import org.openapitools.client.api.FirebaseApi;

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


        FirebaseApi apiInstance = new FirebaseApi(defaultClient);
        FirebaseRequestDto firebaseRequestDto = new FirebaseRequestDto(); // FirebaseRequestDto | 
        try {
            FirebaseDeviceWrapper result = apiInstance.docRegisterPusnNotificationDevice(firebaseRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FirebaseApi#docRegisterPusnNotificationDevice");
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
| **200** | The stored device registration of the calling user, with the Firebase token, the `doc` application and the subscription state as they are kept |  * X-RateLimit-Limit -  <br>  * X-RateLimit-Remaining -  <br>  * X-RateLimit-Reset -  <br>  |
| **400** | The request body cannot be read, or `firebaseDeviceToken` is longer than 255 characters |  -  |
| **401** | Unauthorized |  -  |
| **429** | Too Many Requests. |  * Retry-After -  <br>  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |


## subscribeDocumentsPushNotification

> FirebaseDeviceWrapper subscribeDocumentsPushNotification(firebaseRequestDto)

Set push subscriptionChanges the push subscription of one registered device of the calling user in the Documents app. Send the  device's Firebase token with `isSubscribed` true to turn notifications on, or false to turn them off. First  register the device with `POST api/2.0/settings/push/docregisterdevice`. Any signed-in user can call it,  including a guest. The call matches only registrations of the caller on the current portal. It changes only  the subscription state, never the token. The call changes data, and you can repeat it with the same body. It  returns the updated registration. An empty response means that no registration of the caller has this token.  Then nothing changes, so register the device and call again. A device that is turned off keeps its token but  gets no messages. Other devices of the same account do not change. The kinds of notification an account gets  are a separate setting, returned by `GET api/2.0/settings/notification/{type}`. If the request body cannot be  read, the call returns 400.

For more information, see [api.onlyoffice.com](https://api.onlyoffice.com/docspace/api-backend/usage-api/subscribe-documents-push-notification/).

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **firebaseRequestDto** | [**FirebaseRequestDto**](FirebaseRequestDto.md)|  | [optional] |

### Return type

[**FirebaseDeviceWrapper**](FirebaseDeviceWrapper.md)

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
import org.openapitools.client.api.FirebaseApi;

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


        FirebaseApi apiInstance = new FirebaseApi(defaultClient);
        FirebaseRequestDto firebaseRequestDto = new FirebaseRequestDto(); // FirebaseRequestDto | 
        try {
            FirebaseDeviceWrapper result = apiInstance.subscribeDocumentsPushNotification(firebaseRequestDto);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FirebaseApi#subscribeDocumentsPushNotification");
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
| **200** | The device registration as it stands after the change, or an empty response when no registration of the calling user carries the token that was sent |  * X-RateLimit-Limit -  <br>  * X-RateLimit-Remaining -  <br>  * X-RateLimit-Reset -  <br>  |
| **400** | The request body cannot be read |  -  |
| **401** | Unauthorized |  -  |
| **429** | Too Many Requests. |  * Retry-After -  <br>  |
| **500** | Internal Server Error. |  -  |
| **502** | Bad Gateway. Returned by the server when a service it depends on fails, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |
| **503** | Service Unavailable. Returned by the server, with a Retry-After header, when another request holds the same data, or by the reverse proxy; a response from the proxy may have an HTML body and not JSON. |  -  |

