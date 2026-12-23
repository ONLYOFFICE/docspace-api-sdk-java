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

package org.openapitools.client.api.Files;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.FolderArrayWrapper;
import org.openapitools.client.model.UpdateRoomsQuotaRequestDto;
import org.openapitools.client.model.UpdateRoomsRoomIdsRequestDto;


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
   * Reset the room quota limit
   * Restores the default room quota of the portal on each listed room. AI projects, Knowledge rooms and  Instructions rooms get the default AI agent quota instead. It returns the updated rooms in the order of  `roomIds`. This does not remove the limit. The room then follows the portal default, which a  DocSpace admin can change at any time. Requires the room manager role in each room. Other callers get 403.  The call changes data, and you can repeat it with the same body. The call skips unknown rooms and rooms in  third-party storage. The call is not atomic. If a room fails, the rooms before it keep the default, and the  rest keep their limit. It returns 403 if the room quota feature is off, or a room is in Trash or the archive.  For AI projects, Knowledge rooms and Instructions rooms, it checks the AI agent quota feature instead. To give  the rooms their own value, use `PUT api/2.0/files/rooms/roomquota`. To remove the custom limit, send a  `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.
   *
   * REST API Reference for resetRoomQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-room-quota/
   *
   * @param updateRoomsRoomIdsRequestDto  (optional)
   * @return FolderArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FolderArrayWrapper resetRoomQuota(@javax.annotation.Nullable UpdateRoomsRoomIdsRequestDto updateRoomsRoomIdsRequestDto) throws ApiException {
    return this.resetRoomQuota(updateRoomsRoomIdsRequestDto, Collections.emptyMap());
  }


  /**
   * Reset the room quota limit
   * Restores the default room quota of the portal on each listed room. AI projects, Knowledge rooms and  Instructions rooms get the default AI agent quota instead. It returns the updated rooms in the order of  `roomIds`. This does not remove the limit. The room then follows the portal default, which a  DocSpace admin can change at any time. Requires the room manager role in each room. Other callers get 403.  The call changes data, and you can repeat it with the same body. The call skips unknown rooms and rooms in  third-party storage. The call is not atomic. If a room fails, the rooms before it keep the default, and the  rest keep their limit. It returns 403 if the room quota feature is off, or a room is in Trash or the archive.  For AI projects, Knowledge rooms and Instructions rooms, it checks the AI agent quota feature instead. To give  the rooms their own value, use `PUT api/2.0/files/rooms/roomquota`. To remove the custom limit, send a  `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.
   *
   * REST API Reference for resetRoomQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-room-quota/
   *
   * @param updateRoomsRoomIdsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FolderArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FolderArrayWrapper resetRoomQuota(@javax.annotation.Nullable UpdateRoomsRoomIdsRequestDto updateRoomsRoomIdsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateRoomsRoomIdsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/resetquota";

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

    TypeReference<FolderArrayWrapper> localVarReturnType = new TypeReference<FolderArrayWrapper>() {};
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
   * Change the room quota limit
   * Sets one custom storage limit, in bytes, on each listed room. It returns the updated rooms in the order of  `roomIds`. Requires the room manager role in each room. Other callers get 403. The call changes data, and you  can repeat it with the same body. A room that already has this limit stays the same and is still returned.  The call skips unknown rooms and rooms in third-party storage. The call is not atomic. If a room fails, the  rooms before it keep the new limit. So check each room after a failed call. The call returns 403 if the room  quota feature is turned off, or `quota` exceeds the portal storage limit. For AI projects, Knowledge rooms  and Instructions rooms, it checks the AI agent quota feature instead. It also returns 403 for a room in Trash  or in the archive. To restore the portal default, use `PUT api/2.0/files/rooms/resetquota`. To remove the  custom limit, send a `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.
   *
   * REST API Reference for updateRoomsQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-rooms-quota/
   *
   * @param updateRoomsQuotaRequestDto  (optional)
   * @return FolderArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FolderArrayWrapper updateRoomsQuota(@javax.annotation.Nullable UpdateRoomsQuotaRequestDto updateRoomsQuotaRequestDto) throws ApiException {
    return this.updateRoomsQuota(updateRoomsQuotaRequestDto, Collections.emptyMap());
  }


  /**
   * Change the room quota limit
   * Sets one custom storage limit, in bytes, on each listed room. It returns the updated rooms in the order of  `roomIds`. Requires the room manager role in each room. Other callers get 403. The call changes data, and you  can repeat it with the same body. A room that already has this limit stays the same and is still returned.  The call skips unknown rooms and rooms in third-party storage. The call is not atomic. If a room fails, the  rooms before it keep the new limit. So check each room after a failed call. The call returns 403 if the room  quota feature is turned off, or `quota` exceeds the portal storage limit. For AI projects, Knowledge rooms  and Instructions rooms, it checks the AI agent quota feature instead. It also returns 403 for a room in Trash  or in the archive. To restore the portal default, use `PUT api/2.0/files/rooms/resetquota`. To remove the  custom limit, send a `quota` of `-1` to `PUT api/2.0/files/rooms/{id}`. If a number in  `roomIds` is not a 32-bit integer, the call returns 400.  Raises the `room.updated` webhook for every listed room, even when its quota does not change. Raises the `agent.updated` webhook instead for a listed AI agent. Raises the `skillSet.updated` webhook instead for a listed skill set. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base. Raises the `folder.updated` webhook instead for a listed ID that is a folder, not a room.
   *
   * REST API Reference for updateRoomsQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-rooms-quota/
   *
   * @param updateRoomsQuotaRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FolderArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FolderArrayWrapper updateRoomsQuota(@javax.annotation.Nullable UpdateRoomsQuotaRequestDto updateRoomsQuotaRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateRoomsQuotaRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/roomquota";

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

    TypeReference<FolderArrayWrapper> localVarReturnType = new TypeReference<FolderArrayWrapper>() {};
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
