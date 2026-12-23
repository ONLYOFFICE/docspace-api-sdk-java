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

import org.openapitools.client.model.EmployeeArrayWrapper;
import org.openapitools.client.model.EmployeeFullArrayWrapper;
import org.openapitools.client.model.EmployeeFullWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.InviteUsersRequestDto;
import org.openapitools.client.model.MemberRequestDto;
import org.openapitools.client.model.SortOrder;
import org.openapitools.client.model.TokenDiagnosticsWrapper;
import org.openapitools.client.model.UpdateMemberCultureRequest;
import org.openapitools.client.model.UpdateMemberRequestDto;
import org.openapitools.client.model.UpdateMembersRequestDto;
import org.openapitools.client.model.UserExistsResponseWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class ProfilesApi extends BaseApi {

  public ProfilesApi() {
    super(Configuration.getDefaultApiClient());
  }

  public ProfilesApi(ApiClient apiClient) {
    super(apiClient);
  }

  private String fields;

  /**
   * Specifies which fields should be included in the API response.
   * @param fields A comma-separated list of field paths to include in the response
   * @return this (for method chaining)
   */
  public ProfilesApi withFields(String fields) {
      this.fields = fields;
      return this;
  }

  /**
   * Add a user
   * Creates an account in the portal. An admin can add a person directly, or a person can accept an invitation link.  To accept a link, set `fromInviteLink` to true and pass the `key` of the link. The link then sets the account  type, and the call ignores `type`. If the link is invalid or expired, the call returns 403. Without a link, a  room admin can create a user, and a DocSpace admin can also create a room admin. Only the portal owner can  create a DocSpace admin. Other callers get 403. Without a link, the `Guest` type also returns 403. The call also  returns 403 if the portal does not allow inviting members, or guests for a guest link. The call changes data. A  repeated call with the same email returns 400. With an invitation link that `POST api/2.0/people/invite`  emailed, a repeat returns 403. If `password` breaks the portal password policy, the call returns 400. It also  returns 400 if the first and last names are not valid. Without `password` and `passwordHash`, the portal sets a  random password that nobody knows. Without a free paid seat, the call creates a user instead. If the user limit  is also reached, it returns 402. So check the type flags of the returned profile, such as `isRoomAdmin`. If the  tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows, creating an account of any type  returns 402. The call also downloads the avatar from `files`. If the portal refuses that URL, the call returns  403 and creates no account. If its server returns an error, the call also returns 403. Any failed download keeps  the created account. To invite several people by email, use `POST api/2.0/people/invite`.  Raises the `user.created` webhook after the portal saves the avatar from `files`, if any, but not if the download fails.
   *
   * REST API Reference for addMember Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-member/
   *
   * @param memberRequestDto  (optional)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper addMember(@javax.annotation.Nullable MemberRequestDto memberRequestDto) throws ApiException {
    return this.addMember(memberRequestDto, Collections.emptyMap());
  }


  /**
   * Add a user
   * Creates an account in the portal. An admin can add a person directly, or a person can accept an invitation link.  To accept a link, set `fromInviteLink` to true and pass the `key` of the link. The link then sets the account  type, and the call ignores `type`. If the link is invalid or expired, the call returns 403. Without a link, a  room admin can create a user, and a DocSpace admin can also create a room admin. Only the portal owner can  create a DocSpace admin. Other callers get 403. Without a link, the `Guest` type also returns 403. The call also  returns 403 if the portal does not allow inviting members, or guests for a guest link. The call changes data. A  repeated call with the same email returns 400. With an invitation link that `POST api/2.0/people/invite`  emailed, a repeat returns 403. If `password` breaks the portal password policy, the call returns 400. It also  returns 400 if the first and last names are not valid. Without `password` and `passwordHash`, the portal sets a  random password that nobody knows. Without a free paid seat, the call creates a user instead. If the user limit  is also reached, it returns 402. So check the type flags of the returned profile, such as `isRoomAdmin`. If the  tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows, creating an account of any type  returns 402. The call also downloads the avatar from `files`. If the portal refuses that URL, the call returns  403 and creates no account. If its server returns an error, the call also returns 403. Any failed download keeps  the created account. To invite several people by email, use `POST api/2.0/people/invite`.  Raises the `user.created` webhook after the portal saves the avatar from `files`, if any, but not if the download fails.
   *
   * REST API Reference for addMember Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-member/
   *
   * @param memberRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper addMember(@javax.annotation.Nullable MemberRequestDto memberRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = memberRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people";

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
   * Check whether an email is taken
   * Returns whether an email address belongs to an account, and the status of that account. Pass the address in  `email`, or encrypted in `encemail` as an invitation link has it. If both are missing, the call returns 400. It  also returns 400 for a malformed address or one over 255 characters. Any signed-in user can call it, including a  guest. The token of an invitation link or a guest sharing link also works. The call is read-only and works on an  unpaid portal. If no account has the address, the response has no `status`. The call does not say who owns the  address. For the profile, use `GET api/2.0/people/email`.
   *
   * REST API Reference for checkUserExistsByEmail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-user-exists-by-email/
   *
   * @param email The user email address. (optional)
   * @param encemail The user encrypted email address. (optional)
   * @param culture Culture (optional)
   * @return UserExistsResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public UserExistsResponseWrapper checkUserExistsByEmail(@javax.annotation.Nullable String email, @javax.annotation.Nullable String encemail, @javax.annotation.Nullable String culture) throws ApiException {
    return this.checkUserExistsByEmail(email, encemail, culture, Collections.emptyMap());
  }


  /**
   * Check whether an email is taken
   * Returns whether an email address belongs to an account, and the status of that account. Pass the address in  `email`, or encrypted in `encemail` as an invitation link has it. If both are missing, the call returns 400. It  also returns 400 for a malformed address or one over 255 characters. Any signed-in user can call it, including a  guest. The token of an invitation link or a guest sharing link also works. The call is read-only and works on an  unpaid portal. If no account has the address, the response has no `status`. The call does not say who owns the  address. For the profile, use `GET api/2.0/people/email`.
   *
   * REST API Reference for checkUserExistsByEmail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-user-exists-by-email/
   *
   * @param email The user email address. (optional)
   * @param encemail The user encrypted email address. (optional)
   * @param culture Culture (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return UserExistsResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public UserExistsResponseWrapper checkUserExistsByEmail(@javax.annotation.Nullable String email, @javax.annotation.Nullable String encemail, @javax.annotation.Nullable String culture, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/exists";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("email", email));
    localVarQueryParams.addAll(apiClient.parameterToPair("encemail", encemail));
    localVarQueryParams.addAll(apiClient.parameterToPair("culture", culture));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<UserExistsResponseWrapper> localVarReturnType = new TypeReference<UserExistsResponseWrapper>() {};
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
   * Delete a user
   * Deletes an account and queues the deletion of its data. First disable the account with the `Terminated` status  of `PUT api/2.0/people/status/{status}`. Otherwise the call returns 403. Requires a DocSpace admin. Other  callers get 403. Only the portal owner can delete a DocSpace admin. The call also returns 403 for a system  account or an LDAP account. If no account has the ID, the call returns 404. The call cannot be undone, and a  repeated call returns 404. The account disappears immediately, with its avatar, group memberships, file shares,  and OAuth apps. A queued job then deletes its data, including its chat threads in AI projects with their files.  To track the job, use `GET api/2.0/people/remove/progress/{userId}`. If the account shared files from its own  section, the job moves them to a new folder of the caller. A private room stays with the account if neither the  caller nor the portal owner holds an encryption key. Then `keptPrivateRoomIds` of the progress names it. To move  rooms and shared files to another user first, use `POST api/2.0/people/reassign/start`. While a reassignment of  the account's data runs, the call returns 409. If the OAuth service does not answer or fails, the call returns  502 and deletes nothing. If the data deletion queue is busy, the call returns 503 and keeps the account. The  call returns the profile as it was before the deletion. To delete several accounts, use `PUT  api/2.0/people/delete`.  Raises the `user.deleted` webhook. Raises the `folder.created` webhook once the data deletion job creates a folder for the files that the account shared.
   *
   * REST API Reference for deleteMember Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member/
   *
   * @param userId The user ID. (required)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper deleteMember(@javax.annotation.Nonnull String userId) throws ApiException {
    return this.deleteMember(userId, Collections.emptyMap());
  }


  /**
   * Delete a user
   * Deletes an account and queues the deletion of its data. First disable the account with the `Terminated` status  of `PUT api/2.0/people/status/{status}`. Otherwise the call returns 403. Requires a DocSpace admin. Other  callers get 403. Only the portal owner can delete a DocSpace admin. The call also returns 403 for a system  account or an LDAP account. If no account has the ID, the call returns 404. The call cannot be undone, and a  repeated call returns 404. The account disappears immediately, with its avatar, group memberships, file shares,  and OAuth apps. A queued job then deletes its data, including its chat threads in AI projects with their files.  To track the job, use `GET api/2.0/people/remove/progress/{userId}`. If the account shared files from its own  section, the job moves them to a new folder of the caller. A private room stays with the account if neither the  caller nor the portal owner holds an encryption key. Then `keptPrivateRoomIds` of the progress names it. To move  rooms and shared files to another user first, use `POST api/2.0/people/reassign/start`. While a reassignment of  the account's data runs, the call returns 409. If the OAuth service does not answer or fails, the call returns  502 and deletes nothing. If the data deletion queue is busy, the call returns 503 and keeps the account. The  call returns the profile as it was before the deletion. To delete several accounts, use `PUT  api/2.0/people/delete`.  Raises the `user.deleted` webhook. Raises the `folder.created` webhook once the data deletion job creates a folder for the files that the account shared.
   *
   * REST API Reference for deleteMember Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member/
   *
   * @param userId The user ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper deleteMember(@javax.annotation.Nonnull String userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling deleteMember");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/{userId}"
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

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Close my own profile
   * Disables the account of the caller at the request of its owner. This is the second step of self-removal. The  first step, `PUT api/2.0/people/self/delete`, emails the confirmation link. Sign the request with the  confirmation token from that link. The portal owner and an LDAP account get 403. If the account no longer  exists, the call returns 401. The call changes data, and a repeated call with the same token returns 401. It  sets the `Terminated` status, ends all sessions of the account, and notifies the DocSpace admins. It also  deletes the file keys of private rooms of the account. The owner of a private room gets 403. The account then  cannot sign in. The call keeps its rooms, files, and group memberships. A DocSpace admin can then delete  the account with `DELETE api/2.0/people/{userId}`. Until then, `PUT api/2.0/people/status/{status}` can enable  it again. The call returns the profile with the new status.  Raises the `user.updated` webhook and not `user.deleted`.
   *
   * REST API Reference for deleteProfile Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-profile/
   *
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper deleteProfile() throws ApiException {
    return this.deleteProfile(Collections.emptyMap());
  }


  /**
   * Close my own profile
   * Disables the account of the caller at the request of its owner. This is the second step of self-removal. The  first step, `PUT api/2.0/people/self/delete`, emails the confirmation link. Sign the request with the  confirmation token from that link. The portal owner and an LDAP account get 403. If the account no longer  exists, the call returns 401. The call changes data, and a repeated call with the same token returns 401. It  sets the `Terminated` status, ends all sessions of the account, and notifies the DocSpace admins. It also  deletes the file keys of private rooms of the account. The owner of a private room gets 403. The account then  cannot sign in. The call keeps its rooms, files, and group memberships. A DocSpace admin can then delete  the account with `DELETE api/2.0/people/{userId}`. Until then, `PUT api/2.0/people/status/{status}` can enable  it again. The call returns the profile with the new status.  Raises the `user.updated` webhook and not `user.deleted`.
   *
   * REST API Reference for deleteProfile Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-profile/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper deleteProfile(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/@self";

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

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Get the active profiles
   * Returns a page of the active accounts of the portal, with full profiles. The list has no disabled accounts and  no pending invitations. For them, use `GET api/2.0/people/status/{status}`. Requires a room admin, a DocSpace  admin, or an admin of the People module. Other callers get 403. The call is read-only. The response has the  total number of matches. If `count` is out of range, the call returns 400. With `filterBy` set to `group`,  `filterValue` is a group ID. The call then also matches that ID against names and emails, so it usually finds  nothing. To filter by group, use `GET api/2.0/people/filter` with `groupId`.
   *
   * REST API Reference for getAllProfiles Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-profiles/
   *
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterBy The only recognised value is `group`, which makes `filterValue` the ID of the group to keep the members of.  Any other value, and omitting the field, applies no group filter. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the name and the email of the account, case-insensitively. Omit it to apply no  text filter. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getAllProfiles(@javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAllProfiles(count, startIndex, filterBy, sortBy, sortOrder, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Get the active profiles
   * Returns a page of the active accounts of the portal, with full profiles. The list has no disabled accounts and  no pending invitations. For them, use `GET api/2.0/people/status/{status}`. Requires a room admin, a DocSpace  admin, or an admin of the People module. Other callers get 403. The call is read-only. The response has the  total number of matches. If `count` is out of range, the call returns 400. With `filterBy` set to `group`,  `filterValue` is a group ID. The call then also matches that ID against names and emails, so it usually finds  nothing. To filter by group, use `GET api/2.0/people/filter` with `groupId`.
   *
   * REST API Reference for getAllProfiles Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-all-profiles/
   *
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterBy The only recognised value is `group`, which makes `filterValue` the ID of the group to keep the members of.  Any other value, and omitting the field, applies no group filter. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the name and the email of the account, case-insensitively. Omit it to apply no  text filter. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getAllProfiles(@javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterBy", filterBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    if (this.fields != null)
      localVarHeaderParams.put("fields", this.fields);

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
   * Get user claims
   * Returns the account name and all claims of the token or cookie that authenticated the current request. Use it to  find out which account a token belongs to and which scopes and roles it has. Any signed-in user can call it,  including a guest. It reports only on the caller. The call is read-only. Each claim comes as one `type:value`  string, in the order of authentication. The name `Unknown Name` means that the identity has no name claim. To  read the profile of the caller, use `GET api/2.0/people/@self`.
   *
   * REST API Reference for getClaims Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-claims/
   *
   * @return TokenDiagnosticsWrapper
   * @throws ApiException if fails to make API call
   */
  public TokenDiagnosticsWrapper getClaims() throws ApiException {
    return this.getClaims(Collections.emptyMap());
  }


  /**
   * Get user claims
   * Returns the account name and all claims of the token or cookie that authenticated the current request. Use it to  find out which account a token belongs to and which scopes and roles it has. Any signed-in user can call it,  including a guest. It reports only on the caller. The call is read-only. Each claim comes as one `type:value`  string, in the order of authentication. The name `Unknown Name` means that the identity has no name claim. To  read the profile of the caller, use `GET api/2.0/people/@self`.
   *
   * REST API Reference for getClaims Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-claims/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TokenDiagnosticsWrapper
   * @throws ApiException if fails to make API call
   */
  public TokenDiagnosticsWrapper getClaims(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/tokendiagnostics";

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

    TypeReference<TokenDiagnosticsWrapper> localVarReturnType = new TypeReference<TokenDiagnosticsWrapper>() {};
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
   * Get a profile by user email
   * Returns the full profile of the account with an email address. Pass the address in `email`, or encrypted in  `encemail` as an invitation link has it. If both are missing, the call returns 400. It also returns 400 for a  malformed address or one over 255 characters. Any signed-in user can call it. If the caller cannot see the  account, the call returns 403. A guest, for example, sees only the accounts related to it. If no account has the  address, the call returns 404. The call is read-only. The `culture` parameter only sets the language of the  error message. To check an address without the right to see its owner, use `GET api/2.0/people/exists`.
   *
   * REST API Reference for getProfileByEmail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-profile-by-email/
   *
   * @param email The user email address. (optional)
   * @param encemail The user encrypted email address. (optional)
   * @param culture Culture (optional)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper getProfileByEmail(@javax.annotation.Nullable String email, @javax.annotation.Nullable String encemail, @javax.annotation.Nullable String culture) throws ApiException {
    return this.getProfileByEmail(email, encemail, culture, Collections.emptyMap());
  }


  /**
   * Get a profile by user email
   * Returns the full profile of the account with an email address. Pass the address in `email`, or encrypted in  `encemail` as an invitation link has it. If both are missing, the call returns 400. It also returns 400 for a  malformed address or one over 255 characters. Any signed-in user can call it. If the caller cannot see the  account, the call returns 403. A guest, for example, sees only the accounts related to it. If no account has the  address, the call returns 404. The call is read-only. The `culture` parameter only sets the language of the  error message. To check an address without the right to see its owner, use `GET api/2.0/people/exists`.
   *
   * REST API Reference for getProfileByEmail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-profile-by-email/
   *
   * @param email The user email address. (optional)
   * @param encemail The user encrypted email address. (optional)
   * @param culture Culture (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper getProfileByEmail(@javax.annotation.Nullable String email, @javax.annotation.Nullable String encemail, @javax.annotation.Nullable String culture, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/email";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("email", email));
    localVarQueryParams.addAll(apiClient.parameterToPair("encemail", encemail));
    localVarQueryParams.addAll(apiClient.parameterToPair("culture", culture));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Get a profile by user ID
   * Returns the profile of an account by its user name or ID. The call looks for a user name first, then for an ID.  Any signed-in user can call it. If the caller cannot see the account, the call returns 403. A guest, for  example, sees only the accounts related to it. If nothing matches, the call returns 404. A request with the  token of an invitation link skips the visibility check. It gets a short profile with only the identifying  fields. The call is read-only and works on an unpaid portal. For the profile of the caller, use  `GET api/2.0/people/@self`.
   *
   * REST API Reference for getProfileByUserId Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-profile-by-user-id/
   *
   * @param userId The user ID. (required)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper getProfileByUserId(@javax.annotation.Nonnull String userId) throws ApiException {
    return this.getProfileByUserId(userId, Collections.emptyMap());
  }


  /**
   * Get a profile by user ID
   * Returns the profile of an account by its user name or ID. The call looks for a user name first, then for an ID.  Any signed-in user can call it. If the caller cannot see the account, the call returns 403. A guest, for  example, sees only the accounts related to it. If nothing matches, the call returns 404. A request with the  token of an invitation link skips the visibility check. It gets a short profile with only the identifying  fields. The call is read-only and works on an unpaid portal. For the profile of the caller, use  `GET api/2.0/people/@self`.
   *
   * REST API Reference for getProfileByUserId Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-profile-by-user-id/
   *
   * @param userId The user ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper getProfileByUserId(@javax.annotation.Nonnull String userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling getProfileByUserId");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/{userId}"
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

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Get my profile
   * Returns the profile of the caller, with session details that no other call returns. Any signed-in user can call  it, including a guest. The call is read-only and works on an unpaid portal. Only this call fills `theme`,  `pluginTheme`, `loginEventId`, `hasPersonalFolder`, and `authCookieLifetime`. The `authCookieLifetime` field has  the seconds left in the session. The call fills it only if less than a day is left or the portal has a custom  session lifetime. So an empty value does not mean an endless session. To read another account, use  `GET api/2.0/people/{userId}`.
   *
   * REST API Reference for getSelfProfile Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-self-profile/
   *
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper getSelfProfile() throws ApiException {
    return this.getSelfProfile(Collections.emptyMap());
  }


  /**
   * Get my profile
   * Returns the profile of the caller, with session details that no other call returns. Any signed-in user can call  it, including a guest. The call is read-only and works on an unpaid portal. Only this call fills `theme`,  `pluginTheme`, `loginEventId`, `hasPersonalFolder`, and `authCookieLifetime`. The `authCookieLifetime` field has  the seconds left in the session. The call fills it only if less than a day is left or the portal has a custom  session lifetime. So an empty value does not mean an endless session. To read another account, use  `GET api/2.0/people/{userId}`.
   *
   * REST API Reference for getSelfProfile Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-self-profile/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper getSelfProfile(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/@self";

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

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Invite users
   * Invites people to the portal by email. For each new address, the call creates a pending account and emails it an  invitation link. Requires a room admin or a DocSpace admin. Other callers get 403. Only a DocSpace admin can  invite a room admin, and only the portal owner can invite a DocSpace admin. The `Guest` type and a portal that  does not allow inviting members also return 403. For an address that already has an account, the call sends no  email. It links that account to the caller and raises its type if needed. The call changes data. A repeated call  sends no new emails, since the accounts then exist. Its seat check still counts each room admin and DocSpace  admin in the body. So a repeat can return 402. If the pending account was deleted, a new invitation to its  address soon after the first sends no email. The first link still works. If the invitations need more paid seats  than the tariff has left, the call returns 402 and sends nothing. It also returns 402 if the tariff is  restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The call returns 400 for a malformed or  punycode address, or for the address of a disabled account. An address linked to a third-party profile of  another account also returns 400. The call handles the addresses in order. So a 400 or 403 in the middle leaves  the earlier invitations sent. The call returns every pending account that the caller can see, not only the new  ones. The portal limits the rate of these calls. To send an invitation again, use `PUT api/2.0/people/invite`.  Raises the `user.invited` webhook for every address without an account, not for an existing account whose type it raises.
   *
   * REST API Reference for inviteUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/invite-users/
   *
   * @param inviteUsersRequestDto  (optional)
   * @return EmployeeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeArrayWrapper inviteUsers(@javax.annotation.Nullable InviteUsersRequestDto inviteUsersRequestDto) throws ApiException {
    return this.inviteUsers(inviteUsersRequestDto, Collections.emptyMap());
  }


  /**
   * Invite users
   * Invites people to the portal by email. For each new address, the call creates a pending account and emails it an  invitation link. Requires a room admin or a DocSpace admin. Other callers get 403. Only a DocSpace admin can  invite a room admin, and only the portal owner can invite a DocSpace admin. The `Guest` type and a portal that  does not allow inviting members also return 403. For an address that already has an account, the call sends no  email. It links that account to the caller and raises its type if needed. The call changes data. A repeated call  sends no new emails, since the accounts then exist. Its seat check still counts each room admin and DocSpace  admin in the body. So a repeat can return 402. If the pending account was deleted, a new invitation to its  address soon after the first sends no email. The first link still works. If the invitations need more paid seats  than the tariff has left, the call returns 402 and sends nothing. It also returns 402 if the tariff is  restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The call returns 400 for a malformed or  punycode address, or for the address of a disabled account. An address linked to a third-party profile of  another account also returns 400. The call handles the addresses in order. So a 400 or 403 in the middle leaves  the earlier invitations sent. The call returns every pending account that the caller can see, not only the new  ones. The portal limits the rate of these calls. To send an invitation again, use `PUT api/2.0/people/invite`.  Raises the `user.invited` webhook for every address without an account, not for an existing account whose type it raises.
   *
   * REST API Reference for inviteUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/invite-users/
   *
   * @param inviteUsersRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeArrayWrapper inviteUsers(@javax.annotation.Nullable InviteUsersRequestDto inviteUsersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = inviteUsersRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/invite";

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

    TypeReference<EmployeeArrayWrapper> localVarReturnType = new TypeReference<EmployeeArrayWrapper>() {};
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
   * Delete users
   * Deletes several accounts and queues the deletion of their data. First disable each account with the `Terminated`  status of `PUT api/2.0/people/status/{status}`. If any listed account is still active, the call returns 403 and  deletes nothing. Requires a DocSpace admin. Other callers get 403. Only the portal owner can delete a DocSpace  admin. The call skips the others without an error. It ignores system and LDAP accounts and leaves them out of  the response. It does the same with the IDs of deleted and unknown accounts. The call cannot be undone. A repeat  deletes nothing more and returns only the listed accounts that still exist. The call returns the listed  accounts, including the skipped DocSpace admins. To check a deletion, read the account with `GET  api/2.0/people/{userId}`. A queued job deletes the data of each account, including its chat threads in AI  projects. To track it, use `GET api/2.0/people/remove/progress/{userId}`. If an account shared files from its  own section, the job moves them to a new folder of the caller. A private room stays with the account if neither  the caller nor the portal owner holds an encryption key. Then `keptPrivateRoomIds` of the progress names it. To  move rooms and shared files to another user first, use `POST api/2.0/people/reassign/start`. While a  reassignment of the data of a listed account runs, the call returns 409. If `userIds` is missing, the call  returns 400. The call deletes the accounts one by one. If the OAuth service refuses, the call stops with 403. If  it fails, the call stops with 502. The accounts before that one in the list stay deleted. If the data deletion  queue is busy, the call returns 503 and keeps that account.  Raises the `user.deleted` webhook for every account it deletes, not for a skipped one. Raises the `folder.created` webhook for every deleted account that shared files, once the job creates a folder for them.
   *
   * REST API Reference for removeUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-users/
   *
   * @param updateMembersRequestDto  (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper removeUsers(@javax.annotation.Nullable UpdateMembersRequestDto updateMembersRequestDto) throws ApiException {
    return this.removeUsers(updateMembersRequestDto, Collections.emptyMap());
  }


  /**
   * Delete users
   * Deletes several accounts and queues the deletion of their data. First disable each account with the `Terminated`  status of `PUT api/2.0/people/status/{status}`. If any listed account is still active, the call returns 403 and  deletes nothing. Requires a DocSpace admin. Other callers get 403. Only the portal owner can delete a DocSpace  admin. The call skips the others without an error. It ignores system and LDAP accounts and leaves them out of  the response. It does the same with the IDs of deleted and unknown accounts. The call cannot be undone. A repeat  deletes nothing more and returns only the listed accounts that still exist. The call returns the listed  accounts, including the skipped DocSpace admins. To check a deletion, read the account with `GET  api/2.0/people/{userId}`. A queued job deletes the data of each account, including its chat threads in AI  projects. To track it, use `GET api/2.0/people/remove/progress/{userId}`. If an account shared files from its  own section, the job moves them to a new folder of the caller. A private room stays with the account if neither  the caller nor the portal owner holds an encryption key. Then `keptPrivateRoomIds` of the progress names it. To  move rooms and shared files to another user first, use `POST api/2.0/people/reassign/start`. While a  reassignment of the data of a listed account runs, the call returns 409. If `userIds` is missing, the call  returns 400. The call deletes the accounts one by one. If the OAuth service refuses, the call stops with 403. If  it fails, the call stops with 502. The accounts before that one in the list stay deleted. If the data deletion  queue is busy, the call returns 503 and keeps that account.  Raises the `user.deleted` webhook for every account it deletes, not for a skipped one. Raises the `folder.created` webhook for every deleted account that shared files, once the job creates a folder for them.
   *
   * REST API Reference for removeUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-users/
   *
   * @param updateMembersRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper removeUsers(@javax.annotation.Nullable UpdateMembersRequestDto updateMembersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/delete";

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
   * Resend activation emails
   * Sends the invitation or activation email again to accounts that have not finished joining. With `resendAll`  set to true, the call reaches every pending account and ignores `userIds`. Requires a room admin or a DocSpace  admin for this mode. Other callers get 403. Without it, the call reaches only the listed accounts. A user or a  guest can list only their own ID, and other IDs return 403. A pending invitation gets a new invitation link.  An account that has not confirmed its email gets activation instructions. The call skips active and disabled  accounts, and accounts the caller cannot invite, without an error. The call changes data and sends emails. By  default, an account that got this email in the last 10 minutes gets no new one. Its earlier link stays valid. So  you can repeat the call. A later repeat sends the emails again. The response lists only the targeted accounts  that the caller can see. So it is not a delivery report. If `userIds` is missing and `resendAll` is false, the  call returns 400. To invite a new address, use `POST api/2.0/people/invite`.
   *
   * REST API Reference for resendUserInvites Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-user-invites/
   *
   * @param updateMembersRequestDto  (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper resendUserInvites(@javax.annotation.Nullable UpdateMembersRequestDto updateMembersRequestDto) throws ApiException {
    return this.resendUserInvites(updateMembersRequestDto, Collections.emptyMap());
  }


  /**
   * Resend activation emails
   * Sends the invitation or activation email again to accounts that have not finished joining. With `resendAll`  set to true, the call reaches every pending account and ignores `userIds`. Requires a room admin or a DocSpace  admin for this mode. Other callers get 403. Without it, the call reaches only the listed accounts. A user or a  guest can list only their own ID, and other IDs return 403. A pending invitation gets a new invitation link.  An account that has not confirmed its email gets activation instructions. The call skips active and disabled  accounts, and accounts the caller cannot invite, without an error. The call changes data and sends emails. By  default, an account that got this email in the last 10 minutes gets no new one. Its earlier link stays valid. So  you can repeat the call. A later repeat sends the emails again. The response lists only the targeted accounts  that the caller can see. So it is not a delivery report. If `userIds` is missing and `resendAll` is false, the  call returns 400. To invite a new address, use `POST api/2.0/people/invite`.
   *
   * REST API Reference for resendUserInvites Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/resend-user-invites/
   *
   * @param updateMembersRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper resendUserInvites(@javax.annotation.Nullable UpdateMembersRequestDto updateMembersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/invite";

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
   * Update a user
   * Updates an account. The fields it applies depend on whose account it is. On their own account, a caller can  change the names, location, comment, `spam`, contacts, groups, and avatar. The call then ignores `disable` and  `isUser`. On another account, the call applies only `disable` and `isUser` and ignores all other fields. Any  signed-in user can call it for their own account. For another account, it requires a DocSpace admin, and other  callers get 403. Only the portal owner can edit another DocSpace admin, and nobody else can edit the portal  owner. The call changes groups only if the caller can edit groups. For an LDAP or SSO account, it keeps the  names and location. If the names are not valid, the call returns 400. With `disable` set to true, the account  gets the `Terminated` status, and its sessions end. The portal also deletes its file keys of private rooms. If  the account owns a private room, the call returns 403 and saves nothing. Deletion with  `DELETE api/2.0/people/{userId}` requires this status. With `isUser` set to true, the account becomes a guest,  and false makes it a user again. A new guest leaves every private room and loses its file keys and key pair. If  the account owns a private room, `isUser` returns 403. To make such an owner a guest, use  `POST api/2.0/people/type` with a recipient. If the tariff or quota has no free seat for this, the call returns  402. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The  call ignores a request to make the portal owner, a DocSpace admin, or a module admin a guest. If the portal  refuses the `files` URL or its server returns an error, the call returns 403. If no account has the ID, the call  returns 404. The call changes data. You can repeat it with the same body. It returns the profile after the  update. To change the language, use `PUT api/2.0/people/{userId}/culture`. To change the type, use  `PUT api/2.0/people/type/{type}`.  Raises the `user.updated` webhook on every call for the caller's own account, even one that changes nothing. Raises the `user.updated` webhook for another account when `disable` is sent or `isUser` changes the type.
   *
   * REST API Reference for updateMember Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member/
   *
   * @param userId The user ID. (required)
   * @param updateMemberRequestDto The request parameters for updating the user information. (required)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper updateMember(@javax.annotation.Nonnull String userId, @javax.annotation.Nonnull UpdateMemberRequestDto updateMemberRequestDto) throws ApiException {
    return this.updateMember(userId, updateMemberRequestDto, Collections.emptyMap());
  }


  /**
   * Update a user
   * Updates an account. The fields it applies depend on whose account it is. On their own account, a caller can  change the names, location, comment, `spam`, contacts, groups, and avatar. The call then ignores `disable` and  `isUser`. On another account, the call applies only `disable` and `isUser` and ignores all other fields. Any  signed-in user can call it for their own account. For another account, it requires a DocSpace admin, and other  callers get 403. Only the portal owner can edit another DocSpace admin, and nobody else can edit the portal  owner. The call changes groups only if the caller can edit groups. For an LDAP or SSO account, it keeps the  names and location. If the names are not valid, the call returns 400. With `disable` set to true, the account  gets the `Terminated` status, and its sessions end. The portal also deletes its file keys of private rooms. If  the account owns a private room, the call returns 403 and saves nothing. Deletion with  `DELETE api/2.0/people/{userId}` requires this status. With `isUser` set to true, the account becomes a guest,  and false makes it a user again. A new guest leaves every private room and loses its file keys and key pair. If  the account owns a private room, `isUser` returns 403. To make such an owner a guest, use  `POST api/2.0/people/type` with a recipient. If the tariff or quota has no free seat for this, the call returns  402. It also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. The  call ignores a request to make the portal owner, a DocSpace admin, or a module admin a guest. If the portal  refuses the `files` URL or its server returns an error, the call returns 403. If no account has the ID, the call  returns 404. The call changes data. You can repeat it with the same body. It returns the profile after the  update. To change the language, use `PUT api/2.0/people/{userId}/culture`. To change the type, use  `PUT api/2.0/people/type/{type}`.  Raises the `user.updated` webhook on every call for the caller's own account, even one that changes nothing. Raises the `user.updated` webhook for another account when `disable` is sent or `isUser` changes the type.
   *
   * REST API Reference for updateMember Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member/
   *
   * @param userId The user ID. (required)
   * @param updateMemberRequestDto The request parameters for updating the user information. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper updateMember(@javax.annotation.Nonnull String userId, @javax.annotation.Nonnull UpdateMemberRequestDto updateMemberRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMemberRequestDto;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling updateMember");
    }
    
    // verify the required parameter 'updateMemberRequestDto' is set
    if (updateMemberRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'updateMemberRequestDto' when calling updateMember");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/{userId}"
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
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Update a user culture
   * Changes the interface language of the caller. The language applies to the portal and to the emails of the  account. The ID in the route must be the ID of the caller. Any signed-in user can call it for their own account.  For another account, the call returns 403, even for an admin. The culture must be enabled on the portal.  Otherwise the call returns 400. If no account has the ID, the call returns 404. The call changes data. You can  repeat it with the same body. It returns the profile with the new `cultureName`. To change other fields, use  `PUT api/2.0/people/{userId}`.  Raises the `user.updated` webhook even when the culture does not change.
   *
   * REST API Reference for updateMemberCulture Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member-culture/
   *
   * @param userId The user ID. (required)
   * @param updateMemberCultureRequest The culture name parameters. (optional)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper updateMemberCulture(@javax.annotation.Nonnull String userId, @javax.annotation.Nullable UpdateMemberCultureRequest updateMemberCultureRequest) throws ApiException {
    return this.updateMemberCulture(userId, updateMemberCultureRequest, Collections.emptyMap());
  }


  /**
   * Update a user culture
   * Changes the interface language of the caller. The language applies to the portal and to the emails of the  account. The ID in the route must be the ID of the caller. Any signed-in user can call it for their own account.  For another account, the call returns 403, even for an admin. The culture must be enabled on the portal.  Otherwise the call returns 400. If no account has the ID, the call returns 404. The call changes data. You can  repeat it with the same body. It returns the profile with the new `cultureName`. To change other fields, use  `PUT api/2.0/people/{userId}`.  Raises the `user.updated` webhook even when the culture does not change.
   *
   * REST API Reference for updateMemberCulture Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-member-culture/
   *
   * @param userId The user ID. (required)
   * @param updateMemberCultureRequest The culture name parameters. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper updateMemberCulture(@javax.annotation.Nonnull String userId, @javax.annotation.Nullable UpdateMemberCultureRequest updateMemberCultureRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMemberCultureRequest;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling updateMemberCulture");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/{userId}/culture"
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
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
