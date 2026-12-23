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

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.OwnerChangeInstructionsWrapper;
import org.openapitools.client.model.OwnerIdSettingsRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class OwnerApi extends BaseApi {

  public OwnerApi() {
    super(Configuration.getDefaultApiClient());
  }

  public OwnerApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Start the portal owner change
   * Starts moving the portal to another owner. The portal sends a confirmation letter to the portal owner's email  address. Ownership moves only after `PUT api/2.0/settings/owner` with the link from this letter. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A DocSpace  admin who is not the portal owner gets 200 with `status` 0 and a refusal text. The call also returns `status` 0  for an unknown or inactive new owner. So read `status`, not the HTTP code. On success, `status` is 1. The  `message` then shows the owner's address as an HTML `mailto:` link. Do not repeat the call. Each successful call  sends a new letter with a new link. Earlier links keep working until ownership moves. A link works for seven days  by default. The call returns 400 if `ownerId` is missing or the owner's email address is not confirmed. To check  the address, read `activationStatus` from `GET api/2.0/people/@self`. It also returns 403 if the new owner is a  guest. To change a user type instead, use `PUT api/2.0/people/type/{type}`.
   *
   * REST API Reference for sendOwnerChangeInstructions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-owner-change-instructions/
   *
   * @param ownerIdSettingsRequestDto  (optional)
   * @return OwnerChangeInstructionsWrapper
   * @throws ApiException if fails to make API call
   */
  public OwnerChangeInstructionsWrapper sendOwnerChangeInstructions(@javax.annotation.Nullable OwnerIdSettingsRequestDto ownerIdSettingsRequestDto) throws ApiException {
    return this.sendOwnerChangeInstructions(ownerIdSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Start the portal owner change
   * Starts moving the portal to another owner. The portal sends a confirmation letter to the portal owner's email  address. Ownership moves only after `PUT api/2.0/settings/owner` with the link from this letter. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A DocSpace  admin who is not the portal owner gets 200 with `status` 0 and a refusal text. The call also returns `status` 0  for an unknown or inactive new owner. So read `status`, not the HTTP code. On success, `status` is 1. The  `message` then shows the owner's address as an HTML `mailto:` link. Do not repeat the call. Each successful call  sends a new letter with a new link. Earlier links keep working until ownership moves. A link works for seven days  by default. The call returns 400 if `ownerId` is missing or the owner's email address is not confirmed. To check  the address, read `activationStatus` from `GET api/2.0/people/@self`. It also returns 403 if the new owner is a  guest. To change a user type instead, use `PUT api/2.0/people/type/{type}`.
   *
   * REST API Reference for sendOwnerChangeInstructions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-owner-change-instructions/
   *
   * @param ownerIdSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return OwnerChangeInstructionsWrapper
   * @throws ApiException if fails to make API call
   */
  public OwnerChangeInstructionsWrapper sendOwnerChangeInstructions(@javax.annotation.Nullable OwnerIdSettingsRequestDto ownerIdSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = ownerIdSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/owner";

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

    TypeReference<OwnerChangeInstructionsWrapper> localVarReturnType = new TypeReference<OwnerChangeInstructionsWrapper>() {};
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
   * Confirm the portal owner change
   * Completes the portal owner change that `POST api/2.0/settings/owner` started. The user in `ownerId` becomes the  portal owner. Sign the request with the confirmation link from that letter, not with a session. A signed-in  caller without this link gets 403, even the portal owner. A caller with neither a session nor this link gets  401. Pass the link's `type`, `key`, `uid`, and `encemail` parameters in the `confirm` header. An invalid or  expired link returns 401. A link expires after seven days by default. It also becomes invalid when its address  no longer belongs to the portal owner. A deleted or disabled `uid` account has the same effect. To check that  the link still works, use `POST api/2.0/authentication/confirm`. The call changes data, and a repeated call with  the same link returns 401. If the new owner is not a DocSpace admin yet, the call makes them one first. The  previous owner keeps their account and role but loses the owner's rights. The call returns no body. To read the  new `ownerId`, use `GET api/2.0/settings` as a signed-in user. After this call, a new transfer needs the new  owner. If no user has the ID in `ownerId`, the call returns 404. If the new owner is a guest or not active, the  call returns 403. It also returns 403 if the `encemail` of the link does not name the portal owner. If  promoting the new owner needs a paid seat that the portal lacks, the call returns 402. It also returns 402 in  that case if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Then ownership does  not move. Without `ownerId`, the call returns 400.
   *
   * REST API Reference for updatePortalOwner Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-portal-owner/
   *
   * @param ownerIdSettingsRequestDto  (optional)
   * @throws ApiException if fails to make API call
   */
  public void updatePortalOwner(@javax.annotation.Nullable OwnerIdSettingsRequestDto ownerIdSettingsRequestDto) throws ApiException {
    this.updatePortalOwner(ownerIdSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Confirm the portal owner change
   * Completes the portal owner change that `POST api/2.0/settings/owner` started. The user in `ownerId` becomes the  portal owner. Sign the request with the confirmation link from that letter, not with a session. A signed-in  caller without this link gets 403, even the portal owner. A caller with neither a session nor this link gets  401. Pass the link's `type`, `key`, `uid`, and `encemail` parameters in the `confirm` header. An invalid or  expired link returns 401. A link expires after seven days by default. It also becomes invalid when its address  no longer belongs to the portal owner. A deleted or disabled `uid` account has the same effect. To check that  the link still works, use `POST api/2.0/authentication/confirm`. The call changes data, and a repeated call with  the same link returns 401. If the new owner is not a DocSpace admin yet, the call makes them one first. The  previous owner keeps their account and role but loses the owner's rights. The call returns no body. To read the  new `ownerId`, use `GET api/2.0/settings` as a signed-in user. After this call, a new transfer needs the new  owner. If no user has the ID in `ownerId`, the call returns 404. If the new owner is a guest or not active, the  call returns 403. It also returns 403 if the `encemail` of the link does not name the portal owner. If  promoting the new owner needs a paid seat that the portal lacks, the call returns 402. It also returns 402 in  that case if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Then ownership does  not move. Without `ownerId`, the call returns 400.
   *
   * REST API Reference for updatePortalOwner Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-portal-owner/
   *
   * @param ownerIdSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void updatePortalOwner(@javax.annotation.Nullable OwnerIdSettingsRequestDto ownerIdSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = ownerIdSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/owner";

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
