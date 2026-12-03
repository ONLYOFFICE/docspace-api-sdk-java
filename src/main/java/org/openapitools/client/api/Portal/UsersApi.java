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

package org.openapitools.client.api.Portal;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.EmployeeType;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.Int64Wrapper;
import org.openapitools.client.model.InvitationLinkCreateRequestDto;
import org.openapitools.client.model.InvitationLinkDeleteRequestDto;
import org.openapitools.client.model.InvitationLinkUpdateRequestDto;
import org.openapitools.client.model.InvitationLinkWrapper;
import org.openapitools.client.model.PortalUserWrapper;
import org.openapitools.client.model.StringWrapper;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class UsersApi extends BaseApi {

  public UsersApi() {
    super(Configuration.getDefaultApiClient());
  }

  public UsersApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Create an invitation link
   * Creates the invitation link of the portal for one role and returns it with the URL to share. If inviting members  is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can create a  link for any role. A DocSpace admin can create the `RoomAdmin` and `User` links, and a room admin only the  `User` link. Other callers get 403. The call changes data. A role has at most one link, so a repeated call  returns 400. To change an existing link, use `PUT api/2.0/portal/users/invitationlink`. Without `expiration`,  the link never expires. Without `maxUseCount`, it has no use limit. The answer has the `id` that the update and  delete calls need. The call returns 400 for another role, an `expiration` in the past, or a `maxUseCount` out of  range. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid seat is free. It also returns 402  for such a link if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows.
   *
   * REST API Reference for createInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-invitation-link/
   *
   * @param invitationLinkCreateRequestDto  (optional)
   * @return InvitationLinkWrapper
   * @throws ApiException if fails to make API call
   */
  public InvitationLinkWrapper createInvitationLink(@javax.annotation.Nullable InvitationLinkCreateRequestDto invitationLinkCreateRequestDto) throws ApiException {
    return this.createInvitationLink(invitationLinkCreateRequestDto, Collections.emptyMap());
  }


  /**
   * Create an invitation link
   * Creates the invitation link of the portal for one role and returns it with the URL to share. If inviting members  is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can create a  link for any role. A DocSpace admin can create the `RoomAdmin` and `User` links, and a room admin only the  `User` link. Other callers get 403. The call changes data. A role has at most one link, so a repeated call  returns 400. To change an existing link, use `PUT api/2.0/portal/users/invitationlink`. Without `expiration`,  the link never expires. Without `maxUseCount`, it has no use limit. The answer has the `id` that the update and  delete calls need. The call returns 400 for another role, an `expiration` in the past, or a `maxUseCount` out of  range. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid seat is free. It also returns 402  for such a link if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows.
   *
   * REST API Reference for createInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-invitation-link/
   *
   * @param invitationLinkCreateRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return InvitationLinkWrapper
   * @throws ApiException if fails to make API call
   */
  public InvitationLinkWrapper createInvitationLink(@javax.annotation.Nullable InvitationLinkCreateRequestDto invitationLinkCreateRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = invitationLinkCreateRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/users/invitationlink";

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

    TypeReference<InvitationLinkWrapper> localVarReturnType = new TypeReference<InvitationLinkWrapper>() {};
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
   * Delete an invitation link
   * Deletes an invitation link of the portal by its `id`. Its URL then stops letting anyone join, and the accounts  that joined through it stay. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`,  the call returns 403. The portal owner can delete every link. A DocSpace admin can delete the `RoomAdmin` and  `User` links, and a room admin only the `User` link. Other callers get 403. The call cannot be undone. A  repeated call or an unknown `id` returns 404. A body without `id` returns 400. A new link for the role gets a  new `id` and URL, and its use count starts from zero. To create it, use  `POST api/2.0/portal/users/invitationlink`. To stop invitations and keep the links, turn inviting off with  `PUT api/2.0/settings/invitationsettings`. The links then stop working until you turn it on again.
   *
   * REST API Reference for deleteInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-invitation-link/
   *
   * @param invitationLinkDeleteRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper deleteInvitationLink(@javax.annotation.Nullable InvitationLinkDeleteRequestDto invitationLinkDeleteRequestDto) throws ApiException {
    return this.deleteInvitationLink(invitationLinkDeleteRequestDto, Collections.emptyMap());
  }


  /**
   * Delete an invitation link
   * Deletes an invitation link of the portal by its `id`. Its URL then stops letting anyone join, and the accounts  that joined through it stay. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`,  the call returns 403. The portal owner can delete every link. A DocSpace admin can delete the `RoomAdmin` and  `User` links, and a room admin only the `User` link. Other callers get 403. The call cannot be undone. A  repeated call or an unknown `id` returns 404. A body without `id` returns 400. A new link for the role gets a  new `id` and URL, and its use count starts from zero. To create it, use  `POST api/2.0/portal/users/invitationlink`. To stop invitations and keep the links, turn inviting off with  `PUT api/2.0/settings/invitationsettings`. The links then stop working until you turn it on again.
   *
   * REST API Reference for deleteInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-invitation-link/
   *
   * @param invitationLinkDeleteRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper deleteInvitationLink(@javax.annotation.Nullable InvitationLinkDeleteRequestDto invitationLinkDeleteRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = invitationLinkDeleteRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/users/invitationlink";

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

  /**
   * Get a legacy invitation link
   * Returns an invitation URL for the role in `employeeType`, and is deprecated. Use  `POST api/2.0/portal/users/invitationlink` and the other operations under that path instead. Anyone who opens  the URL can join the portal with that role. The portal does not store the link, so you cannot list or revoke  it later. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`, the call  returns 403. The caller needs the right to add users of that role. Only the portal owner gets a DocSpace admin  link. Other callers get an empty string instead of an error. The call is read-only, and you can repeat it.  Each call returns an equivalent link as a bare string. The link is signed for the calling account and has no  use limit. It expires with the email key lifetime of the portal, by default after 7 days.
   *
   * REST API Reference for getInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link/
   *
   * @param employeeType The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it. (required)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public StringWrapper getInvitationLink(@javax.annotation.Nonnull EmployeeType employeeType) throws ApiException {
    return this.getInvitationLink(employeeType, Collections.emptyMap());
  }


  /**
   * Get a legacy invitation link
   * Returns an invitation URL for the role in `employeeType`, and is deprecated. Use  `POST api/2.0/portal/users/invitationlink` and the other operations under that path instead. Anyone who opens  the URL can join the portal with that role. The portal does not store the link, so you cannot list or revoke  it later. If inviting members is turned off in `GET api/2.0/settings/invitationsettings`, the call  returns 403. The caller needs the right to add users of that role. Only the portal owner gets a DocSpace admin  link. Other callers get an empty string instead of an error. The call is read-only, and you can repeat it.  Each call returns an equivalent link as a bare string. The link is signed for the calling account and has no  use limit. It expires with the email key lifetime of the portal, by default after 7 days.
   *
   * REST API Reference for getInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link/
   *
   * @param employeeType The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public StringWrapper getInvitationLink(@javax.annotation.Nonnull EmployeeType employeeType, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'employeeType' is set
    if (employeeType == null) {
      throw new ApiException(400, "Missing the required parameter 'employeeType' when calling getInvitationLink");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/users/invite/{employeeType}"
      .replaceAll("\\{" + "employeeType" + "\\}", apiClient.escapeString(apiClient.parameterToString(employeeType)));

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
   * Get an invitation link by role
   * Returns the invitation link of the portal for one role, with its URL, deadline, and use count. If inviting  members is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can  read every link. A DocSpace admin can read the `RoomAdmin` and `User` links, and a room admin only the `User`  link. Other callers get 403. The call is read-only. If the role has no link yet, the call returns 200 with no  link. To create one, use `POST api/2.0/portal/users/invitationlink`. The call returns 400 for a role other than  `DocSpaceAdmin`, `RoomAdmin`, or `User`. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid  seat is free. It also returns 402 for such a link if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. It returns 402 even when the role has no link.
   *
   * REST API Reference for getInvitationLinkByEmployeeType Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link-by-employee-type/
   *
   * @param employeeType The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it. (required)
   * @return InvitationLinkWrapper
   * @throws ApiException if fails to make API call
   */
  public InvitationLinkWrapper getInvitationLinkByEmployeeType(@javax.annotation.Nonnull EmployeeType employeeType) throws ApiException {
    return this.getInvitationLinkByEmployeeType(employeeType, Collections.emptyMap());
  }


  /**
   * Get an invitation link by role
   * Returns the invitation link of the portal for one role, with its URL, deadline, and use count. If inviting  members is turned off in `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can  read every link. A DocSpace admin can read the `RoomAdmin` and `User` links, and a room admin only the `User`  link. Other callers get 403. The call is read-only. If the role has no link yet, the call returns 200 with no  link. To create one, use `POST api/2.0/portal/users/invitationlink`. The call returns 400 for a role other than  `DocSpaceAdmin`, `RoomAdmin`, or `User`. For a `RoomAdmin` or `DocSpaceAdmin` link, it returns 402 if no paid  seat is free. It also returns 402 for such a link if the tariff is restricted, as `restricted` of  `GET api/2.0/portal/tariff` shows. It returns 402 even when the role has no link.
   *
   * REST API Reference for getInvitationLinkByEmployeeType Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-invitation-link-by-employee-type/
   *
   * @param employeeType The role whoever follows the link joins with. Only `DocSpaceAdmin`, `RoomAdmin` and `User` have a link; any  other role is refused. The portal keeps at most one link per role, so this value alone identifies it. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return InvitationLinkWrapper
   * @throws ApiException if fails to make API call
   */
  public InvitationLinkWrapper getInvitationLinkByEmployeeType(@javax.annotation.Nonnull EmployeeType employeeType, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'employeeType' is set
    if (employeeType == null) {
      throw new ApiException(400, "Missing the required parameter 'employeeType' when calling getInvitationLinkByEmployeeType");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/users/invitationlink/{employeeType}"
      .replaceAll("\\{" + "employeeType" + "\\}", apiClient.escapeString(apiClient.parameterToString(employeeType)));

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

    TypeReference<InvitationLinkWrapper> localVarReturnType = new TypeReference<InvitationLinkWrapper>() {};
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
   * Get a number of portal users
   * Returns how many accounts of the portal have the active status, of every user type. Disabled and deleted  accounts are not counted. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call is read-only. The answer is a number, not an object. To compare  it with the allowance, use `countUser` and `countPaidUser` of `GET api/2.0/portal/quota`. To list the accounts  or filter them by type, group, or status, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for getPortalUsersCount Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-users-count/
   *
   * @return Int64Wrapper
   * @throws ApiException if fails to make API call
   */
  public Int64Wrapper getPortalUsersCount() throws ApiException {
    return this.getPortalUsersCount(Collections.emptyMap());
  }


  /**
   * Get a number of portal users
   * Returns how many accounts of the portal have the active status, of every user type. Disabled and deleted  accounts are not counted. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call is read-only. The answer is a number, not an object. To compare  it with the allowance, use `countUser` and `countPaidUser` of `GET api/2.0/portal/quota`. To list the accounts  or filter them by type, group, or status, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for getPortalUsersCount Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-users-count/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return Int64Wrapper
   * @throws ApiException if fails to make API call
   */
  public Int64Wrapper getPortalUsersCount(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/userscount";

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

    TypeReference<Int64Wrapper> localVarReturnType = new TypeReference<Int64Wrapper>() {};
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
   * Get a portal user
   * Returns an account of the current portal by its ID, in the internal user format. Any signed-in user can read  their own profile. A DocSpace admin can read any account. A room admin can read any account except a guest  they have no relation with. A user or a guest can read only their own profile. Other callers get 403, even for  an ID that does not exist. The call is read-only. It returns 404 for an unknown ID or a system account. To  read your own profile, use `GET api/2.0/people/@self`. To get the account in the People format, with groups,  quota, and access data, use `GET api/2.0/people/{userId}`.
   *
   * REST API Reference for getUserById Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-by-id/
   *
   * @param userId The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. An ID belonging to  no account of this portal and an ID of an internal system account are both answered as not found. (required)
   * @return PortalUserWrapper
   * @throws ApiException if fails to make API call
   */
  public PortalUserWrapper getUserById(@javax.annotation.Nonnull UUID userId) throws ApiException {
    return this.getUserById(userId, Collections.emptyMap());
  }


  /**
   * Get a portal user
   * Returns an account of the current portal by its ID, in the internal user format. Any signed-in user can read  their own profile. A DocSpace admin can read any account. A room admin can read any account except a guest  they have no relation with. A user or a guest can read only their own profile. Other callers get 403, even for  an ID that does not exist. The call is read-only. It returns 404 for an unknown ID or a system account. To  read your own profile, use `GET api/2.0/people/@self`. To get the account in the People format, with groups,  quota, and access data, use `GET api/2.0/people/{userId}`.
   *
   * REST API Reference for getUserById Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-by-id/
   *
   * @param userId The portal account the operation acts on, by user ID as `GET api/2.0/people` reports it. An ID belonging to  no account of this portal and an ID of an internal system account are both answered as not found. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalUserWrapper
   * @throws ApiException if fails to make API call
   */
  public PortalUserWrapper getUserById(@javax.annotation.Nonnull UUID userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling getUserById");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/users/{userId}"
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

    TypeReference<PortalUserWrapper> localVarReturnType = new TypeReference<PortalUserWrapper>() {};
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
   * Mark a gift message as read
   * Marks the open-source gift message as read for the calling user, so the app stops showing it. Any signed-in  user can call it. The portal saves the flag per user, so other accounts still see the message. The call  changes data, and you can repeat it. It returns success even if saving fails. In that case, it only writes the  error to the portal log. So a success does not prove that the portal saved the flag. No operation reads the  flag or clears it again.
   *
   * REST API Reference for markGiftMessageAsRead Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/mark-gift-message-as-read/
   *
   * @throws ApiException if fails to make API call
   */
  public void markGiftMessageAsRead() throws ApiException {
    this.markGiftMessageAsRead(Collections.emptyMap());
  }


  /**
   * Mark a gift message as read
   * Marks the open-source gift message as read for the calling user, so the app stops showing it. Any signed-in  user can call it. The portal saves the flag per user, so other accounts still see the message. The call  changes data, and you can repeat it. It returns success even if saving fails. In that case, it only writes the  error to the portal log. So a success does not prove that the portal saved the flag. No operation reads the  flag or clears it again.
   *
   * REST API Reference for markGiftMessageAsRead Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/mark-gift-message-as-read/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void markGiftMessageAsRead(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/present/mark";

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
        null
    );
  }

  /**
   * Send congratulations
   * Sends the welcome email of a newly registered portal to its owner, named in `userid`. Anyone can call it  without signing in. Instead of a token, `key` must be the confirmation key of the sign-in link for that account.  The key works for one hour. The call returns 403 for another account, or a wrong, foreign, or expired key, and  then sends nothing. The call changes data. Call it once, right after registration. Each repeated call with a  valid key sends the emails again. On a hosted portal, the password link of the earlier email then stops  working. If the installation requires SMS or an authenticator app after registration, the call turns that  method on for the portal. It skips this step for an internal test address. On a hosted portal in custom mode,  the call also sends the registration data to the sales address. The call returns no data.
   *
   * REST API Reference for sendCongratulations Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-congratulations/
   *
   * @param userid The account the welcome letter is addressed to, by portal user ID. The key in `key` has to have been issued  for this same account, so the pair is what authorises the call. (required)
   * @param key The confirmation key from the sign-in link the portal issued for that account, which stands in for a token  here. It is accepted for one hour after it was created; a wrong, foreign or expired key answers 403 and sends  nothing. (required)
   * @throws ApiException if fails to make API call
   */
  public void sendCongratulations(@javax.annotation.Nonnull UUID userid, @javax.annotation.Nonnull String key) throws ApiException {
    this.sendCongratulations(userid, key, Collections.emptyMap());
  }


  /**
   * Send congratulations
   * Sends the welcome email of a newly registered portal to its owner, named in `userid`. Anyone can call it  without signing in. Instead of a token, `key` must be the confirmation key of the sign-in link for that account.  The key works for one hour. The call returns 403 for another account, or a wrong, foreign, or expired key, and  then sends nothing. The call changes data. Call it once, right after registration. Each repeated call with a  valid key sends the emails again. On a hosted portal, the password link of the earlier email then stops  working. If the installation requires SMS or an authenticator app after registration, the call turns that  method on for the portal. It skips this step for an internal test address. On a hosted portal in custom mode,  the call also sends the registration data to the sales address. The call returns no data.
   *
   * REST API Reference for sendCongratulations Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-congratulations/
   *
   * @param userid The account the welcome letter is addressed to, by portal user ID. The key in `key` has to have been issued  for this same account, so the pair is what authorises the call. (required)
   * @param key The confirmation key from the sign-in link the portal issued for that account, which stands in for a token  here. It is accepted for one hour after it was created; a wrong, foreign or expired key answers 403 and sends  nothing. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void sendCongratulations(@javax.annotation.Nonnull UUID userid, @javax.annotation.Nonnull String key, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userid' is set
    if (userid == null) {
      throw new ApiException(400, "Missing the required parameter 'userid' when calling sendCongratulations");
    }
    
    // verify the required parameter 'key' is set
    if (key == null) {
      throw new ApiException(400, "Missing the required parameter 'key' when calling sendCongratulations");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/sendcongratulations";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("userid", userid));
    localVarQueryParams.addAll(apiClient.parameterToPair("key", key));
      
    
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
        null
    );
  }

  /**
   * Update an invitation link
   * Changes the deadline and the use limit of an invitation link by its `id`. The call applies the whole body. So a  missing `expiration` removes the deadline, and a missing `maxUseCount` removes the use limit. You cannot change  the role of a link. To do this, delete the link and create a new one. If inviting members is turned off in  `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can change every link. A  DocSpace admin can change the `RoomAdmin` and `User` links, and a room admin only the `User` link. Other  callers get 403. The call changes data, and you can repeat it with the same body. It keeps the use count of the  link. After `expiration` passes, a repeated call returns 400. The call returns the whole link as it now stands.  If no link has this `id`, the call returns 404. The call returns 400 for an `expiration` in the past or a  `maxUseCount` out of range. It also returns 400 if `maxUseCount` is lower than the `currentUseCount` of the  link.
   *
   * REST API Reference for updateInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-link/
   *
   * @param invitationLinkUpdateRequestDto  (optional)
   * @return InvitationLinkWrapper
   * @throws ApiException if fails to make API call
   */
  public InvitationLinkWrapper updateInvitationLink(@javax.annotation.Nullable InvitationLinkUpdateRequestDto invitationLinkUpdateRequestDto) throws ApiException {
    return this.updateInvitationLink(invitationLinkUpdateRequestDto, Collections.emptyMap());
  }


  /**
   * Update an invitation link
   * Changes the deadline and the use limit of an invitation link by its `id`. The call applies the whole body. So a  missing `expiration` removes the deadline, and a missing `maxUseCount` removes the use limit. You cannot change  the role of a link. To do this, delete the link and create a new one. If inviting members is turned off in  `GET api/2.0/settings/invitationsettings`, the call returns 403. The portal owner can change every link. A  DocSpace admin can change the `RoomAdmin` and `User` links, and a room admin only the `User` link. Other  callers get 403. The call changes data, and you can repeat it with the same body. It keeps the use count of the  link. After `expiration` passes, a repeated call returns 400. The call returns the whole link as it now stands.  If no link has this `id`, the call returns 404. The call returns 400 for an `expiration` in the past or a  `maxUseCount` out of range. It also returns 400 if `maxUseCount` is lower than the `currentUseCount` of the  link.
   *
   * REST API Reference for updateInvitationLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-link/
   *
   * @param invitationLinkUpdateRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return InvitationLinkWrapper
   * @throws ApiException if fails to make API call
   */
  public InvitationLinkWrapper updateInvitationLink(@javax.annotation.Nullable InvitationLinkUpdateRequestDto invitationLinkUpdateRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = invitationLinkUpdateRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/users/invitationlink";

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

    TypeReference<InvitationLinkWrapper> localVarReturnType = new TypeReference<InvitationLinkWrapper>() {};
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
