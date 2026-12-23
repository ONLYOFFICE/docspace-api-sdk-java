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

import org.openapitools.client.model.AceShortArrayWrapper;
import org.openapitools.client.model.BaseBatchRequestDto;
import org.openapitools.client.model.BooleanWrapper;
import org.openapitools.client.model.ChangeOwnerRequestDto;
import org.openapitools.client.model.EncryptionKeyArrayWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.ExternalShareRequestParam;
import org.openapitools.client.model.ExternalShareWrapper;
import org.openapitools.client.model.FileEntryBaseArrayWrapper;
import org.openapitools.client.model.FileShareArrayWrapper;
import org.openapitools.client.model.GroupMemberSecurityArrayWrapper;
import org.openapitools.client.model.MentionArrayWrapper;
import org.openapitools.client.model.MentionMessageRequest;
import org.openapitools.client.model.SecurityInfoRequestDto;
import org.openapitools.client.model.SecurityInfoSimpleRequestDto;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SharingApi extends BaseApi {

  public SharingApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SharingApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Unlock a password-protected link
   * Checks the password of a protected external share link, and returns the same data as `GET  api/2.0/files/share/{key}`. Call it after that operation reports that the link requires a password. Anyone can  call it without signing in. A signed-in caller who can read the room does not need the password. The call  changes data but not the entry. The portal remembers a correct password for the caller, so later requests with  the token skip it. The portal counts only wrong passwords for each link and calling address. So you can repeat  the call with the correct password. A wrong password gives an invalid-password `status`, not an HTTP error. The  portal then forgets the remembered password. After too many attempts, the call returns 403 until the block  expires, even with the correct password. A link of an item in a private room takes `proof` instead of `password`  and ignores a password. The call compares SHA-256 of the 32 decoded bytes of `proof` with the link's stored  hash. A proof that does not decode to 32 bytes is wrong. Other links ignore `proof`. A correct proof also  returns the sealed key of the link in `linkPrivateKeyEnc`. Wrong proofs count as wrong passwords. A new password  or a revoked link ends the remembered proof.
   *
   * REST API Reference for applyExternalSharePassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/apply-external-share-password/
   *
   * @param key The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand. (required)
   * @param externalShareRequestParam The body of the request, holding the password to check. (required)
   * @return ExternalShareWrapper
   * @throws ApiException if fails to make API call
   */
  public ExternalShareWrapper applyExternalSharePassword(@javax.annotation.Nonnull String key, @javax.annotation.Nonnull ExternalShareRequestParam externalShareRequestParam) throws ApiException {
    return this.applyExternalSharePassword(key, externalShareRequestParam, Collections.emptyMap());
  }


  /**
   * Unlock a password-protected link
   * Checks the password of a protected external share link, and returns the same data as `GET  api/2.0/files/share/{key}`. Call it after that operation reports that the link requires a password. Anyone can  call it without signing in. A signed-in caller who can read the room does not need the password. The call  changes data but not the entry. The portal remembers a correct password for the caller, so later requests with  the token skip it. The portal counts only wrong passwords for each link and calling address. So you can repeat  the call with the correct password. A wrong password gives an invalid-password `status`, not an HTTP error. The  portal then forgets the remembered password. After too many attempts, the call returns 403 until the block  expires, even with the correct password. A link of an item in a private room takes `proof` instead of `password`  and ignores a password. The call compares SHA-256 of the 32 decoded bytes of `proof` with the link's stored  hash. A proof that does not decode to 32 bytes is wrong. Other links ignore `proof`. A correct proof also  returns the sealed key of the link in `linkPrivateKeyEnc`. Wrong proofs count as wrong passwords. A new password  or a revoked link ends the remembered proof.
   *
   * REST API Reference for applyExternalSharePassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/apply-external-share-password/
   *
   * @param key The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand. (required)
   * @param externalShareRequestParam The body of the request, holding the password to check. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return ExternalShareWrapper
   * @throws ApiException if fails to make API call
   */
  public ExternalShareWrapper applyExternalSharePassword(@javax.annotation.Nonnull String key, @javax.annotation.Nonnull ExternalShareRequestParam externalShareRequestParam, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = externalShareRequestParam;
    
    // verify the required parameter 'key' is set
    if (key == null) {
      throw new ApiException(400, "Missing the required parameter 'key' when calling applyExternalSharePassword");
    }
    
    // verify the required parameter 'externalShareRequestParam' is set
    if (externalShareRequestParam == null) {
      throw new ApiException(400, "Missing the required parameter 'externalShareRequestParam' when calling applyExternalSharePassword");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/share/{key}/password"
      .replaceAll("\\{" + "key" + "\\}", apiClient.escapeString(apiClient.parameterToString(key)));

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

    TypeReference<ExternalShareWrapper> localVarReturnType = new TypeReference<ExternalShareWrapper>() {};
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
   * Change the room or file owner
   * Changes the owner of the listed rooms and files to one account. Requires the owner of each listed entry, or a  DocSpace admin. Other callers get 403. In a private room, a DocSpace admin must also be a member. Any role  works. The call changes data, one entry at a time. It stops at the first entry it may not change, and earlier  entries stay changed. An entry that the account already owns stays unchanged, so you can repeat the call. The  previous owner stays in a transferred room as its room manager. A transferred file gets a new version by the new  owner. The call skips third-party files. The call returns 403 if the new owner is not an active DocSpace admin  or room admin. It also returns 403 for a private room if the new owner has no encryption keys. It also returns  403 for a folder that is not a room, or a file outside the common section. A file that is locked or being edited  also returns 403. If the new owner lacks keys to some encrypted files of a private room, the call returns 409.  To find these files, use `GET api/2.0/privacyroom/{roomId}/access/missing`. After their keys are added, repeat  the call. Without `userId`, the call returns 400. It also returns 400 for a numeric id that is not a 32-bit  integer. A string file id that points to a storage account that is not connected also returns 400.  Raises the `room.updated` webhook for every listed room whose owner changes. Raises the `agent.updated` webhook instead for a listed AI agent whose owner changes. Raises the `skillSet.updated` webhook instead for a listed skill set whose owner changes. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base whose owner changes. Raises the `file.updated` webhook for every file whose owner changes.
   *
   * REST API Reference for changeFileOwner Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-file-owner/
   *
   * @param changeOwnerRequestDto  (optional)
   * @return FileEntryBaseArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileEntryBaseArrayWrapper changeFileOwner(@javax.annotation.Nullable ChangeOwnerRequestDto changeOwnerRequestDto) throws ApiException {
    return this.changeFileOwner(changeOwnerRequestDto, Collections.emptyMap());
  }


  /**
   * Change the room or file owner
   * Changes the owner of the listed rooms and files to one account. Requires the owner of each listed entry, or a  DocSpace admin. Other callers get 403. In a private room, a DocSpace admin must also be a member. Any role  works. The call changes data, one entry at a time. It stops at the first entry it may not change, and earlier  entries stay changed. An entry that the account already owns stays unchanged, so you can repeat the call. The  previous owner stays in a transferred room as its room manager. A transferred file gets a new version by the new  owner. The call skips third-party files. The call returns 403 if the new owner is not an active DocSpace admin  or room admin. It also returns 403 for a private room if the new owner has no encryption keys. It also returns  403 for a folder that is not a room, or a file outside the common section. A file that is locked or being edited  also returns 403. If the new owner lacks keys to some encrypted files of a private room, the call returns 409.  To find these files, use `GET api/2.0/privacyroom/{roomId}/access/missing`. After their keys are added, repeat  the call. Without `userId`, the call returns 400. It also returns 400 for a numeric id that is not a 32-bit  integer. A string file id that points to a storage account that is not connected also returns 400.  Raises the `room.updated` webhook for every listed room whose owner changes. Raises the `agent.updated` webhook instead for a listed AI agent whose owner changes. Raises the `skillSet.updated` webhook instead for a listed skill set whose owner changes. Raises the `knowledgeBase.updated` webhook instead for a listed knowledge base whose owner changes. Raises the `file.updated` webhook for every file whose owner changes.
   *
   * REST API Reference for changeFileOwner Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-file-owner/
   *
   * @param changeOwnerRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileEntryBaseArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileEntryBaseArrayWrapper changeFileOwner(@javax.annotation.Nullable ChangeOwnerRequestDto changeOwnerRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = changeOwnerRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/owner";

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

    TypeReference<FileEntryBaseArrayWrapper> localVarReturnType = new TypeReference<FileEntryBaseArrayWrapper>() {};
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
   * Get file encryption keys
   * Returns the encryption keys that open a file in a private room. The list has the public keys of each member who  has access to the file and has keys. The caller's own entries also have the encrypted private key. The entries  of other members have no private key. The call skips members without keys and members who have access only  through a group. A member without keys cannot open the file. They add keys with `POST api/2.0/privacyroom/keys`,  then someone issues their file key. Requires read access to the file. Other callers get 403. The call is  read-only. Members can add or change keys at any time. So request the keys again before each use. If the file  does not exist, the call returns 404. If the file is outside a private room and the encrypted section, the call  returns 415. A visitor of an external link who is not a room member first opens the link with `POST  api/2.0/files/share/{key}/password`. The visitor may be signed in or not. Send the link token in the  `Request-Token` header. The visitor gets one entry with `isLink` true. It holds the public key of the link and,  in `fileKeyEnc`, the file key wrapped for it. The visitor also gets the public keys of the room members, to find  the member who made the wrap. A null `fileKeyEnc` means that no member has wrapped the key for the link yet. For  a file the link does not open, the call returns 403.
   *
   * REST API Reference for getEncryptionAccess Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-access/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getEncryptionAccess(@javax.annotation.Nonnull Integer fileId) throws ApiException {
    return this.getEncryptionAccess(fileId, Collections.emptyMap());
  }


  /**
   * Get file encryption keys
   * Returns the encryption keys that open a file in a private room. The list has the public keys of each member who  has access to the file and has keys. The caller's own entries also have the encrypted private key. The entries  of other members have no private key. The call skips members without keys and members who have access only  through a group. A member without keys cannot open the file. They add keys with `POST api/2.0/privacyroom/keys`,  then someone issues their file key. Requires read access to the file. Other callers get 403. The call is  read-only. Members can add or change keys at any time. So request the keys again before each use. If the file  does not exist, the call returns 404. If the file is outside a private room and the encrypted section, the call  returns 415. A visitor of an external link who is not a room member first opens the link with `POST  api/2.0/files/share/{key}/password`. The visitor may be signed in or not. Send the link token in the  `Request-Token` header. The visitor gets one entry with `isLink` true. It holds the public key of the link and,  in `fileKeyEnc`, the file key wrapped for it. The visitor also gets the public keys of the room members, to find  the member who made the wrap. A null `fileKeyEnc` means that no member has wrapped the key for the link yet. For  a file the link does not open, the call returns 403.
   *
   * REST API Reference for getEncryptionAccess Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-access/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getEncryptionAccess(@javax.annotation.Nonnull Integer fileId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getEncryptionAccess");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/publickeys"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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
   * Get file encryption keys (third-party storage)
   * Returns the encryption keys that open a file in a private room. The list has the public keys of each member who  has access to the file and has keys. The caller's own entries also have the encrypted private key. The entries  of other members have no private key. The call skips members without keys and members who have access only  through a group. A member without keys cannot open the file. They add keys with `POST api/2.0/privacyroom/keys`,  then someone issues their file key. Requires read access to the file. Other callers get 403. The call is  read-only. Members can add or change keys at any time. So request the keys again before each use. If the file  does not exist, the call returns 404. If the file is outside a private room and the encrypted section, the call  returns 415. A visitor of an external link who is not a room member first opens the link with `POST  api/2.0/files/share/{key}/password`. The visitor may be signed in or not. Send the link token in the  `Request-Token` header. The visitor gets one entry with `isLink` true. It holds the public key of the link and,  in `fileKeyEnc`, the file key wrapped for it. The visitor also gets the public keys of the room members, to find  the member who made the wrap. A null `fileKeyEnc` means that no member has wrapped the key for the link yet. For  a file the link does not open, the call returns 403.
   *
   * REST API Reference for getEncryptionAccess Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-access/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getEncryptionAccess(@javax.annotation.Nonnull String fileId) throws ApiException {
    return this.getEncryptionAccess(fileId, Collections.emptyMap());
  }


  /**
   * Get file encryption keys (third-party storage)
   * Returns the encryption keys that open a file in a private room. The list has the public keys of each member who  has access to the file and has keys. The caller's own entries also have the encrypted private key. The entries  of other members have no private key. The call skips members without keys and members who have access only  through a group. A member without keys cannot open the file. They add keys with `POST api/2.0/privacyroom/keys`,  then someone issues their file key. Requires read access to the file. Other callers get 403. The call is  read-only. Members can add or change keys at any time. So request the keys again before each use. If the file  does not exist, the call returns 404. If the file is outside a private room and the encrypted section, the call  returns 415. A visitor of an external link who is not a room member first opens the link with `POST  api/2.0/files/share/{key}/password`. The visitor may be signed in or not. Send the link token in the  `Request-Token` header. The visitor gets one entry with `isLink` true. It holds the public key of the link and,  in `fileKeyEnc`, the file key wrapped for it. The visitor also gets the public keys of the room members, to find  the member who made the wrap. A null `fileKeyEnc` means that no member has wrapped the key for the link yet. For  a file the link does not open, the call returns 403.
   *
   * REST API Reference for getEncryptionAccess Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-encryption-access/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionKeyArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionKeyArrayWrapper getEncryptionAccess(@javax.annotation.Nonnull String fileId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getEncryptionAccess");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/publickeys"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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
   * Resolve an external share link
   * Returns the room or file that an external share link points at, and the link status. Anyone can call it  without signing in. The call changes data, and you can repeat it. For a signed-in caller, the first valid call  adds the entry to their lists. For a visitor, it opens an anonymous session that later requests with  the same token reuse. The call reports a refused link in `status`, not with an HTTP error code. So read  `status` first. The status is invalid for an unknown token, and for a link to an archived or trashed entry. It  is expired for a link past its expiration date. For a protected link, the status asks for a password. To send  it, use `POST api/2.0/files/share/{key}/password`. A signed-in caller who can read the room gets no password  request. If the portal forbids sharing outside it, a public link is denied to an anonymous visitor. A link of an  item in a private room has `isPrivate` true. It asks for a proof until the visitor sends one, with or without a  password. Until then, only room members get its ids and titles.
   *
   * REST API Reference for getExternalShareData Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-external-share-data/
   *
   * @param key The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand. (required)
   * @param fileId A file inside the room the link points at, echoed back in the answer's entity fields so a client can show what  was opened. The value is ignored when the file does not sit under the link's target, and passing it together  with a folder has no effect - the file wins. (optional)
   * @param folderId A folder inside the room the link points at, echoed back in the answer's entity fields. It is ignored when the  folder does not sit under the link's target, and when a file is passed as well. (optional)
   * @return ExternalShareWrapper
   * @throws ApiException if fails to make API call
   */
  public ExternalShareWrapper getExternalShareData(@javax.annotation.Nonnull String key, @javax.annotation.Nullable String fileId, @javax.annotation.Nullable String folderId) throws ApiException {
    return this.getExternalShareData(key, fileId, folderId, Collections.emptyMap());
  }


  /**
   * Resolve an external share link
   * Returns the room or file that an external share link points at, and the link status. Anyone can call it  without signing in. The call changes data, and you can repeat it. For a signed-in caller, the first valid call  adds the entry to their lists. For a visitor, it opens an anonymous session that later requests with  the same token reuse. The call reports a refused link in `status`, not with an HTTP error code. So read  `status` first. The status is invalid for an unknown token, and for a link to an archived or trashed entry. It  is expired for a link past its expiration date. For a protected link, the status asks for a password. To send  it, use `POST api/2.0/files/share/{key}/password`. A signed-in caller who can read the room gets no password  request. If the portal forbids sharing outside it, a public link is denied to an anonymous visitor. A link of an  item in a private room has `isPrivate` true. It asks for a proof until the visitor sends one, with or without a  password. Until then, only room members get its ids and titles.
   *
   * REST API Reference for getExternalShareData Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-external-share-data/
   *
   * @param key The token of the external share link, taken verbatim from the `requestToken` of a link returned by the link  operations of an entry, such as `GET api/2.0/files/rooms/{id}/link`. It is an opaque URL-safe string that  carries the link's own identifier, so it cannot be assembled by hand. (required)
   * @param fileId A file inside the room the link points at, echoed back in the answer's entity fields so a client can show what  was opened. The value is ignored when the file does not sit under the link's target, and passing it together  with a folder has no effect - the file wins. (optional)
   * @param folderId A folder inside the room the link points at, echoed back in the answer's entity fields. It is ignored when the  folder does not sit under the link's target, and when a file is passed as well. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return ExternalShareWrapper
   * @throws ApiException if fails to make API call
   */
  public ExternalShareWrapper getExternalShareData(@javax.annotation.Nonnull String key, @javax.annotation.Nullable String fileId, @javax.annotation.Nullable String folderId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'key' is set
    if (key == null) {
      throw new ApiException(400, "Missing the required parameter 'key' when calling getExternalShareData");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/share/{key}"
      .replaceAll("\\{" + "key" + "\\}", apiClient.escapeString(apiClient.parameterToString(key)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("fileId", fileId));
    localVarQueryParams.addAll(apiClient.parameterToPair("folderId", folderId));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<ExternalShareWrapper> localVarReturnType = new TypeReference<ExternalShareWrapper>() {};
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
   * Get file sharing rights
   * Returns the accounts and groups that have access to a file, with the access level of each. The owner comes  first, and accounts that have not accepted their invitation come last. The list has no external links of the  file. To read them, use `GET api/2.0/files/file/{id}/links`. The list of a PDF form in a form-filling room  ends with the room's external link, if any. Any signed-in user can call it, except a guest. A guest gets 403.  A caller who cannot read the file also gets 403. A caller who can read the file but not change its access  gets an empty list. The total in the response headers still counts the hidden entries. Inside a public room,  read access is enough. The call is read-only. Use `startIndex` and `count` to page through the list. The  response headers carry the total. A `count` out of range returns 400. If the file does not exist, the call  returns 404. To read several entries in one call, use `POST api/2.0/files/share`.
   *
   * REST API Reference for getFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-security-info/
   *
   * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFileSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getFileSecurityInfo(id, count, startIndex, Collections.emptyMap());
  }


  /**
   * Get file sharing rights
   * Returns the accounts and groups that have access to a file, with the access level of each. The owner comes  first, and accounts that have not accepted their invitation come last. The list has no external links of the  file. To read them, use `GET api/2.0/files/file/{id}/links`. The list of a PDF form in a form-filling room  ends with the room's external link, if any. Any signed-in user can call it, except a guest. A guest gets 403.  A caller who cannot read the file also gets 403. A caller who can read the file but not change its access  gets an empty list. The total in the response headers still counts the hidden entries. Inside a public room,  read access is enough. The call is read-only. Use `startIndex` and `count` to page through the list. The  response headers carry the total. A `count` out of range returns 400. If the file does not exist, the call  returns 404. To read several entries in one call, use `POST api/2.0/files/share`.
   *
   * REST API Reference for getFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-security-info/
   *
   * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFileSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getFileSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{id}/share"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Get file sharing rights (third-party storage)
   * Returns the accounts and groups that have access to a file, with the access level of each. The owner comes  first, and accounts that have not accepted their invitation come last. The list has no external links of the  file. To read them, use `GET api/2.0/files/file/{id}/links`. The list of a PDF form in a form-filling room  ends with the room's external link, if any. Any signed-in user can call it, except a guest. A guest gets 403.  A caller who cannot read the file also gets 403. A caller who can read the file but not change its access  gets an empty list. The total in the response headers still counts the hidden entries. Inside a public room,  read access is enough. The call is read-only. Use `startIndex` and `count` to page through the list. The  response headers carry the total. A `count` out of range returns 400. If the file does not exist, the call  returns 404. To read several entries in one call, use `POST api/2.0/files/share`.
   *
   * REST API Reference for getFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-security-info/
   *
   * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFileSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getFileSecurityInfo(id, count, startIndex, Collections.emptyMap());
  }


  /**
   * Get file sharing rights (third-party storage)
   * Returns the accounts and groups that have access to a file, with the access level of each. The owner comes  first, and accounts that have not accepted their invitation come last. The list has no external links of the  file. To read them, use `GET api/2.0/files/file/{id}/links`. The list of a PDF form in a form-filling room  ends with the room's external link, if any. Any signed-in user can call it, except a guest. A guest gets 403.  A caller who cannot read the file also gets 403. A caller who can read the file but not change its access  gets an empty list. The total in the response headers still counts the hidden entries. Inside a public room,  read access is enough. The call is read-only. Use `startIndex` and `count` to page through the list. The  response headers carry the total. A `count` out of range returns 400. If the file does not exist, the call  returns 404. To read several entries in one call, use `POST api/2.0/files/share`.
   *
   * REST API Reference for getFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-security-info/
   *
   * @param id The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param count How many entries at most to answer with, in the operations of this file that return a list; an operation that  answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFileSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getFileSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{id}/share"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Get folder sharing rights
   * Returns the accounts and groups that have access to a folder or room, with the access level of each. The  owner comes first, and accounts that have not accepted their invitation come last. The list has no external  links. To read them, use `GET api/2.0/files/folder/{id}/links`. Any signed-in user can call it, except a  guest. A guest gets 403. A caller who cannot read the folder also gets 403. For a room or a folder in a public  room, read access is enough. Any other folder requires the right to change its access. A caller who can only  read such a folder gets an empty list. The total in the response headers still counts the hidden entries.  The call is read-only. Use `startIndex` and `count` to page through the list. The response headers carry the  total. A `count` out of range returns 400. If the folder does not exist, the call returns 404. For a room, use  `GET api/2.0/files/rooms/{id}/share`, which also filters by kind and name.
   *
   * REST API Reference for getFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-security-info/
   *
   * @param id The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param count How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFolderSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getFolderSecurityInfo(id, count, startIndex, Collections.emptyMap());
  }


  /**
   * Get folder sharing rights
   * Returns the accounts and groups that have access to a folder or room, with the access level of each. The  owner comes first, and accounts that have not accepted their invitation come last. The list has no external  links. To read them, use `GET api/2.0/files/folder/{id}/links`. Any signed-in user can call it, except a  guest. A guest gets 403. A caller who cannot read the folder also gets 403. For a room or a folder in a public  room, read access is enough. Any other folder requires the right to change its access. A caller who can only  read such a folder gets an empty list. The total in the response headers still counts the hidden entries.  The call is read-only. Use `startIndex` and `count` to page through the list. The response headers carry the  total. A `count` out of range returns 400. If the folder does not exist, the call returns 404. For a room, use  `GET api/2.0/files/rooms/{id}/share`, which also filters by kind and name.
   *
   * REST API Reference for getFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-security-info/
   *
   * @param id The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param count How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFolderSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getFolderSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/folder/{id}/share"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Get folder sharing rights (third-party storage)
   * Returns the accounts and groups that have access to a folder or room, with the access level of each. The  owner comes first, and accounts that have not accepted their invitation come last. The list has no external  links. To read them, use `GET api/2.0/files/folder/{id}/links`. Any signed-in user can call it, except a  guest. A guest gets 403. A caller who cannot read the folder also gets 403. For a room or a folder in a public  room, read access is enough. Any other folder requires the right to change its access. A caller who can only  read such a folder gets an empty list. The total in the response headers still counts the hidden entries.  The call is read-only. Use `startIndex` and `count` to page through the list. The response headers carry the  total. A `count` out of range returns 400. If the folder does not exist, the call returns 404. For a room, use  `GET api/2.0/files/rooms/{id}/share`, which also filters by kind and name.
   *
   * REST API Reference for getFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-security-info/
   *
   * @param id The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param count How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFolderSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getFolderSecurityInfo(id, count, startIndex, Collections.emptyMap());
  }


  /**
   * Get folder sharing rights (third-party storage)
   * Returns the accounts and groups that have access to a folder or room, with the access level of each. The  owner comes first, and accounts that have not accepted their invitation come last. The list has no external  links. To read them, use `GET api/2.0/files/folder/{id}/links`. Any signed-in user can call it, except a  guest. A guest gets 403. A caller who cannot read the folder also gets 403. For a room or a folder in a public  room, read access is enough. Any other folder requires the right to change its access. A caller who can only  read such a folder gets an empty list. The total in the response headers still counts the hidden entries.  The call is read-only. Use `startIndex` and `count` to page through the list. The response headers carry the  total. A `count` out of range returns 400. If the folder does not exist, the call returns 404. For a room, use  `GET api/2.0/files/rooms/{id}/share`, which also filters by kind and name.
   *
   * REST API Reference for getFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-security-info/
   *
   * @param id The folder or room the operation addresses. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param count How many entries at most to answer with, in the operations of this folder that return a list; an operation  that answers with a single object is not affected by it. (optional)
   * @param startIndex How many entries of such a list to skip before answering, used together with `count` to walk through it page  by page. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getFolderSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getFolderSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/folder/{id}/share"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Get file access of group members
   * Returns the members of a group with their access to a file that the group has access to. Any signed-in user can  call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the file, or an unknown file. It also  returns an empty list if the caller cannot read the file. It also returns an empty list to a caller who cannot  change the access of the file. In these cases the total is 0. So an empty list does not mean that the group has no  members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFileSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-file-security/
   *
   * @param fileId The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFileSecurity(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getGroupsMembersWithFileSecurity(fileId, groupId, count, startIndex, filterValue, Collections.emptyMap());
  }


  /**
   * Get file access of group members
   * Returns the members of a group with their access to a file that the group has access to. Any signed-in user can  call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the file, or an unknown file. It also  returns an empty list if the caller cannot read the file. It also returns an empty list to a caller who cannot  change the access of the file. In these cases the total is 0. So an empty list does not mean that the group has no  members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFileSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-file-security/
   *
   * @param fileId The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFileSecurity(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getGroupsMembersWithFileSecurity");
    }
    
    // verify the required parameter 'groupId' is set
    if (groupId == null) {
      throw new ApiException(400, "Missing the required parameter 'groupId' when calling getGroupsMembersWithFileSecurity");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/group/{groupId}/share"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)))
      .replaceAll("\\{" + "groupId" + "\\}", apiClient.escapeString(apiClient.parameterToString(groupId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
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

    TypeReference<GroupMemberSecurityArrayWrapper> localVarReturnType = new TypeReference<GroupMemberSecurityArrayWrapper>() {};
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
   * Get file access of group members (third-party storage)
   * Returns the members of a group with their access to a file that the group has access to. Any signed-in user can  call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the file, or an unknown file. It also  returns an empty list if the caller cannot read the file. It also returns an empty list to a caller who cannot  change the access of the file. In these cases the total is 0. So an empty list does not mean that the group has no  members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFileSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-file-security/
   *
   * @param fileId The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFileSecurity(@javax.annotation.Nonnull String fileId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getGroupsMembersWithFileSecurity(fileId, groupId, count, startIndex, filterValue, Collections.emptyMap());
  }


  /**
   * Get file access of group members (third-party storage)
   * Returns the members of a group with their access to a file that the group has access to. Any signed-in user can  call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the file, or an unknown file. It also  returns an empty list if the caller cannot read the file. It also returns an empty list to a caller who cannot  change the access of the file. In these cases the total is 0. So an empty list does not mean that the group has no  members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFileSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-file-security/
   *
   * @param fileId The file whose access is being read. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/file/{id}/share` that stand  for a group; a group that holds no rights on this file is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFileSecurity(@javax.annotation.Nonnull String fileId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getGroupsMembersWithFileSecurity");
    }
    
    // verify the required parameter 'groupId' is set
    if (groupId == null) {
      throw new ApiException(400, "Missing the required parameter 'groupId' when calling getGroupsMembersWithFileSecurity");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/group/{groupId}/share"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)))
      .replaceAll("\\{" + "groupId" + "\\}", apiClient.escapeString(apiClient.parameterToString(groupId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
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

    TypeReference<GroupMemberSecurityArrayWrapper> localVarReturnType = new TypeReference<GroupMemberSecurityArrayWrapper>() {};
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
   * Get folder access of group members
   * Returns the members of a group with their access to a folder or room that the group has access to. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the folder, or an unknown folder. It  also returns an empty list if the caller cannot read the folder. If the folder is not a room, a caller who cannot  change its access also gets an empty list. In these cases the total is 0. So an empty list does not mean that the  group has no members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFolderSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-folder-security/
   *
   * @param folderId The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFolderSecurity(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getGroupsMembersWithFolderSecurity(folderId, groupId, count, startIndex, filterValue, Collections.emptyMap());
  }


  /**
   * Get folder access of group members
   * Returns the members of a group with their access to a folder or room that the group has access to. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the folder, or an unknown folder. It  also returns an empty list if the caller cannot read the folder. If the folder is not a room, a caller who cannot  change its access also gets an empty list. In these cases the total is 0. So an empty list does not mean that the  group has no members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFolderSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-folder-security/
   *
   * @param folderId The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFolderSecurity(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling getGroupsMembersWithFolderSecurity");
    }
    
    // verify the required parameter 'groupId' is set
    if (groupId == null) {
      throw new ApiException(400, "Missing the required parameter 'groupId' when calling getGroupsMembersWithFolderSecurity");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/folder/{folderId}/group/{groupId}/share"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)))
      .replaceAll("\\{" + "groupId" + "\\}", apiClient.escapeString(apiClient.parameterToString(groupId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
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

    TypeReference<GroupMemberSecurityArrayWrapper> localVarReturnType = new TypeReference<GroupMemberSecurityArrayWrapper>() {};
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
   * Get folder access of group members (third-party storage)
   * Returns the members of a group with their access to a folder or room that the group has access to. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the folder, or an unknown folder. It  also returns an empty list if the caller cannot read the folder. If the folder is not a room, a caller who cannot  change its access also gets an empty list. In these cases the total is 0. So an empty list does not mean that the  group has no members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFolderSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-folder-security/
   *
   * @param folderId The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFolderSecurity(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getGroupsMembersWithFolderSecurity(folderId, groupId, count, startIndex, filterValue, Collections.emptyMap());
  }


  /**
   * Get folder access of group members (third-party storage)
   * Returns the members of a group with their access to a folder or room that the group has access to. Any signed-in  user can call it, except a guest. A guest gets 403. The call is read-only. It sorts the members by first name. Use  `startIndex` and `count` to page through the list. The response headers carry the total. A `count` out of range  returns 400. The call returns an empty list for a group without access to the folder, or an unknown folder. It  also returns an empty list if the caller cannot read the folder. If the folder is not a room, a caller who cannot  change its access also gets an empty list. In these cases the total is 0. So an empty list does not mean that the  group has no members. A user gets no contacts, phone, location, or notes of the other members.
   *
   * REST API Reference for getGroupsMembersWithFolderSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-groups-members-with-folder-security/
   *
   * @param folderId The folder or room whose access is being read. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param groupId The group whose members are listed. Take it from the entries of `GET api/2.0/files/folder/{id}/share` that  stand for a group; a group that holds no rights on this folder is answered with an empty list. (required)
   * @param count How many members at most to answer with. (optional)
   * @param startIndex How many members to skip before answering, used together with `count` to page through a large group. (optional)
   * @param filterValue Keeps only the members whose first name, last name or email contains this value. The value is matched in lower  case, so an uppercase one finds nothing. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return GroupMemberSecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public GroupMemberSecurityArrayWrapper getGroupsMembersWithFolderSecurity(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UUID groupId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling getGroupsMembersWithFolderSecurity");
    }
    
    // verify the required parameter 'groupId' is set
    if (groupId == null) {
      throw new ApiException(400, "Missing the required parameter 'groupId' when calling getGroupsMembersWithFolderSecurity");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/folder/{folderId}/group/{groupId}/share"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)))
      .replaceAll("\\{" + "groupId" + "\\}", apiClient.escapeString(apiClient.parameterToString(groupId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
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

    TypeReference<GroupMemberSecurityArrayWrapper> localVarReturnType = new TypeReference<GroupMemberSecurityArrayWrapper>() {};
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
   * Get sharing rights in batch
   * Returns who has access to the listed files and folders, merged into one list. Each account or group appears  once. To read the rights of one entry, use `GET api/2.0/files/file/{id}/share` or  `GET api/2.0/files/rooms/{id}/share`. Requires read access to every listed entry. If the caller cannot read  one entry, the whole call returns 403. So filter the list first. The call is read-only. It skips IDs that  match nothing. An empty list gives an empty answer. The caller's own record comes first, then the owner's  record, then the rest by display name. If a subject has different rights on the entries, or none on some, its  access is `Varies`. To see the difference, read the entries one by one. It shows external links only to a  caller who may read them. If a number in `folderIds` or `fileIds` is not a 32-bit integer, the call returns 400.
   *
   * REST API Reference for getSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-security-info/
   *
   * @param baseBatchRequestDto  (optional)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getSecurityInfo(@javax.annotation.Nullable BaseBatchRequestDto baseBatchRequestDto) throws ApiException {
    return this.getSecurityInfo(baseBatchRequestDto, Collections.emptyMap());
  }


  /**
   * Get sharing rights in batch
   * Returns who has access to the listed files and folders, merged into one list. Each account or group appears  once. To read the rights of one entry, use `GET api/2.0/files/file/{id}/share` or  `GET api/2.0/files/rooms/{id}/share`. Requires read access to every listed entry. If the caller cannot read  one entry, the whole call returns 403. So filter the list first. The call is read-only. It skips IDs that  match nothing. An empty list gives an empty answer. The caller's own record comes first, then the owner's  record, then the rest by display name. If a subject has different rights on the entries, or none on some, its  access is `Varies`. To see the difference, read the entries one by one. It shows external links only to a  caller who may read them. If a number in `folderIds` or `fileIds` is not a 32-bit integer, the call returns 400.
   *
   * REST API Reference for getSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-security-info/
   *
   * @param baseBatchRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper getSecurityInfo(@javax.annotation.Nullable BaseBatchRequestDto baseBatchRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = baseBatchRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/share";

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

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Get users to mention in a file
   * Returns the portal members who can read the file, for mentions in the editor. The list has the readers of the  file, the portal owner, the DocSpace admins, and the file author. It excludes the caller, external links, and  deactivated accounts. The list is sorted by display name. A guest gets only the file owner. Requires read  access to the file. Other callers get 403. The call is read-only. A caller who opened the file through an  external link without an account gets an empty response. If the file does not exist, the call returns 404. To  get the users for document protection, use `GET api/2.0/files/file/{fileId}/protectusers`.
   *
   * REST API Reference for getSharedUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-shared-users/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @return MentionArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MentionArrayWrapper getSharedUsers(@javax.annotation.Nonnull Integer fileId) throws ApiException {
    return this.getSharedUsers(fileId, Collections.emptyMap());
  }


  /**
   * Get users to mention in a file
   * Returns the portal members who can read the file, for mentions in the editor. The list has the readers of the  file, the portal owner, the DocSpace admins, and the file author. It excludes the caller, external links, and  deactivated accounts. The list is sorted by display name. A guest gets only the file owner. Requires read  access to the file. Other callers get 403. The call is read-only. A caller who opened the file through an  external link without an account gets an empty response. If the file does not exist, the call returns 404. To  get the users for document protection, use `GET api/2.0/files/file/{fileId}/protectusers`.
   *
   * REST API Reference for getSharedUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-shared-users/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MentionArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MentionArrayWrapper getSharedUsers(@javax.annotation.Nonnull Integer fileId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getSharedUsers");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/sharedusers"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<MentionArrayWrapper> localVarReturnType = new TypeReference<MentionArrayWrapper>() {};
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
   * Get users to mention in a file (third-party storage)
   * Returns the portal members who can read the file, for mentions in the editor. The list has the readers of the  file, the portal owner, the DocSpace admins, and the file author. It excludes the caller, external links, and  deactivated accounts. The list is sorted by display name. A guest gets only the file owner. Requires read  access to the file. Other callers get 403. The call is read-only. A caller who opened the file through an  external link without an account gets an empty response. If the file does not exist, the call returns 404. To  get the users for document protection, use `GET api/2.0/files/file/{fileId}/protectusers`.
   *
   * REST API Reference for getSharedUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-shared-users/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @return MentionArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MentionArrayWrapper getSharedUsers(@javax.annotation.Nonnull String fileId) throws ApiException {
    return this.getSharedUsers(fileId, Collections.emptyMap());
  }


  /**
   * Get users to mention in a file (third-party storage)
   * Returns the portal members who can read the file, for mentions in the editor. The list has the readers of the  file, the portal owner, the DocSpace admins, and the file author. It excludes the caller, external links, and  deactivated accounts. The list is sorted by display name. A guest gets only the file owner. Requires read  access to the file. Other callers get 403. The call is read-only. A caller who opened the file through an  external link without an account gets an empty response. If the file does not exist, the call returns 404. To  get the users for document protection, use `GET api/2.0/files/file/{fileId}/protectusers`.
   *
   * REST API Reference for getSharedUsers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-shared-users/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MentionArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MentionArrayWrapper getSharedUsers(@javax.annotation.Nonnull String fileId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getSharedUsers");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/sharedusers"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<MentionArrayWrapper> localVarReturnType = new TypeReference<MentionArrayWrapper>() {};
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
   * Remove sharing rights in batch
   * Deletes all sharing rights on the listed files and folders, or removes them from the caller's own list. The  owner's record and external links stay. To delete external links, use the link operations of the entry.  Requires read access to each entry. Other callers get 403. Only a caller who may manage access, or a DocSpace  admin outside a private room, deletes the rights. Any other caller only removes the entry from their own list.  For a room member, this means leaving the room. On an AI project, every member the call removes also loses the  chat threads they created there. The call changes data, and you can repeat it. It stops at the  first entry it may not change, and earlier entries stay changed. In both modes, it clears the caller's  favorite, recent, and new marks on the entry. In a private room, every account  that loses access also loses its file keys. The call always returns `true` and skips IDs that match nothing.  To check the result, use `POST api/2.0/files/share`. To delete the rights of one account, use  `PUT api/2.0/files/share` with the access `None`. If a number in `folderIds` or `fileIds` is not a 32-bit  integer, the call returns 400.
   *
   * REST API Reference for removeSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-security-info/
   *
   * @param baseBatchRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper removeSecurityInfo(@javax.annotation.Nullable BaseBatchRequestDto baseBatchRequestDto) throws ApiException {
    return this.removeSecurityInfo(baseBatchRequestDto, Collections.emptyMap());
  }


  /**
   * Remove sharing rights in batch
   * Deletes all sharing rights on the listed files and folders, or removes them from the caller's own list. The  owner's record and external links stay. To delete external links, use the link operations of the entry.  Requires read access to each entry. Other callers get 403. Only a caller who may manage access, or a DocSpace  admin outside a private room, deletes the rights. Any other caller only removes the entry from their own list.  For a room member, this means leaving the room. On an AI project, every member the call removes also loses the  chat threads they created there. The call changes data, and you can repeat it. It stops at the  first entry it may not change, and earlier entries stay changed. In both modes, it clears the caller's  favorite, recent, and new marks on the entry. In a private room, every account  that loses access also loses its file keys. The call always returns `true` and skips IDs that match nothing.  To check the result, use `POST api/2.0/files/share`. To delete the rights of one account, use  `PUT api/2.0/files/share` with the access `None`. If a number in `folderIds` or `fileIds` is not a 32-bit  integer, the call returns 400.
   *
   * REST API Reference for removeSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove-security-info/
   *
   * @param baseBatchRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper removeSecurityInfo(@javax.annotation.Nullable BaseBatchRequestDto baseBatchRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = baseBatchRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/share";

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

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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
   * Notify mentioned users
   * Sends an email to the accounts mentioned in a file, with a link to the file. The call skips addresses that  belong to no account. Requires the right to comment on the file. Other callers get 403. The call queues emails.  Do not repeat it. Each call sends the emails again. It returns one entry per mentioned account, with the  access of that account to the file. An account without access is in the list too. To give access, use  `PUT api/2.0/files/file/{id}/share`. If sending fails, the call still returns 200. The call is rate-limited.  The call returns 400 if `emails` is missing or `message` is too long. If the file does not exist, the call  returns 404.
   *
   * REST API Reference for sendEditorNotify Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-editor-notify/
   *
   * @param fileId The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param mentionMessageRequest The notification to send. (optional)
   * @return AceShortArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AceShortArrayWrapper sendEditorNotify(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nullable MentionMessageRequest mentionMessageRequest) throws ApiException {
    return this.sendEditorNotify(fileId, mentionMessageRequest, Collections.emptyMap());
  }


  /**
   * Notify mentioned users
   * Sends an email to the accounts mentioned in a file, with a link to the file. The call skips addresses that  belong to no account. Requires the right to comment on the file. Other callers get 403. The call queues emails.  Do not repeat it. Each call sends the emails again. It returns one entry per mentioned account, with the  access of that account to the file. An account without access is in the list too. To give access, use  `PUT api/2.0/files/file/{id}/share`. If sending fails, the call still returns 200. The call is rate-limited.  The call returns 400 if `emails` is missing or `message` is too long. If the file does not exist, the call  returns 404.
   *
   * REST API Reference for sendEditorNotify Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-editor-notify/
   *
   * @param fileId The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param mentionMessageRequest The notification to send. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AceShortArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AceShortArrayWrapper sendEditorNotify(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nullable MentionMessageRequest mentionMessageRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = mentionMessageRequest;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling sendEditorNotify");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/sendeditornotify"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<AceShortArrayWrapper> localVarReturnType = new TypeReference<AceShortArrayWrapper>() {};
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
   * Notify mentioned users (third-party storage)
   * Sends an email to the accounts mentioned in a file, with a link to the file. The call skips addresses that  belong to no account. Requires the right to comment on the file. Other callers get 403. The call queues emails.  Do not repeat it. Each call sends the emails again. It returns one entry per mentioned account, with the  access of that account to the file. An account without access is in the list too. To give access, use  `PUT api/2.0/files/file/{id}/share`. If sending fails, the call still returns 200. The call is rate-limited.  The call returns 400 if `emails` is missing or `message` is too long. If the file does not exist, the call  returns 404.
   *
   * REST API Reference for sendEditorNotify Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-editor-notify/
   *
   * @param fileId The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param mentionMessageRequest The notification to send. (optional)
   * @return AceShortArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AceShortArrayWrapper sendEditorNotify(@javax.annotation.Nonnull String fileId, @javax.annotation.Nullable MentionMessageRequest mentionMessageRequest) throws ApiException {
    return this.sendEditorNotify(fileId, mentionMessageRequest, Collections.emptyMap());
  }


  /**
   * Notify mentioned users (third-party storage)
   * Sends an email to the accounts mentioned in a file, with a link to the file. The call skips addresses that  belong to no account. Requires the right to comment on the file. Other callers get 403. The call queues emails.  Do not repeat it. Each call sends the emails again. It returns one entry per mentioned account, with the  access of that account to the file. An account without access is in the list too. To give access, use  `PUT api/2.0/files/file/{id}/share`. If sending fails, the call still returns 200. The call is rate-limited.  The call returns 400 if `emails` is missing or `message` is too long. If the file does not exist, the call  returns 404.
   *
   * REST API Reference for sendEditorNotify Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-editor-notify/
   *
   * @param fileId The file the mention was made in. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param mentionMessageRequest The notification to send. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AceShortArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AceShortArrayWrapper sendEditorNotify(@javax.annotation.Nonnull String fileId, @javax.annotation.Nullable MentionMessageRequest mentionMessageRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = mentionMessageRequest;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling sendEditorNotify");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{fileId}/sendeditornotify"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<AceShortArrayWrapper> localVarReturnType = new TypeReference<AceShortArrayWrapper>() {};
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
   * Share a file
   * Changes the access of accounts and groups to a file. The access `None` deletes the rights. Requires the right to  manage access to the file. Other callers get 403. The call changes data, and you can repeat it with the same  body. It skips subjects the caller may not share with. It also skips deactivated accounts, deleted groups, and  files outside My documents and rooms. If `notify` is true, the portal emails the accounts about the change. An  account that got an email about the same access to this file recently gets no new one. A new `sharingMessage`  does not change this. The call returns the new rights of the listed subjects. A repeat skips subjects that  already have the listed access, so it sends no email. A repeated `None` changes nothing but returns the rights  of the other listed subjects. An empty `share` or an unknown file changes nothing and returns an empty list. To  change several entries in one call, use `PUT api/2.0/files/share`. The call returns 400 for an invalid or too  long `email`, too many email invitations, or a too long `sharingMessage`. It also returns 403 if a subject  cannot get the access.
   *
   * REST API Reference for setFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-security-info/
   *
   * @param id The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the file, and whether to announce them by mail. (required)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFileSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto) throws ApiException {
    return this.setFileSecurityInfo(id, securityInfoSimpleRequestDto, Collections.emptyMap());
  }


  /**
   * Share a file
   * Changes the access of accounts and groups to a file. The access `None` deletes the rights. Requires the right to  manage access to the file. Other callers get 403. The call changes data, and you can repeat it with the same  body. It skips subjects the caller may not share with. It also skips deactivated accounts, deleted groups, and  files outside My documents and rooms. If `notify` is true, the portal emails the accounts about the change. An  account that got an email about the same access to this file recently gets no new one. A new `sharingMessage`  does not change this. The call returns the new rights of the listed subjects. A repeat skips subjects that  already have the listed access, so it sends no email. A repeated `None` changes nothing but returns the rights  of the other listed subjects. An empty `share` or an unknown file changes nothing and returns an empty list. To  change several entries in one call, use `PUT api/2.0/files/share`. The call returns 400 for an invalid or too  long `email`, too many email invitations, or a too long `sharingMessage`. It also returns 403 if a subject  cannot get the access.
   *
   * REST API Reference for setFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-security-info/
   *
   * @param id The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the file, and whether to announce them by mail. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFileSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = securityInfoSimpleRequestDto;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setFileSecurityInfo");
    }
    
    // verify the required parameter 'securityInfoSimpleRequestDto' is set
    if (securityInfoSimpleRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'securityInfoSimpleRequestDto' when calling setFileSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{id}/share"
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

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Share a file (third-party storage)
   * Changes the access of accounts and groups to a file. The access `None` deletes the rights. Requires the right to  manage access to the file. Other callers get 403. The call changes data, and you can repeat it with the same  body. It skips subjects the caller may not share with. It also skips deactivated accounts, deleted groups, and  files outside My documents and rooms. If `notify` is true, the portal emails the accounts about the change. An  account that got an email about the same access to this file recently gets no new one. A new `sharingMessage`  does not change this. The call returns the new rights of the listed subjects. A repeat skips subjects that  already have the listed access, so it sends no email. A repeated `None` changes nothing but returns the rights  of the other listed subjects. An empty `share` or an unknown file changes nothing and returns an empty list. To  change several entries in one call, use `PUT api/2.0/files/share`. The call returns 400 for an invalid or too  long `email`, too many email invitations, or a too long `sharingMessage`. It also returns 403 if a subject  cannot get the access.
   *
   * REST API Reference for setFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-security-info/
   *
   * @param id The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the file, and whether to announce them by mail. (required)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFileSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto) throws ApiException {
    return this.setFileSecurityInfo(id, securityInfoSimpleRequestDto, Collections.emptyMap());
  }


  /**
   * Share a file (third-party storage)
   * Changes the access of accounts and groups to a file. The access `None` deletes the rights. Requires the right to  manage access to the file. Other callers get 403. The call changes data, and you can repeat it with the same  body. It skips subjects the caller may not share with. It also skips deactivated accounts, deleted groups, and  files outside My documents and rooms. If `notify` is true, the portal emails the accounts about the change. An  account that got an email about the same access to this file recently gets no new one. A new `sharingMessage`  does not change this. The call returns the new rights of the listed subjects. A repeat skips subjects that  already have the listed access, so it sends no email. A repeated `None` changes nothing but returns the rights  of the other listed subjects. An empty `share` or an unknown file changes nothing and returns an empty list. To  change several entries in one call, use `PUT api/2.0/files/share`. The call returns 400 for an invalid or too  long `email`, too many email invitations, or a too long `sharingMessage`. It also returns 403 if a subject  cannot get the access.
   *
   * REST API Reference for setFileSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-security-info/
   *
   * @param id The file whose sharing is being changed. A file stored on the portal is numbered, while a file in a connected  third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the file, and whether to announce them by mail. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFileSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = securityInfoSimpleRequestDto;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setFileSecurityInfo");
    }
    
    // verify the required parameter 'securityInfoSimpleRequestDto' is set
    if (securityInfoSimpleRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'securityInfoSimpleRequestDto' when calling setFileSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/file/{id}/share"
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

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Share a folder
   * Changes the access of accounts and groups to a folder. The access `None` deletes the rights. Requires the right  to manage access to the folder. Other callers get 403. The call changes data, and you can repeat it with the  same body. It skips subjects the caller may not share with. It also skips deactivated accounts and deleted  groups. If `notify` is true, the portal emails the accounts about the change. An account that got an email about  the same access to this folder recently gets no new one. A new `sharingMessage` does not change this. The call  returns the new rights of the listed subjects. A repeat skips subjects that already have the listed access, so  it sends no email. A repeated `None` changes nothing but returns the rights of the other listed subjects. In a  room, a repeated `None` for an account emails a room invitation if `notify` is true. An empty `share` or an  unknown folder changes nothing and returns an empty list. For a room, use `PUT api/2.0/files/rooms/{id}/share`,  which also invites people by email. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 403 if a subject cannot get the access. In a  private room, a new member without encryption keys or a group also returns 403. Removing a group works.
   *
   * REST API Reference for setFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-security-info/
   *
   * @param id The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the folder, and whether to announce them by mail. (required)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFolderSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto) throws ApiException {
    return this.setFolderSecurityInfo(id, securityInfoSimpleRequestDto, Collections.emptyMap());
  }


  /**
   * Share a folder
   * Changes the access of accounts and groups to a folder. The access `None` deletes the rights. Requires the right  to manage access to the folder. Other callers get 403. The call changes data, and you can repeat it with the  same body. It skips subjects the caller may not share with. It also skips deactivated accounts and deleted  groups. If `notify` is true, the portal emails the accounts about the change. An account that got an email about  the same access to this folder recently gets no new one. A new `sharingMessage` does not change this. The call  returns the new rights of the listed subjects. A repeat skips subjects that already have the listed access, so  it sends no email. A repeated `None` changes nothing but returns the rights of the other listed subjects. In a  room, a repeated `None` for an account emails a room invitation if `notify` is true. An empty `share` or an  unknown folder changes nothing and returns an empty list. For a room, use `PUT api/2.0/files/rooms/{id}/share`,  which also invites people by email. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 403 if a subject cannot get the access. In a  private room, a new member without encryption keys or a group also returns 403. Removing a group works.
   *
   * REST API Reference for setFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-security-info/
   *
   * @param id The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the folder, and whether to announce them by mail. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFolderSecurityInfo(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = securityInfoSimpleRequestDto;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setFolderSecurityInfo");
    }
    
    // verify the required parameter 'securityInfoSimpleRequestDto' is set
    if (securityInfoSimpleRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'securityInfoSimpleRequestDto' when calling setFolderSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/folder/{id}/share"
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

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Share a folder (third-party storage)
   * Changes the access of accounts and groups to a folder. The access `None` deletes the rights. Requires the right  to manage access to the folder. Other callers get 403. The call changes data, and you can repeat it with the  same body. It skips subjects the caller may not share with. It also skips deactivated accounts and deleted  groups. If `notify` is true, the portal emails the accounts about the change. An account that got an email about  the same access to this folder recently gets no new one. A new `sharingMessage` does not change this. The call  returns the new rights of the listed subjects. A repeat skips subjects that already have the listed access, so  it sends no email. A repeated `None` changes nothing but returns the rights of the other listed subjects. In a  room, a repeated `None` for an account emails a room invitation if `notify` is true. An empty `share` or an  unknown folder changes nothing and returns an empty list. For a room, use `PUT api/2.0/files/rooms/{id}/share`,  which also invites people by email. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 403 if a subject cannot get the access. In a  private room, a new member without encryption keys or a group also returns 403. Removing a group works.
   *
   * REST API Reference for setFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-security-info/
   *
   * @param id The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the folder, and whether to announce them by mail. (required)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFolderSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto) throws ApiException {
    return this.setFolderSecurityInfo(id, securityInfoSimpleRequestDto, Collections.emptyMap());
  }


  /**
   * Share a folder (third-party storage)
   * Changes the access of accounts and groups to a folder. The access `None` deletes the rights. Requires the right  to manage access to the folder. Other callers get 403. The call changes data, and you can repeat it with the  same body. It skips subjects the caller may not share with. It also skips deactivated accounts and deleted  groups. If `notify` is true, the portal emails the accounts about the change. An account that got an email about  the same access to this folder recently gets no new one. A new `sharingMessage` does not change this. The call  returns the new rights of the listed subjects. A repeat skips subjects that already have the listed access, so  it sends no email. A repeated `None` changes nothing but returns the rights of the other listed subjects. In a  room, a repeated `None` for an account emails a room invitation if `notify` is true. An empty `share` or an  unknown folder changes nothing and returns an empty list. For a room, use `PUT api/2.0/files/rooms/{id}/share`,  which also invites people by email. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 403 if a subject cannot get the access. In a  private room, a new member without encryption keys or a group also returns 403. Removing a group works.
   *
   * REST API Reference for setFolderSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-security-info/
   *
   * @param id The folder whose sharing is being changed. A folder stored on the portal is numbered, while a folder in a  connected third-party account is named by an opaque string. (required)
   * @param securityInfoSimpleRequestDto The rights to apply to the folder, and whether to announce them by mail. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setFolderSecurityInfo(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull SecurityInfoSimpleRequestDto securityInfoSimpleRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = securityInfoSimpleRequestDto;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setFolderSecurityInfo");
    }
    
    // verify the required parameter 'securityInfoSimpleRequestDto' is set
    if (securityInfoSimpleRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'securityInfoSimpleRequestDto' when calling setFolderSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/folder/{id}/share"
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

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
   * Set sharing rights in batch
   * Changes the access of accounts and groups to the listed files and folders. The access `None` deletes the rights.  Requires the right to manage access to each entry. Other callers get 403. The call changes data, one entry at a  time. You can repeat it with the same body. It stops at the first entry it may not change. Earlier entries stay  changed. It skips subjects the caller may not share with, such as another user's guest. It also skips  deactivated accounts, deleted groups, and files outside My documents and rooms. If `notify` is true, the portal  emails the accounts about the change. It returns the new rights of these subjects on each changed entry. A  skipped subject or entry is not in the answer. An empty `share` changes nothing and returns an empty list. A  repeat skips subjects that already have the listed access, so it sends no email. A repeated `None` changes  nothing but returns the rights of the other listed subjects on that entry. In a listed room, a repeated `None`  for an account emails a room invitation if `notify` is true. For one room, use  `PUT api/2.0/files/rooms/{id}/share`. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 400 for a numeric id that is not a 32-bit integer.  It returns 403 if a subject cannot get the access. In a private room, a new member without encryption keys or a  group also returns 403. Removing a group works.
   *
   * REST API Reference for setSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-security-info/
   *
   * @param securityInfoRequestDto  (optional)
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setSecurityInfo(@javax.annotation.Nullable SecurityInfoRequestDto securityInfoRequestDto) throws ApiException {
    return this.setSecurityInfo(securityInfoRequestDto, Collections.emptyMap());
  }


  /**
   * Set sharing rights in batch
   * Changes the access of accounts and groups to the listed files and folders. The access `None` deletes the rights.  Requires the right to manage access to each entry. Other callers get 403. The call changes data, one entry at a  time. You can repeat it with the same body. It stops at the first entry it may not change. Earlier entries stay  changed. It skips subjects the caller may not share with, such as another user's guest. It also skips  deactivated accounts, deleted groups, and files outside My documents and rooms. If `notify` is true, the portal  emails the accounts about the change. It returns the new rights of these subjects on each changed entry. A  skipped subject or entry is not in the answer. An empty `share` changes nothing and returns an empty list. A  repeat skips subjects that already have the listed access, so it sends no email. A repeated `None` changes  nothing but returns the rights of the other listed subjects on that entry. In a listed room, a repeated `None`  for an account emails a room invitation if `notify` is true. For one room, use  `PUT api/2.0/files/rooms/{id}/share`. The call returns 400 for an invalid or too long `email`, too many email  invitations, or a too long `sharingMessage`. It also returns 400 for a numeric id that is not a 32-bit integer.  It returns 403 if a subject cannot get the access. In a private room, a new member without encryption keys or a  group also returns 403. Removing a group works.
   *
   * REST API Reference for setSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-security-info/
   *
   * @param securityInfoRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileShareArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileShareArrayWrapper setSecurityInfo(@javax.annotation.Nullable SecurityInfoRequestDto securityInfoRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = securityInfoRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/share";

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

    TypeReference<FileShareArrayWrapper> localVarReturnType = new TypeReference<FileShareArrayWrapper>() {};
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
