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

package org.openapitools.client.api.People;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.EmployeeFullArrayWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.UpdateMembersQuotaRequestDto;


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
   * Reset a user quota limit
   * Resets the storage limit of the listed accounts to the portal default. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. On a hosted portal, the  tariff must include storage statistics. Otherwise the call returns 402. The call reads only `userIds` from the  body. It skips system accounts without an error. The call changes data. You can repeat it with the same body. It  returns the accounts with the portal default as their limit. The call deletes nothing and frees no space. To set  a limit for an account, use `PUT api/2.0/people/userquota`.
   *
   * REST API Reference for resetUsersQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-users-quota/
   *
   * @param updateMembersQuotaRequestDto  (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper resetUsersQuota(@javax.annotation.Nullable UpdateMembersQuotaRequestDto updateMembersQuotaRequestDto) throws ApiException {
    return this.resetUsersQuota(updateMembersQuotaRequestDto, Collections.emptyMap());
  }


  /**
   * Reset a user quota limit
   * Resets the storage limit of the listed accounts to the portal default. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. On a hosted portal, the  tariff must include storage statistics. Otherwise the call returns 402. The call reads only `userIds` from the  body. It skips system accounts without an error. The call changes data. You can repeat it with the same body. It  returns the accounts with the portal default as their limit. The call deletes nothing and frees no space. To set  a limit for an account, use `PUT api/2.0/people/userquota`.
   *
   * REST API Reference for resetUsersQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-users-quota/
   *
   * @param updateMembersQuotaRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper resetUsersQuota(@javax.annotation.Nullable UpdateMembersQuotaRequestDto updateMembersQuotaRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersQuotaRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/resetquota";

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

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Change a user quota limit
   * Sets a storage limit for each listed account, instead of the portal default. Pass `quota` as a whole number of  bytes. The value -1 means no limit, and -2 returns the account to the portal default. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  returns 400 if `quota` is not a whole number or is over the storage the tariff allows. On a standalone  installation, it also returns 400 for a value over the portal quota. The call changes data. You can repeat it  with the same body. It skips system accounts without an error. It returns the changed accounts. A limit deletes  nothing and frees no space. While user quotas are on, an account over its limit cannot add more files. To return  accounts to the portal default, use `PUT api/2.0/people/resetquota`.
   *
   * REST API Reference for updateUserQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-quota/
   *
   * @param updateMembersQuotaRequestDto  (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserQuota(@javax.annotation.Nullable UpdateMembersQuotaRequestDto updateMembersQuotaRequestDto) throws ApiException {
    return this.updateUserQuota(updateMembersQuotaRequestDto, Collections.emptyMap());
  }


  /**
   * Change a user quota limit
   * Sets a storage limit for each listed account, instead of the portal default. Pass `quota` as a whole number of  bytes. The value -1 means no limit, and -2 returns the account to the portal default. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  returns 400 if `quota` is not a whole number or is over the storage the tariff allows. On a standalone  installation, it also returns 400 for a value over the portal quota. The call changes data. You can repeat it  with the same body. It skips system accounts without an error. It returns the changed accounts. A limit deletes  nothing and frees no space. While user quotas are on, an account over its limit cannot add more files. To return  accounts to the portal default, use `PUT api/2.0/people/resetquota`.
   *
   * REST API Reference for updateUserQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-quota/
   *
   * @param updateMembersQuotaRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserQuota(@javax.annotation.Nullable UpdateMembersQuotaRequestDto updateMembersQuotaRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersQuotaRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/userquota";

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

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
