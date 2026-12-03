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

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.IpRestrictionArrayWrapper;
import org.openapitools.client.model.IpRestrictionsDto;
import org.openapitools.client.model.IpRestrictionsSettingsWrapper;
import org.openapitools.client.model.IpRestrictionsWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class IPRestrictionsApi extends BaseApi {

  public IPRestrictionsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public IPRestrictionsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get IP restrictions
   * Returns the IP restriction list of the current portal, the addresses allowed to reach it. Each entry has its `id`  and the `forAdmin` flag. An entry with `forAdmin` admits only DocSpace admins. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only and  honours `If-None-Match`. The list has no defined order. On a portal without restrictions, the list is empty, and  an empty list blocks nobody. The portal owner and the installation's own networks are never blocked. If it holds  the `ETag` of an earlier answer, unchanged addresses return 304 with an empty body. The `ETag` covers only the  addresses, so a change of `forAdmin` alone also returns 304. To check whether the restrictions are enforced, use  `GET api/2.0/settings/iprestrictions/settings`. To replace the whole list, use  `PUT api/2.0/settings/iprestrictions`. It takes addresses, not the IDs returned here. You cannot add or delete a  single entry.
   *
   * REST API Reference for getIpRestrictions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-ip-restrictions/
   *
   * @return IpRestrictionArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionArrayWrapper getIpRestrictions() throws ApiException {
    return this.getIpRestrictions(Collections.emptyMap());
  }


  /**
   * Get IP restrictions
   * Returns the IP restriction list of the current portal, the addresses allowed to reach it. Each entry has its `id`  and the `forAdmin` flag. An entry with `forAdmin` admits only DocSpace admins. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only and  honours `If-None-Match`. The list has no defined order. On a portal without restrictions, the list is empty, and  an empty list blocks nobody. The portal owner and the installation's own networks are never blocked. If it holds  the `ETag` of an earlier answer, unchanged addresses return 304 with an empty body. The `ETag` covers only the  addresses, so a change of `forAdmin` alone also returns 304. To check whether the restrictions are enforced, use  `GET api/2.0/settings/iprestrictions/settings`. To replace the whole list, use  `PUT api/2.0/settings/iprestrictions`. It takes addresses, not the IDs returned here. You cannot add or delete a  single entry.
   *
   * REST API Reference for getIpRestrictions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-ip-restrictions/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return IpRestrictionArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionArrayWrapper getIpRestrictions(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/iprestrictions";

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

    TypeReference<IpRestrictionArrayWrapper> localVarReturnType = new TypeReference<IpRestrictionArrayWrapper>() {};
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
   * Get IP restriction settings
   * Returns whether the IP restrictions of the current portal are enforced, and when the setting last changed.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and honours `If-Modified-Since`. If it holds the `Last-Modified` of an earlier  answer, an unchanged setting returns 304 with an empty body. On a portal nobody has configured, `enable` is  `false`. A `true` flag blocks nothing while the address list is empty. To read the addresses, use  `GET api/2.0/settings/iprestrictions`. The installation configuration can also turn enforcement off for all its  portals. The portal owner and the installation's own networks are never blocked. To change the flag, use  `PUT api/2.0/settings/iprestrictions/settings`. It also replaces the address list, so resend the addresses in  force.
   *
   * REST API Reference for readIpRestrictionsSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/read-ip-restrictions-settings/
   *
   * @return IpRestrictionsSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionsSettingsWrapper readIpRestrictionsSettings() throws ApiException {
    return this.readIpRestrictionsSettings(Collections.emptyMap());
  }


  /**
   * Get IP restriction settings
   * Returns whether the IP restrictions of the current portal are enforced, and when the setting last changed.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and honours `If-Modified-Since`. If it holds the `Last-Modified` of an earlier  answer, an unchanged setting returns 304 with an empty body. On a portal nobody has configured, `enable` is  `false`. A `true` flag blocks nothing while the address list is empty. To read the addresses, use  `GET api/2.0/settings/iprestrictions`. The installation configuration can also turn enforcement off for all its  portals. The portal owner and the installation's own networks are never blocked. To change the flag, use  `PUT api/2.0/settings/iprestrictions/settings`. It also replaces the address list, so resend the addresses in  force.
   *
   * REST API Reference for readIpRestrictionsSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/read-ip-restrictions-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return IpRestrictionsSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionsSettingsWrapper readIpRestrictionsSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/iprestrictions/settings";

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

    TypeReference<IpRestrictionsSettingsWrapper> localVarReturnType = new TypeReference<IpRestrictionsSettingsWrapper>() {};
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
   * Save IP restrictions
   * Replaces the whole IP restriction list of the current portal and stores the enforcement flag. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  changes data, and you can repeat it with the same body. It deletes every stored entry that the body does not  repeat. The new list applies to new requests immediately. An omitted `enable` is on for a list with addresses and  off for an empty one. The call returns 400 if the body has no `ipRestrictions` or `enable` is `true` with an empty  list. It also returns 400 if an entry is not a single IPv4 or IPv6 address. Ranges and CIDR blocks also  return 400. The portal owner and the installation's own networks are never blocked. So a DocSpace admin who leaves  out their own address locks themselves out. The answer echoes the request, so it has no entry IDs, and an omitted  `enable` stays empty. To read the stored list, use `GET api/2.0/settings/iprestrictions`.
   *
   * REST API Reference for saveIpRestrictions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-ip-restrictions/
   *
   * @param ipRestrictionsDto  (optional)
   * @return IpRestrictionsWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionsWrapper saveIpRestrictions(@javax.annotation.Nullable IpRestrictionsDto ipRestrictionsDto) throws ApiException {
    return this.saveIpRestrictions(ipRestrictionsDto, Collections.emptyMap());
  }


  /**
   * Save IP restrictions
   * Replaces the whole IP restriction list of the current portal and stores the enforcement flag. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  changes data, and you can repeat it with the same body. It deletes every stored entry that the body does not  repeat. The new list applies to new requests immediately. An omitted `enable` is on for a list with addresses and  off for an empty one. The call returns 400 if the body has no `ipRestrictions` or `enable` is `true` with an empty  list. It also returns 400 if an entry is not a single IPv4 or IPv6 address. Ranges and CIDR blocks also  return 400. The portal owner and the installation's own networks are never blocked. So a DocSpace admin who leaves  out their own address locks themselves out. The answer echoes the request, so it has no entry IDs, and an omitted  `enable` stays empty. To read the stored list, use `GET api/2.0/settings/iprestrictions`.
   *
   * REST API Reference for saveIpRestrictions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-ip-restrictions/
   *
   * @param ipRestrictionsDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return IpRestrictionsWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionsWrapper saveIpRestrictions(@javax.annotation.Nullable IpRestrictionsDto ipRestrictionsDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = ipRestrictionsDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/iprestrictions";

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

    TypeReference<IpRestrictionsWrapper> localVarReturnType = new TypeReference<IpRestrictionsWrapper>() {};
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
   * Update IP restriction settings
   * Stores the enforcement flag of the IP restrictions of the current portal, together with the whole address list. It  works exactly like `PUT api/2.0/settings/iprestrictions`. So to change only the flag, resend the addresses in  force. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call changes data, and you can repeat it with the same body. It deletes every stored entry that the  body does not repeat. The new list applies to new requests immediately. An omitted `enable` is on for a list with  addresses and off for an empty one. The call returns 400 if the body has no `ipRestrictions` or `enable` is `true`  with an empty list. It also returns 400 if an entry is not a single IPv4 or IPv6 address. Ranges and CIDR blocks  also return 400. The portal owner and the installation's own networks are never blocked. So a DocSpace admin who  leaves out their own address locks themselves out. The answer echoes the request, so it has no entry IDs, and an  omitted `enable` stays empty. To read the stored list, use `GET api/2.0/settings/iprestrictions`.
   *
   * REST API Reference for updateIpRestrictionsSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-ip-restrictions-settings/
   *
   * @param ipRestrictionsDto  (optional)
   * @return IpRestrictionsWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionsWrapper updateIpRestrictionsSettings(@javax.annotation.Nullable IpRestrictionsDto ipRestrictionsDto) throws ApiException {
    return this.updateIpRestrictionsSettings(ipRestrictionsDto, Collections.emptyMap());
  }


  /**
   * Update IP restriction settings
   * Stores the enforcement flag of the IP restrictions of the current portal, together with the whole address list. It  works exactly like `PUT api/2.0/settings/iprestrictions`. So to change only the flag, resend the addresses in  force. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call changes data, and you can repeat it with the same body. It deletes every stored entry that the  body does not repeat. The new list applies to new requests immediately. An omitted `enable` is on for a list with  addresses and off for an empty one. The call returns 400 if the body has no `ipRestrictions` or `enable` is `true`  with an empty list. It also returns 400 if an entry is not a single IPv4 or IPv6 address. Ranges and CIDR blocks  also return 400. The portal owner and the installation's own networks are never blocked. So a DocSpace admin who  leaves out their own address locks themselves out. The answer echoes the request, so it has no entry IDs, and an  omitted `enable` stays empty. To read the stored list, use `GET api/2.0/settings/iprestrictions`.
   *
   * REST API Reference for updateIpRestrictionsSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-ip-restrictions-settings/
   *
   * @param ipRestrictionsDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return IpRestrictionsWrapper
   * @throws ApiException if fails to make API call
   */
  public IpRestrictionsWrapper updateIpRestrictionsSettings(@javax.annotation.Nullable IpRestrictionsDto ipRestrictionsDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = ipRestrictionsDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/iprestrictions/settings";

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

    TypeReference<IpRestrictionsWrapper> localVarReturnType = new TypeReference<IpRestrictionsWrapper>() {};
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
