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

package org.openapitools.client.api.Settings;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.BooleanWrapper;
import org.openapitools.client.model.DoubleNullableWrapper;
import org.openapitools.client.model.EncryptionSettingsWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StorageEncryptionRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class EncryptionApi extends BaseApi {

  public EncryptionApi() {
    super(Configuration.getDefaultApiClient());
  }

  public EncryptionApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get the storage encryption progress
   * Returns the progress of the encryption or decryption run of the installation storage, as a percentage from 0  to 100. To start a run, use `POST api/2.0/settings/encryption/start`. To see its direction, use  `GET api/2.0/settings/encryption/settings`. Any signed-in user can call it. The call is read-only. This is the  call to poll. Repeat it until the value reaches 100. The server keeps the final value for one minute after the  run ends. After that, and when no run exists, the response is empty. So poll at least once a minute. In a custom  build, the call returns -1. The call returns 415 if the installation does not offer encryption or is not  self-hosted.
   *
   * REST API Reference for getStorageEncryptionProgress Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-encryption-progress/
   *
   * @return DoubleNullableWrapper
   * @throws ApiException if fails to make API call
   */
  public DoubleNullableWrapper getStorageEncryptionProgress() throws ApiException {
    return this.getStorageEncryptionProgress(Collections.emptyMap());
  }


  /**
   * Get the storage encryption progress
   * Returns the progress of the encryption or decryption run of the installation storage, as a percentage from 0  to 100. To start a run, use `POST api/2.0/settings/encryption/start`. To see its direction, use  `GET api/2.0/settings/encryption/settings`. Any signed-in user can call it. The call is read-only. This is the  call to poll. Repeat it until the value reaches 100. The server keeps the final value for one minute after the  run ends. After that, and when no run exists, the response is empty. So poll at least once a minute. In a custom  build, the call returns -1. The call returns 415 if the installation does not offer encryption or is not  self-hosted.
   *
   * REST API Reference for getStorageEncryptionProgress Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-encryption-progress/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return DoubleNullableWrapper
   * @throws ApiException if fails to make API call
   */
  public DoubleNullableWrapper getStorageEncryptionProgress(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/encryption/progress";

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

    TypeReference<DoubleNullableWrapper> localVarReturnType = new TypeReference<DoubleNullableWrapper>() {};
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
   * Get the storage encryption settings
   * Returns the encryption state of the installation storage and whether users get an email when a run starts. The  response never includes the encryption password. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get an empty body, not an error. The call also returns an empty  body if the installation is not self-hosted. The same happens if it has no encryption or limits the access  space. It returns an empty body on any other error too. So an empty body does not mean that encryption is off.  The call is read-only. To follow a run, use `GET api/2.0/settings/encryption/progress`. To start one, use  `POST api/2.0/settings/encryption/start`.
   *
   * REST API Reference for getStorageEncryptionSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-encryption-settings/
   *
   * @return EncryptionSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionSettingsWrapper getStorageEncryptionSettings() throws ApiException {
    return this.getStorageEncryptionSettings(Collections.emptyMap());
  }


  /**
   * Get the storage encryption settings
   * Returns the encryption state of the installation storage and whether users get an email when a run starts. The  response never includes the encryption password. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get an empty body, not an error. The call also returns an empty  body if the installation is not self-hosted. The same happens if it has no encryption or limits the access  space. It returns an empty body on any other error too. So an empty body does not mean that encryption is off.  The call is read-only. To follow a run, use `GET api/2.0/settings/encryption/progress`. To start one, use  `POST api/2.0/settings/encryption/start`.
   *
   * REST API Reference for getStorageEncryptionSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-storage-encryption-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return EncryptionSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EncryptionSettingsWrapper getStorageEncryptionSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/encryption/settings";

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

    TypeReference<EncryptionSettingsWrapper> localVarReturnType = new TypeReference<EncryptionSettingsWrapper>() {};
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
   * Start the storage encryption
   * Starts encryption of the local storage of the installation, or decryption if the data is already encrypted. The  saved encryption state sets the direction. The run covers all portals of the installation. First, reset a  third-party storage with `DELETE api/2.0/settings/storage` and a CDN with `DELETE api/2.0/settings/storage/cdn`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call also returns 403 if the installation is not self-hosted or limits the access space. The call  queues work and deletes the backup schedules of all portals. Every portal stays unavailable until the run ends.  Repeat `GET api/2.0/settings/encryption/progress` until it returns 100. During a run, a repeated call returns  403. After the run, a repeated call starts the opposite run. The server generates the password and never  returns it. To email every user before the portals go down, set `notifyUsers` to true. The call returns `true`  when the run is queued. In a custom build, it returns `false` and starts nothing. The call returns 415 if the  installation does not offer encryption. It also returns 415 if the current portal uses a third-party storage  or CDN. If a backup of any portal is running, the call returns 409. If the portal is not paid, the call returns  402.
   *
   * REST API Reference for startStorageEncryption Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-storage-encryption/
   *
   * @param storageEncryptionRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper startStorageEncryption(@javax.annotation.Nullable StorageEncryptionRequestDto storageEncryptionRequestDto) throws ApiException {
    return this.startStorageEncryption(storageEncryptionRequestDto, Collections.emptyMap());
  }


  /**
   * Start the storage encryption
   * Starts encryption of the local storage of the installation, or decryption if the data is already encrypted. The  saved encryption state sets the direction. The run covers all portals of the installation. First, reset a  third-party storage with `DELETE api/2.0/settings/storage` and a CDN with `DELETE api/2.0/settings/storage/cdn`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call also returns 403 if the installation is not self-hosted or limits the access space. The call  queues work and deletes the backup schedules of all portals. Every portal stays unavailable until the run ends.  Repeat `GET api/2.0/settings/encryption/progress` until it returns 100. During a run, a repeated call returns  403. After the run, a repeated call starts the opposite run. The server generates the password and never  returns it. To email every user before the portals go down, set `notifyUsers` to true. The call returns `true`  when the run is queued. In a custom build, it returns `false` and starts nothing. The call returns 415 if the  installation does not offer encryption. It also returns 415 if the current portal uses a third-party storage  or CDN. If a backup of any portal is running, the call returns 409. If the portal is not paid, the call returns  402.
   *
   * REST API Reference for startStorageEncryption Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-storage-encryption/
   *
   * @param storageEncryptionRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper startStorageEncryption(@javax.annotation.Nullable StorageEncryptionRequestDto storageEncryptionRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = storageEncryptionRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/encryption/start";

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
