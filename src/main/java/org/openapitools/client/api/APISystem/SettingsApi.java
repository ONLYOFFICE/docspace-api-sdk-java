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

package org.openapitools.client.api.APISystem;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.DomainCheckResponseDto;
import org.openapitools.client.model.DomainModel;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.PortalSettingResponseDto;
import org.openapitools.client.model.SettingsModel;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SettingsApi extends BaseApi {

  public SettingsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SettingsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Check the domain name
   * Checks whether a host name points to this server.  The call resolves `hostName` through DNS and compares the addresses with the addresses of the server.  It returns `value` as true if any address matches. If a lookup fails, `value` is false.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The call is read-only. The call returns 400 if the body cannot be read.  It also returns 400 if `hostName` is empty, too long, or not a DNS host name.
   *
   * REST API Reference for checkApiSystemDomain Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-api-system-domain/
   *
   * @param domainModel  (optional)
   * @return DomainCheckResponseDto
   * @throws ApiException if fails to make API call
   */
  public DomainCheckResponseDto checkApiSystemDomain(@javax.annotation.Nullable DomainModel domainModel) throws ApiException {
    return this.checkApiSystemDomain(domainModel, Collections.emptyMap());
  }


  /**
   * Check the domain name
   * Checks whether a host name points to this server.  The call resolves `hostName` through DNS and compares the addresses with the addresses of the server.  It returns `value` as true if any address matches. If a lookup fails, `value` is false.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The call is read-only. The call returns 400 if the body cannot be read.  It also returns 400 if `hostName` is empty, too long, or not a DNS host name.
   *
   * REST API Reference for checkApiSystemDomain Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-api-system-domain/
   *
   * @param domainModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return DomainCheckResponseDto
   * @throws ApiException if fails to make API call
   */
  public DomainCheckResponseDto checkApiSystemDomain(@javax.annotation.Nullable DomainModel domainModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = domainModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/settings/checkdomain";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<DomainCheckResponseDto> localVarReturnType = new TypeReference<DomainCheckResponseDto>() {};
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
   * Get settings
   * Returns the stored value of one portal setting by its `key`. Name the portal by `portalName` or `tenantId`.  A `tenantId` of -1 means the whole installation. Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call is read-only. If the setting is not stored, the answer has no `settings` field.  The call returns 400 if `portalName` or `key` is too long, or no portal is named or found.  It also returns 400 if `key` is empty.
   *
   * REST API Reference for getApiSystemSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-system-settings/
   *
   * @param portalName The portal name. (optional)
   * @param tenantId The tenant ID. (optional)
   * @param key The settings parameter key. (optional)
   * @param value The settings parameter value. (optional)
   * @return PortalSettingResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalSettingResponseDto getApiSystemSettings(@javax.annotation.Nullable String portalName, @javax.annotation.Nullable Integer tenantId, @javax.annotation.Nullable String key, @javax.annotation.Nullable String value) throws ApiException {
    return this.getApiSystemSettings(portalName, tenantId, key, value, Collections.emptyMap());
  }


  /**
   * Get settings
   * Returns the stored value of one portal setting by its `key`. Name the portal by `portalName` or `tenantId`.  A `tenantId` of -1 means the whole installation. Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call is read-only. If the setting is not stored, the answer has no `settings` field.  The call returns 400 if `portalName` or `key` is too long, or no portal is named or found.  It also returns 400 if `key` is empty.
   *
   * REST API Reference for getApiSystemSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-api-system-settings/
   *
   * @param portalName The portal name. (optional)
   * @param tenantId The tenant ID. (optional)
   * @param key The settings parameter key. (optional)
   * @param value The settings parameter value. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalSettingResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalSettingResponseDto getApiSystemSettings(@javax.annotation.Nullable String portalName, @javax.annotation.Nullable Integer tenantId, @javax.annotation.Nullable String key, @javax.annotation.Nullable String value, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/apisystem/settings/get";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("portalName", portalName));
    localVarQueryParams.addAll(apiClient.parameterToPair("tenantId", tenantId));
    localVarQueryParams.addAll(apiClient.parameterToPair("key", key));
    localVarQueryParams.addAll(apiClient.parameterToPair("value", value));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalSettingResponseDto> localVarReturnType = new TypeReference<PortalSettingResponseDto>() {};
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
   * Save settings
   * Saves the value of one portal setting by its `key` and returns the saved value.  Name the portal by `portalName` or `tenantId`. A `tenantId` of -1 means the whole installation.  Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call replaces the stored value, and you can repeat it with the same body.  The call returns 400 if the body cannot be read, or `portalName` or `key` is too long.  It also returns 400 if no portal is named or found, or `key` or `value` is empty.  It also returns 400 if `key` is `BaseDomain` and `value` is not a DNS host name.
   *
   * REST API Reference for saveApiSystemSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-api-system-settings/
   *
   * @param settingsModel  (optional)
   * @return PortalSettingResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalSettingResponseDto saveApiSystemSettings(@javax.annotation.Nullable SettingsModel settingsModel) throws ApiException {
    return this.saveApiSystemSettings(settingsModel, Collections.emptyMap());
  }


  /**
   * Save settings
   * Saves the value of one portal setting by its `key` and returns the saved value.  Name the portal by `portalName` or `tenantId`. A `tenantId` of -1 means the whole installation.  Otherwise, `portalName` wins over `tenantId`.  The call works on a server installation only. On other installations it returns 403.  Requires a DocSpace admin of the portal at the request address, or a request signed with the machine key.  Other callers get 401. The portal you name can be a different one.  The call replaces the stored value, and you can repeat it with the same body.  The call returns 400 if the body cannot be read, or `portalName` or `key` is too long.  It also returns 400 if no portal is named or found, or `key` or `value` is empty.  It also returns 400 if `key` is `BaseDomain` and `value` is not a DNS host name.
   *
   * REST API Reference for saveApiSystemSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-api-system-settings/
   *
   * @param settingsModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalSettingResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalSettingResponseDto saveApiSystemSettings(@javax.annotation.Nullable SettingsModel settingsModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = settingsModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/settings/save";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalSettingResponseDto> localVarReturnType = new TypeReference<PortalSettingResponseDto>() {};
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
      "application/json", "application/xml", "text/xml", "application/*+xml"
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
