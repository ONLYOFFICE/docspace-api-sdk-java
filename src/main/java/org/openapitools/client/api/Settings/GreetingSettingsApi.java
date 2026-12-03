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
import org.openapitools.client.model.GreetingSettingsRequestDto;
import org.openapitools.client.model.StringWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class GreetingSettingsApi extends BaseApi {

  public GreetingSettingsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public GreetingSettingsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get greeting settings
   * Returns the greeting title of the current portal as a plain string. The portal shows it as the welcome heading  on the sign-in page and keeps it as the portal name. Any signed-in user can call it, including a guest. The  call is read-only. The answer is never empty. If the portal has no title, the call returns the built-in  default caption in the language of the caller. So the answer cannot tell a saved title from the  default one. To check that, use `GET api/2.0/settings/greetingsettings/isdefault`. The `greetingSettings`  field of `GET api/2.0/settings` has the same string. The title is not the portal address or the white-label  logo text. To read the logo text, use `GET api/2.0/settings/whitelabel/logotext`.
   *
   * REST API Reference for getGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-greeting-settings/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getGreetingSettings() throws ApiException {
    return this.getGreetingSettings(Collections.emptyMap());
  }


  /**
   * Get greeting settings
   * Returns the greeting title of the current portal as a plain string. The portal shows it as the welcome heading  on the sign-in page and keeps it as the portal name. Any signed-in user can call it, including a guest. The  call is read-only. The answer is never empty. If the portal has no title, the call returns the built-in  default caption in the language of the caller. So the answer cannot tell a saved title from the  default one. To check that, use `GET api/2.0/settings/greetingsettings/isdefault`. The `greetingSettings`  field of `GET api/2.0/settings` has the same string. The title is not the portal address or the white-label  logo text. To read the logo text, use `GET api/2.0/settings/whitelabel/logotext`.
   *
   * REST API Reference for getGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-greeting-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getGreetingSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/greetingsettings";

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
   * Check the default greeting settings
   * Returns whether the current portal shows the built-in greeting caption instead of a title of its own. Any  signed-in user can call it, including a guest. The call is read-only. It returns `true` while the portal  stores no title, and `false` after a non-empty title is saved. The portal stores no title after an empty  `title` is saved. It also stores none after `POST api/2.0/settings/greetingsettings/restore` if the  installation configures no portal name. For a missing title, `GET api/2.0/settings/greetingsettings` returns  the default caption. So only this call tells the default greeting from a custom title with the same words.  The answer covers only the greeting title. To check the white-label logos and logo text, use  `GET api/2.0/settings/whitelabel/logos/isdefault` and `GET api/2.0/settings/whitelabel/logotext/isdefault`.
   *
   * REST API Reference for getIsDefaultGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-greeting-settings/
   *
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getIsDefaultGreetingSettings() throws ApiException {
    return this.getIsDefaultGreetingSettings(Collections.emptyMap());
  }


  /**
   * Check the default greeting settings
   * Returns whether the current portal shows the built-in greeting caption instead of a title of its own. Any  signed-in user can call it, including a guest. The call is read-only. It returns `true` while the portal  stores no title, and `false` after a non-empty title is saved. The portal stores no title after an empty  `title` is saved. It also stores none after `POST api/2.0/settings/greetingsettings/restore` if the  installation configures no portal name. For a missing title, `GET api/2.0/settings/greetingsettings` returns  the default caption. So only this call tells the default greeting from a custom title with the same words.  The answer covers only the greeting title. To check the white-label logos and logo text, use  `GET api/2.0/settings/whitelabel/logos/isdefault` and `GET api/2.0/settings/whitelabel/logotext/isdefault`.
   *
   * REST API Reference for getIsDefaultGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-greeting-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getIsDefaultGreetingSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/greetingsettings/isdefault";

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
   * Restore the greeting settings
   * Resets the greeting title of the current portal to the portal name configured for the installation. If the  installation configures no name, the stored title becomes empty. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the change  applies immediately to every user of the portal. You can repeat it, and a second call changes nothing. It  returns the title in force after the reset. For an empty title, it returns the localized default caption.  Then `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. The call does not reset the portal  logos or the white-label logo text. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore` and  `PUT api/2.0/settings/whitelabel/logotext/restore`. To set a custom title, use  `POST api/2.0/settings/greetingsettings`.
   *
   * REST API Reference for restoreGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-greeting-settings/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper restoreGreetingSettings() throws ApiException {
    return this.restoreGreetingSettings(Collections.emptyMap());
  }


  /**
   * Restore the greeting settings
   * Resets the greeting title of the current portal to the portal name configured for the installation. If the  installation configures no name, the stored title becomes empty. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the change  applies immediately to every user of the portal. You can repeat it, and a second call changes nothing. It  returns the title in force after the reset. For an empty title, it returns the localized default caption.  Then `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. The call does not reset the portal  logos or the white-label logo text. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore` and  `PUT api/2.0/settings/whitelabel/logotext/restore`. To set a custom title, use  `POST api/2.0/settings/greetingsettings`.
   *
   * REST API Reference for restoreGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-greeting-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper restoreGreetingSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/greetingsettings/restore";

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
   * Save the greeting settings
   * Replaces the greeting title of the current portal with `title` and stores it as the portal name. An empty  `title` clears the title. Then the portal shows the built-in default caption, and  `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the new  title applies immediately to every user of the portal. You can repeat it with the same body. On a free or  trial cloud plan, the call checks the title against the character rule of the installation. A paid cloud plan  and a server installation skip this check. The call returns a localized confirmation message, not the stored  title. To read the title, use `GET api/2.0/settings/greetingsettings`. The call returns 400 if `title` is  missing, too long, or breaks the character rule.
   *
   * REST API Reference for saveGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-greeting-settings/
   *
   * @param greetingSettingsRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper saveGreetingSettings(@javax.annotation.Nullable GreetingSettingsRequestDto greetingSettingsRequestDto) throws ApiException {
    return this.saveGreetingSettings(greetingSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the greeting settings
   * Replaces the greeting title of the current portal with `title` and stores it as the portal name. An empty  `title` clears the title. Then the portal shows the built-in default caption, and  `GET api/2.0/settings/greetingsettings/isdefault` returns `true`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and the new  title applies immediately to every user of the portal. You can repeat it with the same body. On a free or  trial cloud plan, the call checks the title against the character rule of the installation. A paid cloud plan  and a server installation skip this check. The call returns a localized confirmation message, not the stored  title. To read the title, use `GET api/2.0/settings/greetingsettings`. The call returns 400 if `title` is  missing, too long, or breaks the character rule.
   *
   * REST API Reference for saveGreetingSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-greeting-settings/
   *
   * @param greetingSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper saveGreetingSettings(@javax.annotation.Nullable GreetingSettingsRequestDto greetingSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = greetingSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/greetingsettings";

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

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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
