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

import org.openapitools.client.model.ActiveConnectionsWrapper;
import org.openapitools.client.model.BooleanWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StringWrapper;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class ActiveConnectionsApi extends BaseApi {

  public ActiveConnectionsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public ActiveConnectionsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get active connections
   * Returns the active connections of the calling user on this portal. Each item is an active sign-in from the last  year, except one case without a cookie. Any signed-in user can call it, including a guest. The list never shows  other users' connections, even to a DocSpace admin. The call is read-only. Items come newest first. If the  request has a portal cookie, its connection comes first. That item shows the browser, platform, IP address, and  location of this request. The `loginEvent` field holds the ID of that connection. Without the cookie, for  example with a token in the `Authorization` header, `loginEvent` is 0. Then, if the user has no active  connections, the list has one item for this request. To end one connection, pass its `id` to `PUT  api/2.0/security/activeconnections/logout/{loginEventId}`.
   *
   * REST API Reference for getAllActiveConnections Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-active-connections/
   *
   * @return ActiveConnectionsWrapper
   * @throws ApiException if fails to make API call
   */
  public ActiveConnectionsWrapper getAllActiveConnections() throws ApiException {
    return this.getAllActiveConnections(Collections.emptyMap());
  }


  /**
   * Get active connections
   * Returns the active connections of the calling user on this portal. Each item is an active sign-in from the last  year, except one case without a cookie. Any signed-in user can call it, including a guest. The list never shows  other users' connections, even to a DocSpace admin. The call is read-only. Items come newest first. If the  request has a portal cookie, its connection comes first. That item shows the browser, platform, IP address, and  location of this request. The `loginEvent` field holds the ID of that connection. Without the cookie, for  example with a token in the `Authorization` header, `loginEvent` is 0. Then, if the user has no active  connections, the list has one item for this request. To end one connection, pass its `id` to `PUT  api/2.0/security/activeconnections/logout/{loginEventId}`.
   *
   * REST API Reference for getAllActiveConnections Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-active-connections/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return ActiveConnectionsWrapper
   * @throws ApiException if fails to make API call
   */
  public ActiveConnectionsWrapper getAllActiveConnections(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/activeconnections";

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
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<ActiveConnectionsWrapper> localVarReturnType = new TypeReference<ActiveConnectionsWrapper>() {};
    return apiClient.invokeAPI(
        localVarPath,
        "GET",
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
   * Log out one connection
   * Ends one active connection of a user on this portal.  Its token and cookie stop working, and this cannot be undone.  Other connections stay open.  Take `loginEventId` from the `id` of an item of `GET api/2.0/security/activeconnections`.  The `loginEvent` field of that call shows your own connection, so you can avoid ending it.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end a connection of another user.  Other callers get 403.  The call returns `true` when it ended the connection.  It returns `false` if this portal has no such active connection or the call failed.  So a repeated call returns `false`.  To end all other connections in one call, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.
   *
   * REST API Reference for logOutActiveConnection Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-active-connection/
   *
   * @param loginEventId The sign-in to act on, by login event ID. Take it from the `id` of an item of  `GET api/2.0/security/activeconnections`, which also marks the connection the caller is using, so a client  can avoid picking its own. (required)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper logOutActiveConnection(@javax.annotation.Nonnull Integer loginEventId) throws ApiException {
    return this.logOutActiveConnection(loginEventId, Collections.emptyMap());
  }


  /**
   * Log out one connection
   * Ends one active connection of a user on this portal.  Its token and cookie stop working, and this cannot be undone.  Other connections stay open.  Take `loginEventId` from the `id` of an item of `GET api/2.0/security/activeconnections`.  The `loginEvent` field of that call shows your own connection, so you can avoid ending it.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end a connection of another user.  Other callers get 403.  The call returns `true` when it ended the connection.  It returns `false` if this portal has no such active connection or the call failed.  So a repeated call returns `false`.  To end all other connections in one call, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.
   *
   * REST API Reference for logOutActiveConnection Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-active-connection/
   *
   * @param loginEventId The sign-in to act on, by login event ID. Take it from the `id` of an item of  `GET api/2.0/security/activeconnections`, which also marks the connection the caller is using, so a client  can avoid picking its own. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper logOutActiveConnection(@javax.annotation.Nonnull Integer loginEventId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'loginEventId' is set
    if (loginEventId == null) {
      throw new ApiException(400, "Missing the required parameter 'loginEventId' when calling logOutActiveConnection");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/activeconnections/logout/{loginEventId}"
      .replaceAll("\\{" + "loginEventId" + "\\}", apiClient.escapeString(apiClient.parameterToString(loginEventId)));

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
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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

  /**
   * Log out and reset password
   * Ends all active connections of the calling user and returns a link to set a new password.  Use it after a suspicious sign-in.  Any signed-in user can call it for their own account, including a guest.  To end the connections of another user, use `PUT api/2.0/security/activeconnections/logoutall/{userId}`.  Every token and cookie issued to the user before the call stops working.  This cannot be undone.  The response sets a new auth cookie, so a cookie-based caller stays signed in.  The call does not change the password or email the link.  The link opens the page that sets the new password through `PUT api/2.0/people/{userId}/password`.  You can repeat the call, but each call makes the earlier link invalid.  Repeat it with the new cookie, not with the first token.  If the call fails, it still returns 200 with an empty result, so call it again.
   *
   * REST API Reference for logOutAllActiveConnectionsChangePassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-change-password/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper logOutAllActiveConnectionsChangePassword() throws ApiException {
    return this.logOutAllActiveConnectionsChangePassword(Collections.emptyMap());
  }


  /**
   * Log out and reset password
   * Ends all active connections of the calling user and returns a link to set a new password.  Use it after a suspicious sign-in.  Any signed-in user can call it for their own account, including a guest.  To end the connections of another user, use `PUT api/2.0/security/activeconnections/logoutall/{userId}`.  Every token and cookie issued to the user before the call stops working.  This cannot be undone.  The response sets a new auth cookie, so a cookie-based caller stays signed in.  The call does not change the password or email the link.  The link opens the page that sets the new password through `PUT api/2.0/people/{userId}/password`.  You can repeat the call, but each call makes the earlier link invalid.  Repeat it with the new cookie, not with the first token.  If the call fails, it still returns 200 with an empty result, so call it again.
   *
   * REST API Reference for logOutAllActiveConnectionsChangePassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-change-password/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper logOutAllActiveConnectionsChangePassword(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/activeconnections/logoutallchangepassword";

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
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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

  /**
   * Log out a user everywhere
   * Ends all active connections of one portal user.  Every token and cookie issued to that user before the call stops working.  This cannot be undone.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end the connections of another user.  Other callers get 403.  You can repeat the call.  A user with no connections, or an unknown ID, also returns 200.  The response has no body.  If callers end their own connections, the response sets a new auth cookie, so they stay signed in.  The account stays active, and the password stays valid.  To keep the current connection, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.
   *
   * REST API Reference for logOutAllActiveConnectionsForUser Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-for-user/
   *
   * @param userId The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. Acting on an account  other than the caller's own generally needs administrator rights. (required)
   * @throws ApiException if fails to make API call
   */
  public void logOutAllActiveConnectionsForUser(@javax.annotation.Nonnull UUID userId) throws ApiException {
    this.logOutAllActiveConnectionsForUser(userId, Collections.emptyMap());
  }


  /**
   * Log out a user everywhere
   * Ends all active connections of one portal user.  Every token and cookie issued to that user before the call stops working.  This cannot be undone.  Any signed-in user can end their own connections, including a guest.  Only a DocSpace admin can end the connections of another user.  Other callers get 403.  You can repeat the call.  A user with no connections, or an unknown ID, also returns 200.  The response has no body.  If callers end their own connections, the response sets a new auth cookie, so they stay signed in.  The account stays active, and the password stays valid.  To keep the current connection, use `PUT api/2.0/security/activeconnections/logoutallexceptthis`.
   *
   * REST API Reference for logOutAllActiveConnectionsForUser Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-active-connections-for-user/
   *
   * @param userId The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. Acting on an account  other than the caller's own generally needs administrator rights. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void logOutAllActiveConnectionsForUser(@javax.annotation.Nonnull UUID userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling logOutAllActiveConnectionsForUser");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/activeconnections/logoutall/{userId}"
      .replaceAll("\\{" + "userId" + "\\}", apiClient.escapeString(apiClient.parameterToString(userId)));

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
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    apiClient.invokeAPI(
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
        null
    );
  }

  /**
   * Log out other connections
   * Ends all active connections of the calling user except the connection of this request.  Any signed-in user can call it, including a guest.  The call keeps the connection in the portal cookie of the request.  Without the cookie, for example with a token in the `Authorization` header, it ends every connection.  To see which connection stays, first read `loginEvent` of `GET api/2.0/security/activeconnections`.  The tokens and cookies of the ended connections stop working.  This cannot be undone, but you can repeat the call.  It returns the display name of the calling user.  If the call fails, it still returns 200 with an empty result.  Then you cannot tell which connections it ended.
   *
   * REST API Reference for logOutAllExceptThisConnection Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-except-this-connection/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper logOutAllExceptThisConnection() throws ApiException {
    return this.logOutAllExceptThisConnection(Collections.emptyMap());
  }


  /**
   * Log out other connections
   * Ends all active connections of the calling user except the connection of this request.  Any signed-in user can call it, including a guest.  The call keeps the connection in the portal cookie of the request.  Without the cookie, for example with a token in the `Authorization` header, it ends every connection.  To see which connection stays, first read `loginEvent` of `GET api/2.0/security/activeconnections`.  The tokens and cookies of the ended connections stop working.  This cannot be undone, but you can repeat the call.  It returns the display name of the calling user.  If the call fails, it still returns 200 with an empty result.  Then you cannot tell which connections it ended.
   *
   * REST API Reference for logOutAllExceptThisConnection Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/log-out-all-except-this-connection/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper logOutAllExceptThisConnection(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/activeconnections/logoutallexceptthis";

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
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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
