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

package org.openapitools.client.api.Rooms;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.IconRequest;
import org.openapitools.client.model.RoomGroupArrayWrapper;
import org.openapitools.client.model.RoomGroupRequestDto;
import org.openapitools.client.model.RoomGroupWrapper;
import org.openapitools.client.model.SearchArea;
import org.openapitools.client.model.UpdateRoomGroupRequest;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class GroupsApi extends BaseApi {

  public GroupsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public GroupsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Add a new room group
   * Creates a room group, a personal collection of rooms with a name and an icon. Other members of the portal never  see the group. Any signed-in user can call it, including a guest. The call checks read access to each listed  room. It changes data. Do not repeat it. Each call creates another group. The call returns 400 for a blank or  too long name, or an unknown icon. It also returns 400 if `searchArea` is not `Active`, `Forms`, or  `PrivateRooms`. It also returns 400 for a malformed room identifier or a disconnected storage account. An empty  `rooms` list returns 403. If no listed room can be added, the call creates no group. It returns 403 if a listed  identifier exists but is not a room the caller can read. If all existing rooms are readable but in the other  section, it returns 400. If no listed room exists, it returns 404. A string identifier that names no third-party  storage also returns 404. If only some rooms can be added, the call creates the group with them but returns 403.  So read `GET api/2.0/files/group` before you retry.
   *
   * REST API Reference for addRoomGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-group/
   *
   * @param roomGroupRequestDto  (optional)
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper addRoomGroup(@javax.annotation.Nullable RoomGroupRequestDto roomGroupRequestDto) throws ApiException {
    return this.addRoomGroup(roomGroupRequestDto, Collections.emptyMap());
  }


  /**
   * Add a new room group
   * Creates a room group, a personal collection of rooms with a name and an icon. Other members of the portal never  see the group. Any signed-in user can call it, including a guest. The call checks read access to each listed  room. It changes data. Do not repeat it. Each call creates another group. The call returns 400 for a blank or  too long name, or an unknown icon. It also returns 400 if `searchArea` is not `Active`, `Forms`, or  `PrivateRooms`. It also returns 400 for a malformed room identifier or a disconnected storage account. An empty  `rooms` list returns 403. If no listed room can be added, the call creates no group. It returns 403 if a listed  identifier exists but is not a room the caller can read. If all existing rooms are readable but in the other  section, it returns 400. If no listed room exists, it returns 404. A string identifier that names no third-party  storage also returns 404. If only some rooms can be added, the call creates the group with them but returns 403.  So read `GET api/2.0/files/group` before you retry.
   *
   * REST API Reference for addRoomGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-room-group/
   *
   * @param roomGroupRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper addRoomGroup(@javax.annotation.Nullable RoomGroupRequestDto roomGroupRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = roomGroupRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/group";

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

    TypeReference<RoomGroupWrapper> localVarReturnType = new TypeReference<RoomGroupWrapper>() {};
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
   * Change room group icon
   * Changes the icon of a room group of the caller. Any signed-in user can call it, including a guest. A missing  group or a group of another account returns 404, even for a DocSpace admin. The call changes data. You can repeat it with the same body. An empty `icon` removes the icon, and a null or missing  `icon` changes nothing. The call returns 400 if `icon` is neither a built-in cover nor an empty string. It  also returns 400 if the body is missing or is not JSON.
   *
   * REST API Reference for changeRoomGroupIcon Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-group-icon/
   *
   * @param id The room group to re-icon, identified by the value `GET api/2.0/files/group` reports for it. A group of  another account cannot be addressed and reads as missing. (required)
   * @param iconRequest The icon to give the group. A body that leaves the icon out is accepted and changes nothing. (optional)
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper changeRoomGroupIcon(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable IconRequest iconRequest) throws ApiException {
    return this.changeRoomGroupIcon(id, iconRequest, Collections.emptyMap());
  }


  /**
   * Change room group icon
   * Changes the icon of a room group of the caller. Any signed-in user can call it, including a guest. A missing  group or a group of another account returns 404, even for a DocSpace admin. The call changes data. You can repeat it with the same body. An empty `icon` removes the icon, and a null or missing  `icon` changes nothing. The call returns 400 if `icon` is neither a built-in cover nor an empty string. It  also returns 400 if the body is missing or is not JSON.
   *
   * REST API Reference for changeRoomGroupIcon Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-room-group-icon/
   *
   * @param id The room group to re-icon, identified by the value `GET api/2.0/files/group` reports for it. A group of  another account cannot be addressed and reads as missing. (required)
   * @param iconRequest The icon to give the group. A body that leaves the icon out is accepted and changes nothing. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper changeRoomGroupIcon(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable IconRequest iconRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = iconRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling changeRoomGroupIcon");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/group/{id}/icon"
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

    TypeReference<RoomGroupWrapper> localVarReturnType = new TypeReference<RoomGroupWrapper>() {};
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
   * Delete a room group
   * Deletes a room group of the caller. The rooms of the group, their content, and their shares stay unchanged.  Any signed-in user can call it, including a guest. If the group belongs to another account, the call returns  403, even for a DocSpace admin. The call cannot be undone, and a repeated call returns 404. If the group does  not exist, the call returns 404. The response body is empty. The call ignores `includeMembers`. To keep the  list of rooms, read the group first with `GET api/2.0/files/group/{id}`.
   *
   * REST API Reference for deleteRoomGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-group/
   *
   * @param id The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. (required)
   * @param includeMembers Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`. (optional)
   * @throws ApiException if fails to make API call
   */
  public void deleteRoomGroup(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Boolean includeMembers) throws ApiException {
    this.deleteRoomGroup(id, includeMembers, Collections.emptyMap());
  }


  /**
   * Delete a room group
   * Deletes a room group of the caller. The rooms of the group, their content, and their shares stay unchanged.  Any signed-in user can call it, including a guest. If the group belongs to another account, the call returns  403, even for a DocSpace admin. The call cannot be undone, and a repeated call returns 404. If the group does  not exist, the call returns 404. The response body is empty. The call ignores `includeMembers`. To keep the  list of rooms, read the group first with `GET api/2.0/files/group/{id}`.
   *
   * REST API Reference for deleteRoomGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-room-group/
   *
   * @param id The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. (required)
   * @param includeMembers Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteRoomGroup(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Boolean includeMembers, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deleteRoomGroup");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/group/{id}"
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
   * Get room group info
   * Returns one room group of the caller with its rooms. Any signed-in user can call it, including a guest. A  missing group or a group of another account returns 404, even for a DocSpace admin. The call is read-only. With `includeMembers` set to false, `rooms` is null, but `totalRooms` is still filled. The  `rooms` list skips archived rooms, rooms of the other section, and rooms the caller can no longer read. The  `totalRooms` count uses the same rule. A skipped room returns after it leaves the archive or the caller gets  access again. Rooms stored in the portal come before rooms of third-party storages.
   *
   * REST API Reference for getRoomGroupInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-group-info/
   *
   * @param id The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. (required)
   * @param includeMembers Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`. (optional)
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper getRoomGroupInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Boolean includeMembers) throws ApiException {
    return this.getRoomGroupInfo(id, includeMembers, Collections.emptyMap());
  }


  /**
   * Get room group info
   * Returns one room group of the caller with its rooms. Any signed-in user can call it, including a guest. A  missing group or a group of another account returns 404, even for a DocSpace admin. The call is read-only. With `includeMembers` set to false, `rooms` is null, but `totalRooms` is still filled. The  `rooms` list skips archived rooms, rooms of the other section, and rooms the caller can no longer read. The  `totalRooms` count uses the same rule. A skipped room returns after it leaves the archive or the caller gets  access again. Rooms stored in the portal come before rooms of third-party storages.
   *
   * REST API Reference for getRoomGroupInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-group-info/
   *
   * @param id The room group to act on, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. (required)
   * @param includeMembers Whether the rooms of the group are listed in the answer: true fills the `rooms` array, false leaves it out and  reports only how many there are in `totalRooms`. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper getRoomGroupInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Boolean includeMembers, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getRoomGroupInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/group/{id}"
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

    TypeReference<RoomGroupWrapper> localVarReturnType = new TypeReference<RoomGroupWrapper>() {};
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
   * List room groups
   * Returns the room groups of the caller in the section of `searchArea`, each with its rooms. Groups  of other members never appear, even for a DocSpace admin. Any signed-in user can call it, including a guest. The  call is read-only. The list has no paging or total, and its order is not fixed. An empty array means the caller  has no groups in this section. With `includeMembers` set to false, `rooms` is null in every entry, but  `totalRooms` is still filled. Each `rooms` list skips archived rooms, rooms of the other section, and rooms the  caller can no longer read. The `totalRooms` count uses the same rule. A skipped room returns after it leaves the  archive or the caller gets access again. If `searchArea` is not `Active`, `Forms`, or `PrivateRooms`, the call  returns 400. To get one group, use `GET api/2.0/files/group/{id}`.
   *
   * REST API Reference for getRoomGroups Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-groups/
   *
   * @param includeMembers Whether the rooms of each group are listed in the answer: true fills the `rooms` array of every entry, false  leaves it out and reports only how many there are in `totalRooms`. (optional)
   * @param searchArea The section to list the groups of: Active for Rooms and Forms for Forms. Active when omitted. (optional)
   * @return RoomGroupArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupArrayWrapper getRoomGroups(@javax.annotation.Nullable Boolean includeMembers, @javax.annotation.Nullable SearchArea searchArea) throws ApiException {
    return this.getRoomGroups(includeMembers, searchArea, Collections.emptyMap());
  }


  /**
   * List room groups
   * Returns the room groups of the caller in the section of `searchArea`, each with its rooms. Groups  of other members never appear, even for a DocSpace admin. Any signed-in user can call it, including a guest. The  call is read-only. The list has no paging or total, and its order is not fixed. An empty array means the caller  has no groups in this section. With `includeMembers` set to false, `rooms` is null in every entry, but  `totalRooms` is still filled. Each `rooms` list skips archived rooms, rooms of the other section, and rooms the  caller can no longer read. The `totalRooms` count uses the same rule. A skipped room returns after it leaves the  archive or the caller gets access again. If `searchArea` is not `Active`, `Forms`, or `PrivateRooms`, the call  returns 400. To get one group, use `GET api/2.0/files/group/{id}`.
   *
   * REST API Reference for getRoomGroups Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-groups/
   *
   * @param includeMembers Whether the rooms of each group are listed in the answer: true fills the `rooms` array of every entry, false  leaves it out and reports only how many there are in `totalRooms`. (optional)
   * @param searchArea The section to list the groups of: Active for Rooms and Forms for Forms. Active when omitted. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return RoomGroupArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupArrayWrapper getRoomGroups(@javax.annotation.Nullable Boolean includeMembers, @javax.annotation.Nullable SearchArea searchArea, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/group";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("includeMembers", includeMembers));
    localVarQueryParams.addAll(apiClient.parameterToPair("searchArea", searchArea));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<RoomGroupArrayWrapper> localVarReturnType = new TypeReference<RoomGroupArrayWrapper>() {};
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
   * Update room group
   * Updates a room group of the caller. It can rename the group, add rooms, and remove rooms in one call. Any  signed-in user can call it, including a guest. A missing group or a group of another account returns 404, even  for a DocSpace admin. The call changes data. You can repeat it with the same body. It applies the name first,  then `roomsToAdd`, then `roomsToRemove`. A later failure does not undo the earlier steps. An empty body changes  nothing. If every field the body sends is null, the call returns 400. The call removes a linked room even  without access, unless an earlier step of the call fails. If no room of `roomsToAdd` can be added, the call  fails. It returns 403 if a listed identifier exists but is not a room the caller can read. If all existing rooms  are readable but in the other section, it returns 400. If no listed room exists, it returns 404. These rules  also apply to the identifiers of `roomsToRemove` that are not in the group, without the section check. If only  some rooms can be applied, the call applies them but returns 403. A string identifier that names no third-party  storage also returns 404. The call returns 400 for a blank or too long name, a malformed room identifier, or a  disconnected storage account.
   *
   * REST API Reference for updateRoomGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room-group/
   *
   * @param id The room group to change, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. (required)
   * @param updateRoomGroupRequest The changes to apply. Carrying none of them leaves the group as it is, and each of them may be sent on its own  or together with the others. (required)
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper updateRoomGroup(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UpdateRoomGroupRequest updateRoomGroupRequest) throws ApiException {
    return this.updateRoomGroup(id, updateRoomGroupRequest, Collections.emptyMap());
  }


  /**
   * Update room group
   * Updates a room group of the caller. It can rename the group, add rooms, and remove rooms in one call. Any  signed-in user can call it, including a guest. A missing group or a group of another account returns 404, even  for a DocSpace admin. The call changes data. You can repeat it with the same body. It applies the name first,  then `roomsToAdd`, then `roomsToRemove`. A later failure does not undo the earlier steps. An empty body changes  nothing. If every field the body sends is null, the call returns 400. The call removes a linked room even  without access, unless an earlier step of the call fails. If no room of `roomsToAdd` can be added, the call  fails. It returns 403 if a listed identifier exists but is not a room the caller can read. If all existing rooms  are readable but in the other section, it returns 400. If no listed room exists, it returns 404. These rules  also apply to the identifiers of `roomsToRemove` that are not in the group, without the section check. If only  some rooms can be applied, the call applies them but returns 403. A string identifier that names no third-party  storage also returns 404. The call returns 400 for a blank or too long name, a malformed room identifier, or a  disconnected storage account.
   *
   * REST API Reference for updateRoomGroup Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-room-group/
   *
   * @param id The room group to change, identified by the value `GET api/2.0/files/group` reports for it. A group of another  account cannot be addressed and reads as missing. (required)
   * @param updateRoomGroupRequest The changes to apply. Carrying none of them leaves the group as it is, and each of them may be sent on its own  or together with the others. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return RoomGroupWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomGroupWrapper updateRoomGroup(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UpdateRoomGroupRequest updateRoomGroupRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateRoomGroupRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling updateRoomGroup");
    }
    
    // verify the required parameter 'updateRoomGroupRequest' is set
    if (updateRoomGroupRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'updateRoomGroupRequest' when calling updateRoomGroup");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/group/{id}"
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

    TypeReference<RoomGroupWrapper> localVarReturnType = new TypeReference<RoomGroupWrapper>() {};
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
