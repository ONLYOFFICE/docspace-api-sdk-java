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

import org.openapitools.client.model.EncryptionKeyArrayWrapper;
import org.openapitools.client.model.EncryptionKeyRequestDto;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.RoomMissingFileKeysArrayWrapper;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class PrivacyRoomApi extends BaseApi {

  public PrivacyRoomApi() {
    super(Configuration.getDefaultApiClient());
  }

  public PrivacyRoomApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Delete an encryption key
   * Deletes one encryption key pair of the calling user. The other pairs stay unchanged. Any signed-in user can call  it, except a guest. A guest gets 403. The deletion cannot be undone, and a repeated call returns 404. The call  returns 204 with no body. Before DocSpace 4.0, it returned 200 with the remaining keys. To read the remaining  keys, use `GET api/2.0/privacyroom/keys`. After the caller deletes the last key,  `GET api/2.0/privacyroom/{roomId}/access` returns 403 for all their private rooms. The rooms and their content  stay unchanged. To restore access, create a key with `POST api/2.0/privacyroom/keys`. If the caller has no  pair with this `id`, the call returns 404. A malformed `id` returns 400.
   *
   * REST API Reference for deleteKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-keys/
   *
   * @param id The pair to delete, taken from the `id` of an entry of `GET api/2.0/privacyroom/keys`. Only the caller's own  pairs can be named here. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteKeys(@javax.annotation.Nonnull UUID id) throws ApiException {
    this.deleteKeys(id, Collections.emptyMap());
  }


  /**
   * Delete an encryption key
   * Deletes one encryption key pair of the calling user. The other pairs stay unchanged. Any signed-in user can call  it, except a guest. A guest gets 403. The deletion cannot be undone, and a repeated call returns 404. The call  returns 204 with no body. Before DocSpace 4.0, it returned 200 with the remaining keys. To read the remaining  keys, use `GET api/2.0/privacyroom/keys`. After the caller deletes the last key,  `GET api/2.0/privacyroom/{roomId}/access` returns 403 for all their private rooms. The rooms and their content  stay unchanged. To restore access, create a key with `POST api/2.0/privacyroom/keys`. If the caller has no  pair with this `id`, the call returns 404. A malformed `id` returns 400.
   *
   * REST API Reference for deleteKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-keys/
   *
   * @param id The pair to delete, taken from the `id` of an entry of `GET api/2.0/privacyroom/keys`. Only the caller's own  pairs can be named here. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteKeys(@javax.annotation.Nonnull UUID id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deleteKeys");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/keys/{id}"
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
   * Get public keys of room invitees
   * Returns the public encryption keys of users that you plan to invite to a private room. Use them to encrypt the  file keys of the room for these users before you invite them. Requires the right to change the access of the  room, which the room owner and room managers have. Other callers get 403. A DocSpace admin who is not a member  also gets 403. It also returns 403 for an archived room. The call is read-only and invites nobody. To invite  the users, use `PUT api/2.0/files/rooms/{id}/share`. The answer has one entry per key and never includes  `privateKeyEnc`, even for the caller. It has no entry for a user without a key, a guest, a disabled user, or an  unknown user. A user without a key must first create one with `POST api/2.0/privacyroom/keys`. The call counts  a repeated user ID once. Without `userIds`, it returns an empty list. To get the keys of current members, use  `GET api/2.0/privacyroom/{roomId}/access`. The call returns 400 if the room is not private or `roomId` is a  folder inside a room. A malformed user ID also returns 400. If the room is unknown, the call returns 404.
   *
   * REST API Reference for getRoomCandidateKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-candidate-keys/
   *
   * @param roomId The private room the people are invited to. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`. (required)
   * @param userIds The people to read the keys of, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of  a user returned by `GET api/2.0/people`. (optional)
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getRoomCandidateKeys(@javax.annotation.Nonnull Integer roomId, @javax.annotation.Nullable List<UUID> userIds) throws ApiException {
    return this.getRoomCandidateKeys(roomId, userIds, Collections.emptyMap());
  }


  /**
   * Get public keys of room invitees
   * Returns the public encryption keys of users that you plan to invite to a private room. Use them to encrypt the  file keys of the room for these users before you invite them. Requires the right to change the access of the  room, which the room owner and room managers have. Other callers get 403. A DocSpace admin who is not a member  also gets 403. It also returns 403 for an archived room. The call is read-only and invites nobody. To invite  the users, use `PUT api/2.0/files/rooms/{id}/share`. The answer has one entry per key and never includes  `privateKeyEnc`, even for the caller. It has no entry for a user without a key, a guest, a disabled user, or an  unknown user. A user without a key must first create one with `POST api/2.0/privacyroom/keys`. The call counts  a repeated user ID once. Without `userIds`, it returns an empty list. To get the keys of current members, use  `GET api/2.0/privacyroom/{roomId}/access`. The call returns 400 if the room is not private or `roomId` is a  folder inside a room. A malformed user ID also returns 400. If the room is unknown, the call returns 404.
   *
   * REST API Reference for getRoomCandidateKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-candidate-keys/
   *
   * @param roomId The private room the people are invited to. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`. (required)
   * @param userIds The people to read the keys of, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of  a user returned by `GET api/2.0/people`. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getRoomCandidateKeys(@javax.annotation.Nonnull Integer roomId, @javax.annotation.Nullable List<UUID> userIds, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'roomId' is set
    if (roomId == null) {
      throw new ApiException(400, "Missing the required parameter 'roomId' when calling getRoomCandidateKeys");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/{roomId}/access/candidates"
      .replaceAll("\\{" + "roomId" + "\\}", apiClient.escapeString(apiClient.parameterToString(roomId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "userIds", userIds));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EncryptionKeyArrayWrapper> localVarReturnType = new TypeReference<EncryptionKeyArrayWrapper>() {};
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
   * Get missing file keys of a room
   * Returns the encrypted files of a private room that each user cannot open yet, in all folders of the room. An app  then writes only the missing keys with `PUT api/2.0/files/{fileId}/access`. With `userIds`, the call checks  these users, members or not, and the links of the room named there. Without `userIds`, it checks the room owner,  the members, and every working external link in the room. A link is checked only for the files it opens, and its  entry has `isLink` true. Before you change the room owner with `POST api/2.0/files/owner`, check the new owner  here. That call refuses a new owner who misses a key. Requires the right to change the access of the room, which  the room owner and room managers have. Other callers get 403. A DocSpace admin who is not a member also gets  403. It also returns 403 for an archived room. The call is read-only. The answer has one entry per user who  misses a key. An empty list means that no key is missing. The call skips files stored without encryption and IDs  of unknown users. The call returns 400 if the room is not private or `roomId` is a folder inside a room. A  malformed user ID also returns 400. If the room is unknown, the call returns 404.
   *
   * REST API Reference for getRoomMissingFileKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-missing-file-keys/
   *
   * @param roomId The private room to check. Take it from the `id` of the room returned by `POST api/2.0/files/rooms` or listed by  `GET api/2.0/files/rooms`. (required)
   * @param userIds The people to check, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of a user  returned by `GET api/2.0/people`. (optional)
   * @return RoomMissingFileKeysArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomMissingFileKeysArrayWrapper getRoomMissingFileKeys(@javax.annotation.Nonnull Integer roomId, @javax.annotation.Nullable List<UUID> userIds) throws ApiException {
    return this.getRoomMissingFileKeys(roomId, userIds, Collections.emptyMap());
  }


  /**
   * Get missing file keys of a room
   * Returns the encrypted files of a private room that each user cannot open yet, in all folders of the room. An app  then writes only the missing keys with `PUT api/2.0/files/{fileId}/access`. With `userIds`, the call checks  these users, members or not, and the links of the room named there. Without `userIds`, it checks the room owner,  the members, and every working external link in the room. A link is checked only for the files it opens, and its  entry has `isLink` true. Before you change the room owner with `POST api/2.0/files/owner`, check the new owner  here. That call refuses a new owner who misses a key. Requires the right to change the access of the room, which  the room owner and room managers have. Other callers get 403. A DocSpace admin who is not a member also gets  403. It also returns 403 for an archived room. The call is read-only. The answer has one entry per user who  misses a key. An empty list means that no key is missing. The call skips files stored without encryption and IDs  of unknown users. The call returns 400 if the room is not private or `roomId` is a folder inside a room. A  malformed user ID also returns 400. If the room is unknown, the call returns 404.
   *
   * REST API Reference for getRoomMissingFileKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-missing-file-keys/
   *
   * @param roomId The private room to check. Take it from the `id` of the room returned by `POST api/2.0/files/rooms` or listed by  `GET api/2.0/files/rooms`. (required)
   * @param userIds The people to check, repeated once per user (`userIds=...&userIds=...`). Take each from the `id` of a user  returned by `GET api/2.0/people`. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return RoomMissingFileKeysArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public RoomMissingFileKeysArrayWrapper getRoomMissingFileKeys(@javax.annotation.Nonnull Integer roomId, @javax.annotation.Nullable List<UUID> userIds, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'roomId' is set
    if (roomId == null) {
      throw new ApiException(400, "Missing the required parameter 'roomId' when calling getRoomMissingFileKeys");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/{roomId}/access/missing"
      .replaceAll("\\{" + "roomId" + "\\}", apiClient.escapeString(apiClient.parameterToString(roomId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "userIds", userIds));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<RoomMissingFileKeysArrayWrapper> localVarReturnType = new TypeReference<RoomMissingFileKeysArrayWrapper>() {};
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
   * Get own encryption keys
   * Returns every encryption key pair of the calling user, including the encrypted private half. Any signed-in user  can call it. The call is read-only. If the caller has no key yet, the answer is an empty list or has no body. A  guest cannot create keys, so a guest gets this empty answer unless they had keys before. A user without a key  cannot be invited to a private room. To create a key, use `POST api/2.0/privacyroom/keys`. To get the keys of a  private room, use `GET api/2.0/privacyroom/{roomId}/access`. To get the keys of one file, use `GET  api/2.0/files/file/{fileId}/publickeys`.
   *
   * REST API Reference for getUserKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-keys/
   *
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getUserKeys() throws ApiException {
    return this.getUserKeys(Collections.emptyMap());
  }


  /**
   * Get own encryption keys
   * Returns every encryption key pair of the calling user, including the encrypted private half. Any signed-in user  can call it. The call is read-only. If the caller has no key yet, the answer is an empty list or has no body. A  guest cannot create keys, so a guest gets this empty answer unless they had keys before. A user without a key  cannot be invited to a private room. To create a key, use `POST api/2.0/privacyroom/keys`. To get the keys of a  private room, use `GET api/2.0/privacyroom/{roomId}/access`. To get the keys of one file, use `GET  api/2.0/files/file/{fileId}/publickeys`.
   *
   * REST API Reference for getUserKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-keys/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getUserKeys(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/keys";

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

    TypeReference<EncryptionKeyArrayWrapper> localVarReturnType = new TypeReference<EncryptionKeyArrayWrapper>() {};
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
   * Get private room access keys
   * Returns the encryption keys of all members of a private room, one entry per key. An app uses them to encrypt a  file key for every member. Requires membership in the room, with any access level, and a key of the caller's  own. Other callers get 403. A DocSpace admin who is not a member also gets 403. The call is read-only. Only the  caller's own entries include `privateKeyEnc`. The call skips entries without a public key. Each working external  link of the room or of an item in it adds one entry with `isLink` true. A link entry carries the link's id and  public key, never `privateKeyEnc`. A revoked or expired link is not listed. An archived private room still  returns its keys. To get the keys of one file, use `GET api/2.0/files/file/{fileId}/publickeys`. To get the keys  of users before you invite them, use `GET api/2.0/privacyroom/{roomId}/access/candidates`. If the room is not  private, the call returns 400. If the room is unknown or in Trash, the call returns 404.
   *
   * REST API Reference for getUserKeysForRoom Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-keys-for-room/
   *
   * @param roomId The private room whose access keys are read. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`. (required)
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getUserKeysForRoom(@javax.annotation.Nonnull Integer roomId) throws ApiException {
    return this.getUserKeysForRoom(roomId, Collections.emptyMap());
  }


  /**
   * Get private room access keys
   * Returns the encryption keys of all members of a private room, one entry per key. An app uses them to encrypt a  file key for every member. Requires membership in the room, with any access level, and a key of the caller's  own. Other callers get 403. A DocSpace admin who is not a member also gets 403. The call is read-only. Only the  caller's own entries include `privateKeyEnc`. The call skips entries without a public key. Each working external  link of the room or of an item in it adds one entry with `isLink` true. A link entry carries the link's id and  public key, never `privateKeyEnc`. A revoked or expired link is not listed. An archived private room still  returns its keys. To get the keys of one file, use `GET api/2.0/files/file/{fileId}/publickeys`. To get the keys  of users before you invite them, use `GET api/2.0/privacyroom/{roomId}/access/candidates`. If the room is not  private, the call returns 400. If the room is unknown or in Trash, the call returns 404.
   *
   * REST API Reference for getUserKeysForRoom Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-keys-for-room/
   *
   * @param roomId The private room whose access keys are read. Take it from the `id` of the room returned by  `POST api/2.0/files/rooms` or listed by `GET api/2.0/files/rooms`. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getUserKeysForRoom(@javax.annotation.Nonnull Integer roomId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'roomId' is set
    if (roomId == null) {
      throw new ApiException(400, "Missing the required parameter 'roomId' when calling getUserKeysForRoom");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/{roomId}/access"
      .replaceAll("\\{" + "roomId" + "\\}", apiClient.escapeString(apiClient.parameterToString(roomId)));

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

    TypeReference<EncryptionKeyArrayWrapper> localVarReturnType = new TypeReference<EncryptionKeyArrayWrapper>() {};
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
   * Rotate an encryption key
   * Replaces the key material of one encryption key pair of the calling user. The call finds the pair by `id` and  leaves the other pairs unchanged. Without `id`, it replaces the pair with the all-zero `id`. The call replaces  both halves, so send the private half even when it does not change. Any signed-in user can call it, except a  guest. A guest gets 403. The call changes data, and you can repeat it with the same body. It returns every key  the caller holds after the change. After this call, `GET api/2.0/privacyroom/{roomId}/access` returns the new  public half. To create a pair, use `POST api/2.0/privacyroom/keys`. If the caller has no pair with this `id`,  the call returns 404. The call returns 400 if the body is missing, `publicKey` or `privateKeyEnc` is blank, or  a key is too long. A malformed `id` also returns 400. A 400 leaves the stored pair unchanged.
   *
   * REST API Reference for replaceKey Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/replace-key/
   *
   * @param encryptionKeyRequestDto  (optional)
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper replaceKey(@javax.annotation.Nullable EncryptionKeyRequestDto encryptionKeyRequestDto) throws ApiException {
    return this.replaceKey(encryptionKeyRequestDto, Collections.emptyMap());
  }


  /**
   * Rotate an encryption key
   * Replaces the key material of one encryption key pair of the calling user. The call finds the pair by `id` and  leaves the other pairs unchanged. Without `id`, it replaces the pair with the all-zero `id`. The call replaces  both halves, so send the private half even when it does not change. Any signed-in user can call it, except a  guest. A guest gets 403. The call changes data, and you can repeat it with the same body. It returns every key  the caller holds after the change. After this call, `GET api/2.0/privacyroom/{roomId}/access` returns the new  public half. To create a pair, use `POST api/2.0/privacyroom/keys`. If the caller has no pair with this `id`,  the call returns 404. The call returns 400 if the body is missing, `publicKey` or `privateKeyEnc` is blank, or  a key is too long. A malformed `id` also returns 400. A 400 leaves the stored pair unchanged.
   *
   * REST API Reference for replaceKey Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/replace-key/
   *
   * @param encryptionKeyRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper replaceKey(@javax.annotation.Nullable EncryptionKeyRequestDto encryptionKeyRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = encryptionKeyRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/keys";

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

    TypeReference<EncryptionKeyArrayWrapper> localVarReturnType = new TypeReference<EncryptionKeyArrayWrapper>() {};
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
   * Create an encryption key
   * Creates an encryption key pair for the calling user. A user needs at least one key before anyone can invite  them to a private room. Any signed-in user can call it, except a guest. A guest gets 403. The call changes data,  and a repeated call with the same `id` returns 409. A body without `id` uses the all-zero `id`, so its repeat  also returns 409. It returns 201 with every key the caller now holds. Before DocSpace 4.0, it returned 200 with  the same body. To change an existing pair, use `PUT api/2.0/privacyroom/keys`. The call returns 400 if the body  is missing, `publicKey` or `privateKeyEnc` is blank, or a key is too long. A malformed `id` also returns 400.
   *
   * REST API Reference for setKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-keys/
   *
   * @param encryptionKeyRequestDto  (optional)
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper setKeys(@javax.annotation.Nullable EncryptionKeyRequestDto encryptionKeyRequestDto) throws ApiException {
    return this.setKeys(encryptionKeyRequestDto, Collections.emptyMap());
  }


  /**
   * Create an encryption key
   * Creates an encryption key pair for the calling user. A user needs at least one key before anyone can invite  them to a private room. Any signed-in user can call it, except a guest. A guest gets 403. The call changes data,  and a repeated call with the same `id` returns 409. A body without `id` uses the all-zero `id`, so its repeat  also returns 409. It returns 201 with every key the caller now holds. Before DocSpace 4.0, it returned 200 with  the same body. To change an existing pair, use `PUT api/2.0/privacyroom/keys`. The call returns 400 if the body  is missing, `publicKey` or `privateKeyEnc` is blank, or a key is too long. A malformed `id` also returns 400.
   *
   * REST API Reference for setKeys Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-keys/
   *
   * @param encryptionKeyRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper setKeys(@javax.annotation.Nullable EncryptionKeyRequestDto encryptionKeyRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = encryptionKeyRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/privacyroom/keys";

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

    TypeReference<EncryptionKeyArrayWrapper> localVarReturnType = new TypeReference<EncryptionKeyArrayWrapper>() {};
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
