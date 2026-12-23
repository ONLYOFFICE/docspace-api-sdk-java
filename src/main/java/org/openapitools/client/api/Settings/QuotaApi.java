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

import org.openapitools.client.model.EntityQuotaSettingsWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.QuotaSettingsRequestDto;
import org.openapitools.client.model.TenantQuotaSettingsRequestDto;
import org.openapitools.client.model.TenantQuotaSettingsWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class QuotaApi extends BaseApi {

  public QuotaApi() {
    super(Configuration.getDefaultApiClient());
  }

  public QuotaApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get the user quota settings
   * Returns the default storage quota for each user of the portal: whether it is on, and its size in bytes.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. If `enableQuota` is false, the portal does not apply the default size. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.
   *
   * REST API Reference for getUserQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-quota-settings/
   *
   * @return EntityQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EntityQuotaSettingsWrapper getUserQuotaSettings() throws ApiException {
    return this.getUserQuotaSettings(Collections.emptyMap());
  }


  /**
   * Get the user quota settings
   * Returns the default storage quota for each user of the portal: whether it is on, and its size in bytes.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. If `enableQuota` is false, the portal does not apply the default size. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.
   *
   * REST API Reference for getUserQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-quota-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return EntityQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EntityQuotaSettingsWrapper getUserQuotaSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/userquotasettings";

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

    TypeReference<EntityQuotaSettingsWrapper> localVarReturnType = new TypeReference<EntityQuotaSettingsWrapper>() {};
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
   * Save the AI Agent quota settings
   * Sets the default storage quota of the AI rooms section. It limits each AI agent, knowledge base and skill set  without a limit of its own. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. If the plan of a SaaS portal lacks the statistics feature, the call  returns 402. The call changes data. You can repeat it with the same body. If `enableQuota` is false, the  portal does not limit these rooms. A zero or negative size saves 0. It returns the saved settings, not the  usage of the rooms. The call returns 400 if `defaultQuota` is not a JSON number. A number that is not a  whole 64-bit number also returns 400. A size over the storage quota of the portal also returns 400.
   *
   * REST API Reference for saveAiAgentQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-ai-agent-quota-settings/
   *
   * @param quotaSettingsRequestDto  (optional)
   * @return EntityQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EntityQuotaSettingsWrapper saveAiAgentQuotaSettings(@javax.annotation.Nullable QuotaSettingsRequestDto quotaSettingsRequestDto) throws ApiException {
    return this.saveAiAgentQuotaSettings(quotaSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the AI Agent quota settings
   * Sets the default storage quota of the AI rooms section. It limits each AI agent, knowledge base and skill set  without a limit of its own. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. If the plan of a SaaS portal lacks the statistics feature, the call  returns 402. The call changes data. You can repeat it with the same body. If `enableQuota` is false, the  portal does not limit these rooms. A zero or negative size saves 0. It returns the saved settings, not the  usage of the rooms. The call returns 400 if `defaultQuota` is not a JSON number. A number that is not a  whole 64-bit number also returns 400. A size over the storage quota of the portal also returns 400.
   *
   * REST API Reference for saveAiAgentQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-ai-agent-quota-settings/
   *
   * @param quotaSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EntityQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EntityQuotaSettingsWrapper saveAiAgentQuotaSettings(@javax.annotation.Nullable QuotaSettingsRequestDto quotaSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = quotaSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/aiagentquotasettings";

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

    TypeReference<EntityQuotaSettingsWrapper> localVarReturnType = new TypeReference<EntityQuotaSettingsWrapper>() {};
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
   * Save the room quota settings
   * Sets the default storage quota for rooms of the portal, the starting limit of each new room. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. If the  plan of a SaaS portal lacks the statistics feature, the call returns 402. The call changes data. You can  repeat it with the same body. If `enableQuota` is false, the portal does not apply the size to new rooms. A  zero or negative size saves 0. It returns the saved settings, not the usage of rooms. The call returns 400 if  `defaultQuota` is not a JSON number. A number that is not a whole 64-bit number also returns 400. A size over  the storage quota of the portal also returns 400.
   *
   * REST API Reference for saveRoomQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-room-quota-settings/
   *
   * @param quotaSettingsRequestDto  (optional)
   * @return EntityQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EntityQuotaSettingsWrapper saveRoomQuotaSettings(@javax.annotation.Nullable QuotaSettingsRequestDto quotaSettingsRequestDto) throws ApiException {
    return this.saveRoomQuotaSettings(quotaSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the room quota settings
   * Sets the default storage quota for rooms of the portal, the starting limit of each new room. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. If the  plan of a SaaS portal lacks the statistics feature, the call returns 402. The call changes data. You can  repeat it with the same body. If `enableQuota` is false, the portal does not apply the size to new rooms. A  zero or negative size saves 0. It returns the saved settings, not the usage of rooms. The call returns 400 if  `defaultQuota` is not a JSON number. A number that is not a whole 64-bit number also returns 400. A size over  the storage quota of the portal also returns 400.
   *
   * REST API Reference for saveRoomQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-room-quota-settings/
   *
   * @param quotaSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EntityQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EntityQuotaSettingsWrapper saveRoomQuotaSettings(@javax.annotation.Nullable QuotaSettingsRequestDto quotaSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = quotaSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/roomquotasettings";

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

    TypeReference<EntityQuotaSettingsWrapper> localVarReturnType = new TypeReference<EntityQuotaSettingsWrapper>() {};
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
   * Save the tenant quota settings
   * Sets or removes the storage quota of a portal on a Standalone installation. A `quota` of 0 or more turns the  limit on with that size in bytes. A negative `quota` removes the limit. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. On SaaS, the call returns  402 if the plan lacks the statistics feature, and 415 otherwise. The call changes data. You can repeat it with  the same body. It returns the saved quota settings of that portal, not its usage. If the body has no  `tenantId`, the call returns 400.
   *
   * REST API Reference for setTenantQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-quota-settings/
   *
   * @param tenantQuotaSettingsRequestDto  (optional)
   * @return TenantQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantQuotaSettingsWrapper setTenantQuotaSettings(@javax.annotation.Nullable TenantQuotaSettingsRequestDto tenantQuotaSettingsRequestDto) throws ApiException {
    return this.setTenantQuotaSettings(tenantQuotaSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the tenant quota settings
   * Sets or removes the storage quota of a portal on a Standalone installation. A `quota` of 0 or more turns the  limit on with that size in bytes. A negative `quota` removes the limit. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. On SaaS, the call returns  402 if the plan lacks the statistics feature, and 415 otherwise. The call changes data. You can repeat it with  the same body. It returns the saved quota settings of that portal, not its usage. If the body has no  `tenantId`, the call returns 400.
   *
   * REST API Reference for setTenantQuotaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-quota-settings/
   *
   * @param tenantQuotaSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantQuotaSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantQuotaSettingsWrapper setTenantQuotaSettings(@javax.annotation.Nullable TenantQuotaSettingsRequestDto tenantQuotaSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantQuotaSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tenantquotasettings";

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

    TypeReference<TenantQuotaSettingsWrapper> localVarReturnType = new TypeReference<TenantQuotaSettingsWrapper>() {};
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
