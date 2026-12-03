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

package org.openapitools.client.api.Apps;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.AppArrayWrapper;
import org.openapitools.client.model.AppWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.JsonValueWrapper;
import org.openapitools.client.model.SetAppEnabledRequest;
import org.openapitools.client.model.SetAppSettingsRequest;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class AppsApi extends BaseApi {

  public AppsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public AppsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get an app
   * Returns one portal application with its state on the current portal. An application is a feature module that  the portal can turn on and configure, such as `ai-rooms` or `docs-cloud`. Take the identifier from  `GET api/2.0/apps`. It is case-sensitive. Any signed-in user can call it. The call is read-only. The `settings`  field is empty until the portal saves settings for the application. To read only the settings, use  `GET api/2.0/apps/{id}/settings`. If the installation has no application with this identifier, the call  returns 404.
   *
   * REST API Reference for get Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get/
   *
   * @param id The application to read, by the identifier `GET api/2.0/apps` reports - one of the feature modules the portal  can turn on, such as `ai-room` or `docs-cloud`. An identifier not declared in the installation configuration  answers 404, which is also how a caller learns that an application does not exist here. (required)
   * @return AppWrapper
   * @throws ApiException if fails to make API call
   */
  public AppWrapper get(@javax.annotation.Nonnull String id) throws ApiException {
    return this.get(id, Collections.emptyMap());
  }


  /**
   * Get an app
   * Returns one portal application with its state on the current portal. An application is a feature module that  the portal can turn on and configure, such as `ai-rooms` or `docs-cloud`. Take the identifier from  `GET api/2.0/apps`. It is case-sensitive. Any signed-in user can call it. The call is read-only. The `settings`  field is empty until the portal saves settings for the application. To read only the settings, use  `GET api/2.0/apps/{id}/settings`. If the installation has no application with this identifier, the call  returns 404.
   *
   * REST API Reference for get Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get/
   *
   * @param id The application to read, by the identifier `GET api/2.0/apps` reports - one of the feature modules the portal  can turn on, such as `ai-room` or `docs-cloud`. An identifier not declared in the installation configuration  answers 404, which is also how a caller learns that an application does not exist here. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AppWrapper
   * @throws ApiException if fails to make API call
   */
  public AppWrapper get(@javax.annotation.Nonnull String id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling get");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/apps/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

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

    TypeReference<AppWrapper> localVarReturnType = new TypeReference<AppWrapper>() {};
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
   * Get all apps
   * Returns all portal applications of the installation, each with its state on the current portal. An application  is a feature module that the portal can turn on and configure, such as `ai-rooms` or `docs-cloud`. The  installation configuration sets the list and the default state of each application. The API cannot add or  remove applications. Any signed-in user can call it. The call is read-only. The list follows the order of the  configuration, without paging or a total. The `settings` field is empty until the portal saves settings for  the application. An empty list means that the installation has no applications, not that all are turned off. To  read one application, use `GET api/2.0/apps/{id}`. To change the state or the settings, use  `PUT api/2.0/apps/{id}/enabled` or `PUT api/2.0/apps/{id}/settings`.
   *
   * REST API Reference for getAll Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all/
   *
   * @return AppArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AppArrayWrapper getAll() throws ApiException {
    return this.getAll(Collections.emptyMap());
  }


  /**
   * Get all apps
   * Returns all portal applications of the installation, each with its state on the current portal. An application  is a feature module that the portal can turn on and configure, such as `ai-rooms` or `docs-cloud`. The  installation configuration sets the list and the default state of each application. The API cannot add or  remove applications. Any signed-in user can call it. The call is read-only. The list follows the order of the  configuration, without paging or a total. The `settings` field is empty until the portal saves settings for  the application. An empty list means that the installation has no applications, not that all are turned off. To  read one application, use `GET api/2.0/apps/{id}`. To change the state or the settings, use  `PUT api/2.0/apps/{id}/enabled` or `PUT api/2.0/apps/{id}/settings`.
   *
   * REST API Reference for getAll Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AppArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AppArrayWrapper getAll(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/apps";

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

    TypeReference<AppArrayWrapper> localVarReturnType = new TypeReference<AppArrayWrapper>() {};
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
   * Get app settings
   * Returns only the settings of one portal application on the current portal. The answer is the saved JSON value  itself, not an application object. Take the identifier from `GET api/2.0/apps`. It is case-sensitive. Any  signed-in user can call it. The call is read-only. The portal returns the value as it was saved and never checks  its shape. An empty result means that the portal has no saved settings for the application. Then the application  uses its own defaults. To read the enabled state, use `GET api/2.0/apps/{id}`. If the installation has no  application with this identifier, the call returns 404.
   *
   * REST API Reference for getSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-settings/
   *
   * @param id The application to read, by the identifier `GET api/2.0/apps` reports - one of the feature modules the portal  can turn on, such as `ai-room` or `docs-cloud`. An identifier not declared in the installation configuration  answers 404, which is also how a caller learns that an application does not exist here. (required)
   * @return JsonValueWrapper
   * @throws ApiException if fails to make API call
   */
  public JsonValueWrapper getSettings(@javax.annotation.Nonnull String id) throws ApiException {
    return this.getSettings(id, Collections.emptyMap());
  }


  /**
   * Get app settings
   * Returns only the settings of one portal application on the current portal. The answer is the saved JSON value  itself, not an application object. Take the identifier from `GET api/2.0/apps`. It is case-sensitive. Any  signed-in user can call it. The call is read-only. The portal returns the value as it was saved and never checks  its shape. An empty result means that the portal has no saved settings for the application. Then the application  uses its own defaults. To read the enabled state, use `GET api/2.0/apps/{id}`. If the installation has no  application with this identifier, the call returns 404.
   *
   * REST API Reference for getSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-settings/
   *
   * @param id The application to read, by the identifier `GET api/2.0/apps` reports - one of the feature modules the portal  can turn on, such as `ai-room` or `docs-cloud`. An identifier not declared in the installation configuration  answers 404, which is also how a caller learns that an application does not exist here. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return JsonValueWrapper
   * @throws ApiException if fails to make API call
   */
  public JsonValueWrapper getSettings(@javax.annotation.Nonnull String id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getSettings");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/apps/{id}/settings"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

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

    TypeReference<JsonValueWrapper> localVarReturnType = new TypeReference<JsonValueWrapper>() {};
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
   * Enable or disable an app
   * Turns one portal application on or off for the current portal. Take the identifier from `GET api/2.0/apps`. It  is case-sensitive. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. It saves the flag for this portal instead of the default from the  configuration. You can repeat it with the same body. Turning an application off keeps its saved settings. They  apply again when you turn it on. The call returns the application in its new state, with its settings. To  change the settings, use `PUT api/2.0/apps/{id}/settings`. The call returns 400 if the body is not valid JSON or  has no `enabled` field. If the installation has no application with this identifier, the call returns 404.
   *
   * REST API Reference for setEnabled Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-enabled/
   *
   * @param id The application to switch, by the identifier `GET api/2.0/apps` reports. It has to be an application declared  in the installation configuration; an unknown identifier answers 404 rather than creating anything. (required)
   * @param setAppEnabledRequest The new state of the application. Only the enabled flag travels here; the settings document is changed  through `PUT api/2.0/apps/{id}/settings`. (required)
   * @return AppWrapper
   * @throws ApiException if fails to make API call
   */
  public AppWrapper setEnabled(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SetAppEnabledRequest setAppEnabledRequest) throws ApiException {
    return this.setEnabled(id, setAppEnabledRequest, Collections.emptyMap());
  }


  /**
   * Enable or disable an app
   * Turns one portal application on or off for the current portal. Take the identifier from `GET api/2.0/apps`. It  is case-sensitive. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. It saves the flag for this portal instead of the default from the  configuration. You can repeat it with the same body. Turning an application off keeps its saved settings. They  apply again when you turn it on. The call returns the application in its new state, with its settings. To  change the settings, use `PUT api/2.0/apps/{id}/settings`. The call returns 400 if the body is not valid JSON or  has no `enabled` field. If the installation has no application with this identifier, the call returns 404.
   *
   * REST API Reference for setEnabled Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-enabled/
   *
   * @param id The application to switch, by the identifier `GET api/2.0/apps` reports. It has to be an application declared  in the installation configuration; an unknown identifier answers 404 rather than creating anything. (required)
   * @param setAppEnabledRequest The new state of the application. Only the enabled flag travels here; the settings document is changed  through `PUT api/2.0/apps/{id}/settings`. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AppWrapper
   * @throws ApiException if fails to make API call
   */
  public AppWrapper setEnabled(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SetAppEnabledRequest setAppEnabledRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setAppEnabledRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setEnabled");
    }
    
    // verify the required parameter 'setAppEnabledRequest' is set
    if (setAppEnabledRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'setAppEnabledRequest' when calling setEnabled");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/apps/{id}/enabled"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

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

    TypeReference<AppWrapper> localVarReturnType = new TypeReference<AppWrapper>() {};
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
   * Save app settings
   * Saves the settings of one portal application for the current portal. Take the identifier from  `GET api/2.0/apps`. It is case-sensitive. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it with the same body. It  replaces the whole saved value and does not merge into it. So first read the current value with  `GET api/2.0/apps/{id}/settings`, change it, and send it complete. The portal accepts any JSON value and never  checks its shape. If `settings` is `null` or missing, the call deletes the saved value. Then the application  uses its own defaults. The call returns the application in its new state, with the saved settings. It does not  change the enabled state. To turn the application on or off, use `PUT api/2.0/apps/{id}/enabled`. The call  returns 400 if the body is not valid JSON. If the installation has no application with this identifier, the  call returns 404.
   *
   * REST API Reference for setSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-settings/
   *
   * @param id The application whose configuration is stored, by the identifier `GET api/2.0/apps` reports. An identifier  not declared in the installation configuration answers 404. (required)
   * @param setAppSettingsRequest The configuration to store for this portal, replacing whatever was stored before. (required)
   * @return AppWrapper
   * @throws ApiException if fails to make API call
   */
  public AppWrapper setSettings(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SetAppSettingsRequest setAppSettingsRequest) throws ApiException {
    return this.setSettings(id, setAppSettingsRequest, Collections.emptyMap());
  }


  /**
   * Save app settings
   * Saves the settings of one portal application for the current portal. Take the identifier from  `GET api/2.0/apps`. It is case-sensitive. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it with the same body. It  replaces the whole saved value and does not merge into it. So first read the current value with  `GET api/2.0/apps/{id}/settings`, change it, and send it complete. The portal accepts any JSON value and never  checks its shape. If `settings` is `null` or missing, the call deletes the saved value. Then the application  uses its own defaults. The call returns the application in its new state, with the saved settings. It does not  change the enabled state. To turn the application on or off, use `PUT api/2.0/apps/{id}/enabled`. The call  returns 400 if the body is not valid JSON. If the installation has no application with this identifier, the  call returns 404.
   *
   * REST API Reference for setSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-settings/
   *
   * @param id The application whose configuration is stored, by the identifier `GET api/2.0/apps` reports. An identifier  not declared in the installation configuration answers 404. (required)
   * @param setAppSettingsRequest The configuration to store for this portal, replacing whatever was stored before. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AppWrapper
   * @throws ApiException if fails to make API call
   */
  public AppWrapper setSettings(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SetAppSettingsRequest setAppSettingsRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setAppSettingsRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setSettings");
    }
    
    // verify the required parameter 'setAppSettingsRequest' is set
    if (setAppSettingsRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'setAppSettingsRequest' when calling setSettings");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/apps/{id}/settings"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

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

    TypeReference<AppWrapper> localVarReturnType = new TypeReference<AppWrapper>() {};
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
