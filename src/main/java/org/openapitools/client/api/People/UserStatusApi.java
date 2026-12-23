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

import org.openapitools.client.model.EmployeeActivationStatus;
import org.openapitools.client.model.EmployeeFullArrayWrapper;
import org.openapitools.client.model.EmployeeStatus;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.SortOrder;
import org.openapitools.client.model.UpdateMembersRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class UserStatusApi extends BaseApi {

  public UserStatusApi() {
    super(Configuration.getDefaultApiClient());
  }

  public UserStatusApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get profiles by status
   * Returns a page of the accounts with the status from the route, with full profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. The call is read-only. The response  has the total number of matches. If `count` is out of range, the call returns 400. The call filters the  accounts by name and email with `filterValue`. If `filterBy` is `group` and `filterValue` is not a group ID,  the call returns 400. The call keeps the members of that group and also matches the ID against names  and emails. So it usually finds nothing. To filter by group, use `GET api/2.0/people/filter` with `groupId`.  For active accounts only, the same call is `GET api/2.0/people`.
   *
   * REST API Reference for getByStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-by-status/
   *
   * @param status The account state to list, taken from the route: `Active` for working accounts, `Terminated` for disabled  ones, `Pending` for open invitations, or `All` for every state. (required)
   * @param filterBy The only recognised value is `group`, which makes `filterValue` the ID of the group to keep the members of.  Any other value, and omitting the field, applies no group filter. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the name and the email of the account, case-insensitively. Omit it to apply no  text filter. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getByStatus(@javax.annotation.Nonnull EmployeeStatus status, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getByStatus(status, filterBy, count, startIndex, sortBy, sortOrder, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Get profiles by status
   * Returns a page of the accounts with the status from the route, with full profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. The call is read-only. The response  has the total number of matches. If `count` is out of range, the call returns 400. The call filters the  accounts by name and email with `filterValue`. If `filterBy` is `group` and `filterValue` is not a group ID,  the call returns 400. The call keeps the members of that group and also matches the ID against names  and emails. So it usually finds nothing. To filter by group, use `GET api/2.0/people/filter` with `groupId`.  For active accounts only, the same call is `GET api/2.0/people`.
   *
   * REST API Reference for getByStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-by-status/
   *
   * @param status The account state to list, taken from the route: `Active` for working accounts, `Terminated` for disabled  ones, `Pending` for open invitations, or `All` for every state. (required)
   * @param filterBy The only recognised value is `group`, which makes `filterValue` the ID of the group to keep the members of.  Any other value, and omitting the field, applies no group filter. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the name and the email of the account, case-insensitively. Omit it to apply no  text filter. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getByStatus(@javax.annotation.Nonnull EmployeeStatus status, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'status' is set
    if (status == null) {
      throw new ApiException(400, "Missing the required parameter 'status' when calling getByStatus");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/status/{status}"
      .replaceAll("\\{" + "status" + "\\}", apiClient.escapeString(apiClient.parameterToString(status)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("filterBy", filterBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Set my activation status
   * Sets the activation status of the account of the caller. A person uses it to confirm their email after following  the emailed link. Sign the request with the confirmation token from that link. An invalid or expired token  returns 401. A signed-in caller without this token gets 403. A token from another kind of link also returns 403.  The `userIds` list must hold only the ID of the caller. Otherwise the call returns 400. The call changes data.  With the activation link of a new account, a repeated call returns 401. With a link that confirms an email  address, you can repeat it with the same body. If the portal owner gets `Activated`, the call sends the admin  welcome email once per portal. If the account no longer exists or is disabled, the call returns 401. To enable  or disable an account, use `PUT api/2.0/people/status/{status}`.  Raises the `user.updated` webhook for the caller's account, even when the status does not change.
   *
   * REST API Reference for updateUserActivationStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-activation-status/
   *
   * @param activationStatus The activation state to set on the calling account, taken from the route: `NotActivated`, `Activated`,  `Pending` or `AutoGenerated`. (required)
   * @param updateMembersRequestDto The account to change. Only `userIds` is read, it has to hold exactly one entry, and that entry has to be the  calling account; `resendAll` is ignored here. (required)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserActivationStatus(@javax.annotation.Nonnull EmployeeActivationStatus activationStatus, @javax.annotation.Nonnull UpdateMembersRequestDto updateMembersRequestDto) throws ApiException {
    return this.updateUserActivationStatus(activationStatus, updateMembersRequestDto, Collections.emptyMap());
  }


  /**
   * Set my activation status
   * Sets the activation status of the account of the caller. A person uses it to confirm their email after following  the emailed link. Sign the request with the confirmation token from that link. An invalid or expired token  returns 401. A signed-in caller without this token gets 403. A token from another kind of link also returns 403.  The `userIds` list must hold only the ID of the caller. Otherwise the call returns 400. The call changes data.  With the activation link of a new account, a repeated call returns 401. With a link that confirms an email  address, you can repeat it with the same body. If the portal owner gets `Activated`, the call sends the admin  welcome email once per portal. If the account no longer exists or is disabled, the call returns 401. To enable  or disable an account, use `PUT api/2.0/people/status/{status}`.  Raises the `user.updated` webhook for the caller's account, even when the status does not change.
   *
   * REST API Reference for updateUserActivationStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-activation-status/
   *
   * @param activationStatus The activation state to set on the calling account, taken from the route: `NotActivated`, `Activated`,  `Pending` or `AutoGenerated`. (required)
   * @param updateMembersRequestDto The account to change. Only `userIds` is read, it has to hold exactly one entry, and that entry has to be the  calling account; `resendAll` is ignored here. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserActivationStatus(@javax.annotation.Nonnull EmployeeActivationStatus activationStatus, @javax.annotation.Nonnull UpdateMembersRequestDto updateMembersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersRequestDto;
    
    // verify the required parameter 'activationStatus' is set
    if (activationStatus == null) {
      throw new ApiException(400, "Missing the required parameter 'activationStatus' when calling updateUserActivationStatus");
    }
    
    // verify the required parameter 'updateMembersRequestDto' is set
    if (updateMembersRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'updateMembersRequestDto' when calling updateUserActivationStatus");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/activationstatus/{activationStatus}"
      .replaceAll("\\{" + "activationStatus" + "\\}", apiClient.escapeString(apiClient.parameterToString(activationStatus)));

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
   * Change a user status
   * Enables or disables several accounts. A disabled account keeps its data and can be enabled later. The route  accepts only `Active` and `Terminated`. Any other status returns 400. Requires a DocSpace admin. Other callers  get 403. The call checks the whole list before it changes anything. If the list has a system or LDAP account,  the portal owner, or the caller, the call returns 403. Only the portal owner can change a DocSpace admin. The  call changes data. You can repeat it with the same body. Disabling ends all sessions of the account, frees its  seat, and deletes its file keys of private rooms. If an account to disable owns a private room, the call returns  403 and changes nothing. Enabling takes a seat again. If the tariff or quota has no free seat, the call returns  402. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The  call enables the accounts one by one, so a 402 leaves the earlier ones enabled. Enabling changes only disabled  accounts. An account with no name and an unused invitation becomes `Pending`, not `Active`. So check `status` in  the response. Deletion with `DELETE api/2.0/people/{userId}` requires the `Terminated` status.  Raises the `user.updated` webhook for every listed account, changed or not, and for none after a 402.
   *
   * REST API Reference for updateUserStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-status/
   *
   * @param status The state to put the listed accounts into, taken from the route. Only `Active`, which enables an account,  and `Terminated`, which disables it, are accepted; any other value is rejected with 400. (required)
   * @param updateMembersRequestDto The accounts to enable or disable. Only `userIds` is read by this operation; `resendAll` belongs to the  invitation operations and is ignored here. (required)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserStatus(@javax.annotation.Nonnull EmployeeStatus status, @javax.annotation.Nonnull UpdateMembersRequestDto updateMembersRequestDto) throws ApiException {
    return this.updateUserStatus(status, updateMembersRequestDto, Collections.emptyMap());
  }


  /**
   * Change a user status
   * Enables or disables several accounts. A disabled account keeps its data and can be enabled later. The route  accepts only `Active` and `Terminated`. Any other status returns 400. Requires a DocSpace admin. Other callers  get 403. The call checks the whole list before it changes anything. If the list has a system or LDAP account,  the portal owner, or the caller, the call returns 403. Only the portal owner can change a DocSpace admin. The  call changes data. You can repeat it with the same body. Disabling ends all sessions of the account, frees its  seat, and deletes its file keys of private rooms. If an account to disable owns a private room, the call returns  403 and changes nothing. Enabling takes a seat again. If the tariff or quota has no free seat, the call returns  402. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The  call enables the accounts one by one, so a 402 leaves the earlier ones enabled. Enabling changes only disabled  accounts. An account with no name and an unused invitation becomes `Pending`, not `Active`. So check `status` in  the response. Deletion with `DELETE api/2.0/people/{userId}` requires the `Terminated` status.  Raises the `user.updated` webhook for every listed account, changed or not, and for none after a 402.
   *
   * REST API Reference for updateUserStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-status/
   *
   * @param status The state to put the listed accounts into, taken from the route. Only `Active`, which enables an account,  and `Terminated`, which disables it, are accepted; any other value is rejected with 400. (required)
   * @param updateMembersRequestDto The accounts to enable or disable. Only `userIds` is read by this operation; `resendAll` belongs to the  invitation operations and is ignored here. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserStatus(@javax.annotation.Nonnull EmployeeStatus status, @javax.annotation.Nonnull UpdateMembersRequestDto updateMembersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersRequestDto;
    
    // verify the required parameter 'status' is set
    if (status == null) {
      throw new ApiException(400, "Missing the required parameter 'status' when calling updateUserStatus");
    }
    
    // verify the required parameter 'updateMembersRequestDto' is set
    if (updateMembersRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'updateMembersRequestDto' when calling updateUserStatus");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/status/{status}"
      .replaceAll("\\{" + "status" + "\\}", apiClient.escapeString(apiClient.parameterToString(status)));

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
