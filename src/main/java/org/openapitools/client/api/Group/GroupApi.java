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

package org.openapitools.client.api.Group;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.GroupArrayWrapper;
import org.openapitools.client.model.GroupRequestDto;
import org.openapitools.client.model.GroupSummaryArrayWrapper;
import org.openapitools.client.model.GroupWrapper;
import org.openapitools.client.model.MembersRequest;
import org.openapitools.client.model.SetManagerRequest;
import org.openapitools.client.model.SortOrder;
import java.util.UUID;
import org.openapitools.client.model.UpdateGroupRequest;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class GroupApi extends BaseApi {

  public GroupApi() {
    super(Configuration.getDefaultApiClient());
  }

  public GroupApi(ApiClient apiClient) {
    super(apiClient);
  }

  private String fields;

  /**
   * Specifies which fields should be included in the API response.
   * @param fields A comma-separated list of field paths to include in the response
   * @return this (for method chaining)
   */
  public GroupApi withFields(String fields) {
      this.fields = fields;
      return this;
  }

  /**
   * Add a new group
   * Creates a group with a name and, optionally, a manager and members. The manager also becomes a member.  Requires a DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The  call changes data. Do not repeat it. Group names are not unique, so each call creates another group. The  response is the new group with its members. The call returns 400 if the name is missing, blank, or too long.  It also returns 400 if the manager or any member is a guest, a disabled account, or an unknown ID. In that  case, the call creates nothing.  Raises the `group.created` webhook once for the new group, without `user.*` webhooks for its members.
   *
   * REST API Reference for addGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-group/
   *
   * @param groupRequestDto  (optional)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper addGroup(@javax.annotation.Nullable GroupRequestDto groupRequestDto) throws ApiException {
    return this.addGroup(groupRequestDto, Collections.emptyMap());
  }


  /**
   * Add a new group
   * Creates a group with a name and, optionally, a manager and members. The manager also becomes a member.  Requires a DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The  call changes data. Do not repeat it. Group names are not unique, so each call creates another group. The  response is the new group with its members. The call returns 400 if the name is missing, blank, or too long.  It also returns 400 if the manager or any member is a guest, a disabled account, or an unknown ID. In that  case, the call creates nothing.  Raises the `group.created` webhook once for the new group, without `user.*` webhooks for its members.
   *
   * REST API Reference for addGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-group/
   *
   * @param groupRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper addGroup(@javax.annotation.Nullable GroupRequestDto groupRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = groupRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/group";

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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Add group members
   * Adds the listed accounts to a group and keeps its current members. Requires a DocSpace admin. Other callers  get 403. A room admin can read groups but also gets 403 here. The call changes data. You can repeat it with  the same body. The call skips a guest, a disabled account, an unknown ID, and a current member. An empty list  changes nothing. The response is the group with its members after the call. If no group has this ID, the call  returns 404. This call does not change the manager. To set the manager, use  `PUT api/2.0/group/{id}/manager`. To replace all members, use `POST api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the call adds an account, without `user.*` webhooks for it.
   *
   * REST API Reference for addMembersTo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-members-to/
   *
   * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param membersRequest The accounts to add, replace with, or remove. (required)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper addMembersTo(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull MembersRequest membersRequest) throws ApiException {
    return this.addMembersTo(id, membersRequest, Collections.emptyMap());
  }


  /**
   * Add group members
   * Adds the listed accounts to a group and keeps its current members. Requires a DocSpace admin. Other callers  get 403. A room admin can read groups but also gets 403 here. The call changes data. You can repeat it with  the same body. The call skips a guest, a disabled account, an unknown ID, and a current member. An empty list  changes nothing. The response is the group with its members after the call. If no group has this ID, the call  returns 404. This call does not change the manager. To set the manager, use  `PUT api/2.0/group/{id}/manager`. To replace all members, use `POST api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the call adds an account, without `user.*` webhooks for it.
   *
   * REST API Reference for addMembersTo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-members-to/
   *
   * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param membersRequest The accounts to add, replace with, or remove. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper addMembersTo(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull MembersRequest membersRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = membersRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling addMembersTo");
    }
    
    // verify the required parameter 'membersRequest' is set
    if (membersRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'membersRequest' when calling addMembersTo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}/members"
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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Delete a group
   * Deletes a group and removes its access to rooms, folders, and files. Members who had access only through the  group lose it. The call keeps the accounts of the members. Requires a DocSpace admin. Other callers get 403.  The deletion cannot be undone. A repeated call returns 404. The call returns 204 with no body. If no group  has this ID, the call returns 404. To empty a group without deleting it, use  `DELETE api/2.0/group/{id}/members`.  Raises the `group.deleted` webhook once for the deleted group, without `user.*` webhooks for its former members.
   *
   * REST API Reference for deleteGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-group/
   *
   * @param id The ID of the group to delete, taken from the route. It has to be a group that has not been deleted already,  otherwise the operation answers 404. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteGroup(@javax.annotation.Nonnull UUID id) throws ApiException {
    this.deleteGroup(id, Collections.emptyMap());
  }


  /**
   * Delete a group
   * Deletes a group and removes its access to rooms, folders, and files. Members who had access only through the  group lose it. The call keeps the accounts of the members. Requires a DocSpace admin. Other callers get 403.  The deletion cannot be undone. A repeated call returns 404. The call returns 204 with no body. If no group  has this ID, the call returns 404. To empty a group without deleting it, use  `DELETE api/2.0/group/{id}/members`.  Raises the `group.deleted` webhook once for the deleted group, without `user.*` webhooks for its former members.
   *
   * REST API Reference for deleteGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-group/
   *
   * @param id The ID of the group to delete, taken from the route. It has to be a group that has not been deleted already,  otherwise the operation answers 404. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteGroup(@javax.annotation.Nonnull UUID id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deleteGroup");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}"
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

  /**
   * Get a group
   * Returns one group by its ID, with its name, its manager, and its members. Requires a DocSpace admin or a room  admin. Other callers get 403. The call is read-only. Set `includeMembers` to false to leave out the members  of a large group. If no group has this ID or the group is deleted, the call returns 404. To find a group by  name, use `GET api/2.0/group`.
   *
   * REST API Reference for getGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group/
   *
   * @param id The ID of the group to read, taken from the route. It has to be a group that has not been deleted, otherwise  the operation answers 404. (required)
   * @param includeMembers Whether to fill in the member list of the group. It defaults to true, so set it to false when only the name  and the manager are needed and the group may be large. (optional)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper getGroup(@javax.annotation.Nonnull UUID id, @javax.annotation.Nullable Boolean includeMembers) throws ApiException {
    return this.getGroup(id, includeMembers, Collections.emptyMap());
  }


  /**
   * Get a group
   * Returns one group by its ID, with its name, its manager, and its members. Requires a DocSpace admin or a room  admin. Other callers get 403. The call is read-only. Set `includeMembers` to false to leave out the members  of a large group. If no group has this ID or the group is deleted, the call returns 404. To find a group by  name, use `GET api/2.0/group`.
   *
   * REST API Reference for getGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group/
   *
   * @param id The ID of the group to read, taken from the route. It has to be a group that has not been deleted, otherwise  the operation answers 404. (required)
   * @param includeMembers Whether to fill in the member list of the group. It defaults to true, so set it to false when only the name  and the manager are needed and the group may be large. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper getGroup(@javax.annotation.Nonnull UUID id, @javax.annotation.Nullable Boolean includeMembers, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getGroup");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("includeMembers", includeMembers));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Get user groups
   * Returns all groups that an account belongs to, as ID and name pairs. Requires a DocSpace admin or a room  admin. Other callers get 403, even for their own groups. The call is read-only and does not page the list.  The entries have no manager and no members. An empty list means the account is in no group or does not  exist. To read one group in full, use `GET api/2.0/group/{id}`.
   *
   * REST API Reference for getGroupByUserId Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group-by-user-id/
   *
   * @param userId The ID of the account whose groups are listed, taken from the route. An ID that matches no account yields an  empty list rather than 404. (required)
   * @return GroupSummaryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupSummaryArrayWrapper getGroupByUserId(@javax.annotation.Nonnull UUID userId) throws ApiException {
    return this.getGroupByUserId(userId, Collections.emptyMap());
  }


  /**
   * Get user groups
   * Returns all groups that an account belongs to, as ID and name pairs. Requires a DocSpace admin or a room  admin. Other callers get 403, even for their own groups. The call is read-only and does not page the list.  The entries have no manager and no members. An empty list means the account is in no group or does not  exist. To read one group in full, use `GET api/2.0/group/{id}`.
   *
   * REST API Reference for getGroupByUserId Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-group-by-user-id/
   *
   * @param userId The ID of the account whose groups are listed, taken from the route. An ID that matches no account yields an  empty list rather than 404. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupSummaryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupSummaryArrayWrapper getGroupByUserId(@javax.annotation.Nonnull UUID userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling getGroupByUserId");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/user/{userId}"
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

    TypeReference<GroupSummaryArrayWrapper> localVarReturnType = new TypeReference<GroupSummaryArrayWrapper>() {};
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
   * Get groups
   * Returns the groups of the portal, one page at a time. Each entry has the ID, the name, and the manager, but no  members. Requires a DocSpace admin or a room admin. Other callers get 403. The call is read-only. The  response reports the total number of matching groups, so you can page with `count` and `startIndex`. The  call matches `filterValue` against any part of the group name and ignores case. With `userId`, it keeps only  the groups of that account. With `manager` set to true, it keeps only the groups that account manages. An  unknown `sortBy` value orders the groups by title. The call returns 400 if `count` is out of range or a  parameter has the wrong type. To read the members of one group, use `GET api/2.0/group/{id}`.
   *
   * REST API Reference for getGroups Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups/
   *
   * @param userId Keeps only the groups the account with this ID takes part in. Omit it to search every group of the portal. (optional)
   * @param manager Narrows `userId` down to the groups that account manages, instead of every group it belongs to. It has no  effect on its own and defaults to false. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
   * @param sortBy What to order the groups by: `Title`, `Manager` or `MembersCount`, compared without regard to case. Any other  value, and omitting the field, orders by title. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterValue The text to match against the group name. Omit it to get every group. (optional)
   * @return GroupArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupArrayWrapper getGroups(@javax.annotation.Nullable UUID userId, @javax.annotation.Nullable Boolean manager, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getGroups(userId, manager, count, startIndex, sortBy, sortOrder, filterValue, Collections.emptyMap());
  }


  /**
   * Get groups
   * Returns the groups of the portal, one page at a time. Each entry has the ID, the name, and the manager, but no  members. Requires a DocSpace admin or a room admin. Other callers get 403. The call is read-only. The  response reports the total number of matching groups, so you can page with `count` and `startIndex`. The  call matches `filterValue` against any part of the group name and ignores case. With `userId`, it keeps only  the groups of that account. With `manager` set to true, it keeps only the groups that account manages. An  unknown `sortBy` value orders the groups by title. The call returns 400 if `count` is out of range or a  parameter has the wrong type. To read the members of one group, use `GET api/2.0/group/{id}`.
   *
   * REST API Reference for getGroups Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups/
   *
   * @param userId Keeps only the groups the account with this ID takes part in. Omit it to search every group of the portal. (optional)
   * @param manager Narrows `userId` down to the groups that account manages, instead of every group it belongs to. It has no  effect on its own and defaults to false. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matching groups to skip before the page starts. It defaults to 0, and the total number of  matches is reported in the total count of the response. (optional)
   * @param sortBy What to order the groups by: `Title`, `Manager` or `MembersCount`, compared without regard to case. Any other  value, and omitting the field, orders by title. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterValue The text to match against the group name. Omit it to get every group. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupArrayWrapper getGroups(@javax.annotation.Nullable UUID userId, @javax.annotation.Nullable Boolean manager, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/group";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("userId", userId));
    localVarQueryParams.addAll(apiClient.parameterToPair("manager", manager));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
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

    TypeReference<GroupArrayWrapper> localVarReturnType = new TypeReference<GroupArrayWrapper>() {};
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
   * Move group members
   * Moves the members of one group to another group. The source group stays, without these members. Requires a  DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes  data, and you can repeat it. If both IDs are the same, the call changes nothing. The destination group keeps  its manager. If the manager of the source group leaves it, the source group has no manager after the call.  The call skips disabled members, so they stay in the source group. A guest member leaves the source group  but does not join the destination. The response is the destination group with its members. If no group has  one of the IDs, the call returns 404. To move only some members, use `PUT api/2.0/group/{id}/members` and  `DELETE api/2.0/group/{id}/members`. To delete the source group, use `DELETE api/2.0/group/{id}`.  Raises the `group.updated` webhook for the source group if the two IDs differ and the source has enabled members. Raises the `group.updated` webhook for the destination group only when its members change, without `user.*` webhooks.
   *
   * REST API Reference for moveMembersTo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/move-members-to/
   *
   * @param fromId The ID of the group the members are taken from. It is emptied but not deleted, and it has to be a group that  has not been deleted already. (required)
   * @param toId The ID of the group the members are moved into. It is the group the answer describes, and it has to be a  group that has not been deleted already. (required)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper moveMembersTo(@javax.annotation.Nonnull UUID fromId, @javax.annotation.Nonnull UUID toId) throws ApiException {
    return this.moveMembersTo(fromId, toId, Collections.emptyMap());
  }


  /**
   * Move group members
   * Moves the members of one group to another group. The source group stays, without these members. Requires a  DocSpace admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes  data, and you can repeat it. If both IDs are the same, the call changes nothing. The destination group keeps  its manager. If the manager of the source group leaves it, the source group has no manager after the call.  The call skips disabled members, so they stay in the source group. A guest member leaves the source group  but does not join the destination. The response is the destination group with its members. If no group has  one of the IDs, the call returns 404. To move only some members, use `PUT api/2.0/group/{id}/members` and  `DELETE api/2.0/group/{id}/members`. To delete the source group, use `DELETE api/2.0/group/{id}`.  Raises the `group.updated` webhook for the source group if the two IDs differ and the source has enabled members. Raises the `group.updated` webhook for the destination group only when its members change, without `user.*` webhooks.
   *
   * REST API Reference for moveMembersTo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/move-members-to/
   *
   * @param fromId The ID of the group the members are taken from. It is emptied but not deleted, and it has to be a group that  has not been deleted already. (required)
   * @param toId The ID of the group the members are moved into. It is the group the answer describes, and it has to be a  group that has not been deleted already. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper moveMembersTo(@javax.annotation.Nonnull UUID fromId, @javax.annotation.Nonnull UUID toId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fromId' is set
    if (fromId == null) {
      throw new ApiException(400, "Missing the required parameter 'fromId' when calling moveMembersTo");
    }
    
    // verify the required parameter 'toId' is set
    if (toId == null) {
      throw new ApiException(400, "Missing the required parameter 'toId' when calling moveMembersTo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{fromId}/members/{toId}"
      .replaceAll("\\{" + "fromId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fromId)))
      .replaceAll("\\{" + "toId" + "\\}", apiClient.escapeString(apiClient.parameterToString(toId)));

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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Remove group members
   * Removes the listed accounts from a group and keeps the other members. The accounts stay, but they lose the  access they had through the group. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. The call skips  an ID that is not a member or matches no account. If the list includes the manager, the group is left without  one. An empty list changes nothing. The response is the group  with the remaining members. If no group has this ID, the call returns 404. To remove all members, list them  all here.  Raises the `group.updated` webhook only when the call removes a member, without `user.*` webhooks for it.
   *
   * REST API Reference for removeMembersFrom Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-members-from/
   *
   * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param membersRequest The accounts to add, replace with, or remove. (required)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper removeMembersFrom(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull MembersRequest membersRequest) throws ApiException {
    return this.removeMembersFrom(id, membersRequest, Collections.emptyMap());
  }


  /**
   * Remove group members
   * Removes the listed accounts from a group and keeps the other members. The accounts stay, but they lose the  access they had through the group. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. The call skips  an ID that is not a member or matches no account. If the list includes the manager, the group is left without  one. An empty list changes nothing. The response is the group  with the remaining members. If no group has this ID, the call returns 404. To remove all members, list them  all here.  Raises the `group.updated` webhook only when the call removes a member, without `user.*` webhooks for it.
   *
   * REST API Reference for removeMembersFrom Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-members-from/
   *
   * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param membersRequest The accounts to add, replace with, or remove. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper removeMembersFrom(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull MembersRequest membersRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = membersRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling removeMembersFrom");
    }
    
    // verify the required parameter 'membersRequest' is set
    if (membersRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'membersRequest' when calling removeMembersFrom");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}/members"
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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Set a group manager
   * Makes an account the manager of a group and replaces the previous manager. The account also becomes a member.  The previous manager stays a member. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. If the account is  a guest or disabled, the call changes nothing. The response is the group with its manager. The call returns  404 if no group has this ID or no account has `userId`. It also returns 400 if `userId` is missing. To  change the members, use `PUT api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the manager or the members change, without `user.*` webhooks for them.
   *
   * REST API Reference for setGroupManager Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-group-manager/
   *
   * @param id The ID of the group whose manager is set, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param setManagerRequest The account to make the manager of the group. (required)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper setGroupManager(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull SetManagerRequest setManagerRequest) throws ApiException {
    return this.setGroupManager(id, setManagerRequest, Collections.emptyMap());
  }


  /**
   * Set a group manager
   * Makes an account the manager of a group and replaces the previous manager. The account also becomes a member.  The previous manager stays a member. Requires a DocSpace admin. Other callers get 403. A room admin can read  groups but also gets 403 here. The call changes data. You can repeat it with the same body. If the account is  a guest or disabled, the call changes nothing. The response is the group with its manager. The call returns  404 if no group has this ID or no account has `userId`. It also returns 400 if `userId` is missing. To  change the members, use `PUT api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the manager or the members change, without `user.*` webhooks for them.
   *
   * REST API Reference for setGroupManager Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-group-manager/
   *
   * @param id The ID of the group whose manager is set, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param setManagerRequest The account to make the manager of the group. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper setGroupManager(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull SetManagerRequest setManagerRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setManagerRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setGroupManager");
    }
    
    // verify the required parameter 'setManagerRequest' is set
    if (setManagerRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'setManagerRequest' when calling setGroupManager");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}/manager"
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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Replace group members
   * Replaces the members of a group with the listed accounts. Requires a DocSpace admin. Other callers get 403. A  room admin can read groups but also gets 403 here. The call changes data. You can repeat it with the same  body. First, the call removes the current members, except disabled ones. Then it adds the listed accounts. It  skips a guest, a disabled account, or an unknown ID. These two steps are not atomic. So a failure between  them can leave the group empty. The response is the group with the members it ends up with. If no group has  this ID, the call returns 404. The call returns 400 if the list is missing, empty, or has no account that can  be a member. In that case, the group does not change. To add or remove a few accounts, use  `PUT api/2.0/group/{id}/members` or `DELETE api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the members or the manager change, without `user.*` webhooks for them.
   *
   * REST API Reference for setMembersTo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-members-to/
   *
   * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param membersRequest The accounts to add, replace with, or remove. (required)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper setMembersTo(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull MembersRequest membersRequest) throws ApiException {
    return this.setMembersTo(id, membersRequest, Collections.emptyMap());
  }


  /**
   * Replace group members
   * Replaces the members of a group with the listed accounts. Requires a DocSpace admin. Other callers get 403. A  room admin can read groups but also gets 403 here. The call changes data. You can repeat it with the same  body. First, the call removes the current members, except disabled ones. Then it adds the listed accounts. It  skips a guest, a disabled account, or an unknown ID. These two steps are not atomic. So a failure between  them can leave the group empty. The response is the group with the members it ends up with. If no group has  this ID, the call returns 404. The call returns 400 if the list is missing, empty, or has no account that can  be a member. In that case, the group does not change. To add or remove a few accounts, use  `PUT api/2.0/group/{id}/members` or `DELETE api/2.0/group/{id}/members`.  Raises the `group.updated` webhook only when the members or the manager change, without `user.*` webhooks for them.
   *
   * REST API Reference for setMembersTo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-members-to/
   *
   * @param id The ID of the group whose members are changed, taken from the route. It has to be a group that has not been  deleted, otherwise the operation answers 404. (required)
   * @param membersRequest The accounts to add, replace with, or remove. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper setMembersTo(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull MembersRequest membersRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = membersRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setMembersTo");
    }
    
    // verify the required parameter 'membersRequest' is set
    if (membersRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'membersRequest' when calling setMembersTo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}/members"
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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
   * Update a group
   * Changes the name and the manager of a group, and adds or removes members, in one call. Requires a DocSpace  admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes data. You  can repeat it with the same body. A field that you leave out keeps its current value. The call cannot clear the  manager through `groupManager`. If `membersToRemove` lists the manager, the group is left without one. It skips  a guest, a disabled account, or an unknown ID in `groupManager` and `membersToAdd`. It also skips an ID in  `membersToRemove` that is not a member. The call adds members first and then removes them. So an account in both  lists ends up removed. The response is the group after the update. Compare it with the request to see what the  call skipped. If no group has this ID, the call returns 404. The call returns 400 if `groupName` is too long.  Raises the `group.updated` webhook only when the name, the manager, or the members change, without `user.*` webhooks.
   *
   * REST API Reference for updateGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-group/
   *
   * @param id The ID of the group to update, taken from the route. It has to be a group that has not been deleted,  otherwise the operation answers 404. (required)
   * @param updateGroupRequest The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing. (required)
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper updateGroup(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull UpdateGroupRequest updateGroupRequest) throws ApiException {
    return this.updateGroup(id, updateGroupRequest, Collections.emptyMap());
  }


  /**
   * Update a group
   * Changes the name and the manager of a group, and adds or removes members, in one call. Requires a DocSpace  admin. Other callers get 403. A room admin can read groups but also gets 403 here. The call changes data. You  can repeat it with the same body. A field that you leave out keeps its current value. The call cannot clear the  manager through `groupManager`. If `membersToRemove` lists the manager, the group is left without one. It skips  a guest, a disabled account, or an unknown ID in `groupManager` and `membersToAdd`. It also skips an ID in  `membersToRemove` that is not a member. The call adds members first and then removes them. So an account in both  lists ends up removed. The response is the group after the update. Compare it with the request to see what the  call skipped. If no group has this ID, the call returns 404. The call returns 400 if `groupName` is too long.  Raises the `group.updated` webhook only when the name, the manager, or the members change, without `user.*` webhooks.
   *
   * REST API Reference for updateGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-group/
   *
   * @param id The ID of the group to update, taken from the route. It has to be a group that has not been deleted,  otherwise the operation answers 404. (required)
   * @param updateGroupRequest The fields to change. Every field is optional and the ones that are left out keep their current values, so an  empty object changes nothing. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupWrapper updateGroup(@javax.annotation.Nonnull UUID id, @javax.annotation.Nonnull UpdateGroupRequest updateGroupRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateGroupRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling updateGroup");
    }
    
    // verify the required parameter 'updateGroupRequest' is set
    if (updateGroupRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'updateGroupRequest' when calling updateGroup");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/group/{id}"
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

    TypeReference<GroupWrapper> localVarReturnType = new TypeReference<GroupWrapper>() {};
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
