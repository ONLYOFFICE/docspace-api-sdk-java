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

import org.openapitools.client.model.EmailMemberRequestDto;
import org.openapitools.client.model.EmployeeFullWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.UpdateMembersRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class GuestsApi extends BaseApi {

  public GuestsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public GuestsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Approve a guest sharing link
   * Adds a shared guest to the guest list of the caller. Sign the request with the confirmation token from the link  of `GET api/2.0/people/guests/{userId}/share`. An expired or used token returns 401. The call takes all data  from the token and ignores the body. Requires a room admin or a DocSpace admin. Other callers get 403. If the  account of the token no longer exists, the call returns 404. If it is no longer a guest, the call returns 400.  The call changes data. You can repeat it, and the call returns the guest again. It returns the full profile of  the guest.
   *
   * REST API Reference for approveGuestShareLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/approve-guest-share-link/
   *
   * @param emailMemberRequestDto  (optional)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper approveGuestShareLink(@javax.annotation.Nullable EmailMemberRequestDto emailMemberRequestDto) throws ApiException {
    return this.approveGuestShareLink(emailMemberRequestDto, Collections.emptyMap());
  }


  /**
   * Approve a guest sharing link
   * Adds a shared guest to the guest list of the caller. Sign the request with the confirmation token from the link  of `GET api/2.0/people/guests/{userId}/share`. An expired or used token returns 401. The call takes all data  from the token and ignores the body. Requires a room admin or a DocSpace admin. Other callers get 403. If the  account of the token no longer exists, the call returns 404. If it is no longer a guest, the call returns 400.  The call changes data. You can repeat it, and the call returns the guest again. It returns the full profile of  the guest.
   *
   * REST API Reference for approveGuestShareLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/approve-guest-share-link/
   *
   * @param emailMemberRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper approveGuestShareLink(@javax.annotation.Nullable EmailMemberRequestDto emailMemberRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = emailMemberRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/guests/share/approve";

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

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Remove guest relations
   * Removes the listed guests from the guest list of the caller. The call also deletes the shares that the caller  gave them. It does not delete the accounts. Each guest keeps its profile and the access that other users gave  it. Requires a room admin or a DocSpace admin. Other callers get 403. Each listed account must exist, be an  active guest, and be a guest of the caller. Otherwise the call returns 403 and changes nothing. The call changes  data, and a repeated call returns 403. If `userIds` is missing, the call returns 400. It returns no body. To see  the remaining guests, use `GET api/2.0/people/filter` with `area` set to `Guests`. To delete a guest account,  disable it, then use `DELETE api/2.0/people/{userId}`.
   *
   * REST API Reference for deleteGuests Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-guests/
   *
   * @param updateMembersRequestDto  (optional)
   * @throws ApiException if fails to make API call
   */
  public void deleteGuests(@javax.annotation.Nullable UpdateMembersRequestDto updateMembersRequestDto) throws ApiException {
    this.deleteGuests(updateMembersRequestDto, Collections.emptyMap());
  }


  /**
   * Remove guest relations
   * Removes the listed guests from the guest list of the caller. The call also deletes the shares that the caller  gave them. It does not delete the accounts. Each guest keeps its profile and the access that other users gave  it. Requires a room admin or a DocSpace admin. Other callers get 403. Each listed account must exist, be an  active guest, and be a guest of the caller. Otherwise the call returns 403 and changes nothing. The call changes  data, and a repeated call returns 403. If `userIds` is missing, the call returns 400. It returns no body. To see  the remaining guests, use `GET api/2.0/people/filter` with `area` set to `Guests`. To delete a guest account,  disable it, then use `DELETE api/2.0/people/{userId}`.
   *
   * REST API Reference for deleteGuests Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-guests/
   *
   * @param updateMembersRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteGuests(@javax.annotation.Nullable UpdateMembersRequestDto updateMembersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/guests";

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

    apiClient.invokeAPI(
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
        null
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
