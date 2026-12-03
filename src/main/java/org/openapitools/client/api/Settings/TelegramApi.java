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

package org.openapitools.client.api.Settings;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.BooleanWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StringWrapper;
import org.openapitools.client.model.TelegramStatusWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class TelegramApi extends BaseApi {

  public TelegramApi() {
    super(Configuration.getDefaultApiClient());
  }

  public TelegramApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Check the Telegram connection
   * Returns whether the current user's account is linked to the portal's Telegram bot. Linking needs a bot that  `POST api/2.0/settings/authservice` configures for the portal. Any signed-in user can call it, including a  guest. The call is read-only and covers only the caller's own account. The `status` field is `unlinked`,  `linked`, or `linking`. The value `linking` means the user got a registration link but has not opened it in  Telegram yet. This state ends when the user opens the link or the link expires. The `username` field is  filled only when `status` is `linked`. To start linking, use `GET api/2.0/settings/telegram/link`. To remove  a link, use `DELETE api/2.0/settings/telegram/link`.
   *
   * REST API Reference for checkTelegram Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-telegram/
   *
   * @return TelegramStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public TelegramStatusWrapper checkTelegram() throws ApiException {
    return this.checkTelegram(Collections.emptyMap());
  }


  /**
   * Check the Telegram connection
   * Returns whether the current user's account is linked to the portal's Telegram bot. Linking needs a bot that  `POST api/2.0/settings/authservice` configures for the portal. Any signed-in user can call it, including a  guest. The call is read-only and covers only the caller's own account. The `status` field is `unlinked`,  `linked`, or `linking`. The value `linking` means the user got a registration link but has not opened it in  Telegram yet. This state ends when the user opens the link or the link expires. The `username` field is  filled only when `status` is `linked`. To start linking, use `GET api/2.0/settings/telegram/link`. To remove  a link, use `DELETE api/2.0/settings/telegram/link`.
   *
   * REST API Reference for checkTelegram Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-telegram/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TelegramStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public TelegramStatusWrapper checkTelegram(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/telegram/check";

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

    TypeReference<TelegramStatusWrapper> localVarReturnType = new TypeReference<TelegramStatusWrapper>() {};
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
   * Get the Telegram link
   * Returns the personal `t.me` link that connects the current user's account to the portal's Telegram bot. After  linking, the portal can send the user notifications in Telegram. Linking needs a bot that  `POST api/2.0/settings/authservice` configures for the portal. Without a bot name, the call returns an empty  link. Any signed-in user can call it, including a guest. The call changes data. If the user has no valid registration token, it issues a new one. A repeated call  returns the same link while the token is valid. The token expires in 20 minutes by default. After that, call  this operation again for a new link. The user completes linking by opening the link in Telegram. Then poll  `GET api/2.0/settings/telegram/check` until `status` is `linked`. To remove a link, use  `DELETE api/2.0/settings/telegram/link`.
   *
   * REST API Reference for linkTelegram Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-telegram/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper linkTelegram() throws ApiException {
    return this.linkTelegram(Collections.emptyMap());
  }


  /**
   * Get the Telegram link
   * Returns the personal `t.me` link that connects the current user's account to the portal's Telegram bot. After  linking, the portal can send the user notifications in Telegram. Linking needs a bot that  `POST api/2.0/settings/authservice` configures for the portal. Without a bot name, the call returns an empty  link. Any signed-in user can call it, including a guest. The call changes data. If the user has no valid registration token, it issues a new one. A repeated call  returns the same link while the token is valid. The token expires in 20 minutes by default. After that, call  this operation again for a new link. The user completes linking by opening the link in Telegram. Then poll  `GET api/2.0/settings/telegram/check` until `status` is `linked`. To remove a link, use  `DELETE api/2.0/settings/telegram/link`.
   *
   * REST API Reference for linkTelegram Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-telegram/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper linkTelegram(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/telegram/link";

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
   * Unlink Telegram
   * Deletes the link between the current user's account and the portal's Telegram bot. After this call, the  portal no longer sends the user notifications in Telegram. Any signed-in user can call it, including a guest.  The call deletes only the caller's own link, and other members keep theirs. The call changes data, and you can  repeat it. It returns `true` both when it deleted a link and when there was none. The chat stays in the user's  Telegram. The bot settings of the portal and the other notification channels do not change. To list the channels of the portal, use `GET api/2.0/settings/notification/channels`. To link the  account again, use `GET api/2.0/settings/telegram/link`.
   *
   * REST API Reference for unlinkTelegram Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-telegram/
   *
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper unlinkTelegram() throws ApiException {
    return this.unlinkTelegram(Collections.emptyMap());
  }


  /**
   * Unlink Telegram
   * Deletes the link between the current user's account and the portal's Telegram bot. After this call, the  portal no longer sends the user notifications in Telegram. Any signed-in user can call it, including a guest.  The call deletes only the caller's own link, and other members keep theirs. The call changes data, and you can  repeat it. It returns `true` both when it deleted a link and when there was none. The chat stays in the user's  Telegram. The bot settings of the portal and the other notification channels do not change. To list the channels of the portal, use `GET api/2.0/settings/notification/channels`. To link the  account again, use `GET api/2.0/settings/telegram/link`.
   *
   * REST API Reference for unlinkTelegram Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-telegram/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper unlinkTelegram(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/telegram/link";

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
        "DELETE",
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
