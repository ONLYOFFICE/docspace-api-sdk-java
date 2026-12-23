/*
 * (c) Copyright Ascensio System SIA 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.openapitools.client.api.Security;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.FirebaseDeviceWrapper;
import org.openapitools.client.model.FirebaseRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class FirebaseApi extends BaseApi {

  public FirebaseApi() {
    super(Configuration.getDefaultApiClient());
  }

  public FirebaseApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Register a push device
   * Registers a mobile device of the calling user for push notifications of the Documents app. First get the  device's Firebase token on the device. The call stores the token with the initial `isSubscribed` state. Any  signed-in user can call it, including a guest. Each registration belongs to the caller and the current portal.  The call changes data, and you can repeat it with the same body. If the token is already registered, the call  returns the stored registration unchanged. It then ignores `isSubscribed`. To turn an existing registration on  or off, use `PUT api/2.0/settings/push/docsubscribe`. In the response, `application` is always `doc`. Only a  subscribed device gets room activity messages, such as an invitation to a room or a new document. The  installation also needs Firebase credentials to send them. If `firebaseDeviceToken` is longer than 255  characters, the call returns 400.
   *
   * REST API Reference for docRegisterPusnNotificationDevice Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/doc-register-pusn-notification-device/
   *
   * @param firebaseRequestDto  (optional)
   * @return FirebaseDeviceWrapper
   * @throws ApiException if fails to make API call
   */
  public FirebaseDeviceWrapper docRegisterPusnNotificationDevice(@javax.annotation.Nullable FirebaseRequestDto firebaseRequestDto) throws ApiException {
    return this.docRegisterPusnNotificationDevice(firebaseRequestDto, Collections.emptyMap());
  }


  /**
   * Register a push device
   * Registers a mobile device of the calling user for push notifications of the Documents app. First get the  device's Firebase token on the device. The call stores the token with the initial `isSubscribed` state. Any  signed-in user can call it, including a guest. Each registration belongs to the caller and the current portal.  The call changes data, and you can repeat it with the same body. If the token is already registered, the call  returns the stored registration unchanged. It then ignores `isSubscribed`. To turn an existing registration on  or off, use `PUT api/2.0/settings/push/docsubscribe`. In the response, `application` is always `doc`. Only a  subscribed device gets room activity messages, such as an invitation to a room or a new document. The  installation also needs Firebase credentials to send them. If `firebaseDeviceToken` is longer than 255  characters, the call returns 400.
   *
   * REST API Reference for docRegisterPusnNotificationDevice Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/doc-register-pusn-notification-device/
   *
   * @param firebaseRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FirebaseDeviceWrapper
   * @throws ApiException if fails to make API call
   */
  public FirebaseDeviceWrapper docRegisterPusnNotificationDevice(@javax.annotation.Nullable FirebaseRequestDto firebaseRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = firebaseRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/push/docregisterdevice";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<FirebaseDeviceWrapper> localVarReturnType = new TypeReference<FirebaseDeviceWrapper>() {};
    return apiClient.invokeAPI(
        localVarPath,
        "POST",
        localVarQueryParams,
        localVarCollectionQueryParams,
        localVarQueryStringJoiner.toString(),
        localVarPostBody,
        localVarHeaderParams,
        localVarCookieParams,
        localVarFormParams,
        localVarAccept,
        localVarContentType,
        localVarAuthNames,
        localVarReturnType
    );
  }

  /**
   * Set push subscription
   * Changes the push subscription of one registered device of the calling user in the Documents app. Send the  device's Firebase token with `isSubscribed` true to turn notifications on, or false to turn them off. First  register the device with `POST api/2.0/settings/push/docregisterdevice`. Any signed-in user can call it,  including a guest. The call matches only registrations of the caller on the current portal. It changes only  the subscription state, never the token. The call changes data, and you can repeat it with the same body. It  returns the updated registration. An empty response means that no registration of the caller has this token.  Then nothing changes, so register the device and call again. A device that is turned off keeps its token but  gets no messages. Other devices of the same account do not change. The kinds of notification an account gets  are a separate setting, returned by `GET api/2.0/settings/notification/{type}`. If the request body cannot be  read, the call returns 400.
   *
   * REST API Reference for subscribeDocumentsPushNotification Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/subscribe-documents-push-notification/
   *
   * @param firebaseRequestDto  (optional)
   * @return FirebaseDeviceWrapper
   * @throws ApiException if fails to make API call
   */
  public FirebaseDeviceWrapper subscribeDocumentsPushNotification(@javax.annotation.Nullable FirebaseRequestDto firebaseRequestDto) throws ApiException {
    return this.subscribeDocumentsPushNotification(firebaseRequestDto, Collections.emptyMap());
  }


  /**
   * Set push subscription
   * Changes the push subscription of one registered device of the calling user in the Documents app. Send the  device's Firebase token with `isSubscribed` true to turn notifications on, or false to turn them off. First  register the device with `POST api/2.0/settings/push/docregisterdevice`. Any signed-in user can call it,  including a guest. The call matches only registrations of the caller on the current portal. It changes only  the subscription state, never the token. The call changes data, and you can repeat it with the same body. It  returns the updated registration. An empty response means that no registration of the caller has this token.  Then nothing changes, so register the device and call again. A device that is turned off keeps its token but  gets no messages. Other devices of the same account do not change. The kinds of notification an account gets  are a separate setting, returned by `GET api/2.0/settings/notification/{type}`. If the request body cannot be  read, the call returns 400.
   *
   * REST API Reference for subscribeDocumentsPushNotification Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/subscribe-documents-push-notification/
   *
   * @param firebaseRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FirebaseDeviceWrapper
   * @throws ApiException if fails to make API call
   */
  public FirebaseDeviceWrapper subscribeDocumentsPushNotification(@javax.annotation.Nullable FirebaseRequestDto firebaseRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = firebaseRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/push/docsubscribe";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<FirebaseDeviceWrapper> localVarReturnType = new TypeReference<FirebaseDeviceWrapper>() {};
    return apiClient.invokeAPI(
        localVarPath,
        "PUT",
        localVarQueryParams,
        localVarCollectionQueryParams,
        localVarQueryStringJoiner.toString(),
        localVarPostBody,
        localVarHeaderParams,
        localVarCookieParams,
        localVarFormParams,
        localVarAccept,
        localVarContentType,
        localVarAuthNames,
        localVarReturnType
    );
  }

  @Override
  public <T> T invokeAPI(String url, String method, Object request, TypeReference<T> returnType, Map<String, String> additionalHeaders) throws ApiException {
    String localVarPath = url.replace(apiClient.getBaseURL(), "");
    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarHeaderParams.putAll(additionalHeaders);

    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    return apiClient.invokeAPI(
      localVarPath,
        method,
        localVarQueryParams,
        localVarCollectionQueryParams,
        localVarQueryStringJoiner.toString(),
        request,
        localVarHeaderParams,
        localVarCookieParams,
        localVarFormParams,
        localVarAccept,
        localVarContentType,
        localVarAuthNames,
        returnType
    );
  }
}
