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

import org.openapitools.client.model.EmployeeFullArrayWrapper;
import org.openapitools.client.model.EmployeeType;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StartUpdateUserTypeDto;
import org.openapitools.client.model.TaskProgressResponseWrapper;
import org.openapitools.client.model.TerminateRequestDto;
import java.util.UUID;
import org.openapitools.client.model.UpdateMembersRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class UserTypeApi extends BaseApi {

  public UserTypeApi() {
    super(Configuration.getDefaultApiClient());
  }

  public UserTypeApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get the user type change progress
   * Returns the state of the type change job of an account. Start the job with `POST api/2.0/people/type`. Requires  a DocSpace admin. Other callers get 403. A room admin also gets 403, even for its own job. Only the portal owner  can read the job of a DocSpace admin, until the job changes the type. Other DocSpace admins get 403 for it. The  call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. If no job exists for the account,  the call returns 200 with an empty body. A failed job has its message in `error`. To cancel a running job, use  `PUT api/2.0/people/type/terminate`.
   *
   * REST API Reference for getUserTypeUpdateProgress Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-type-update-progress/
   *
   * @param userId The ID of the user the operation applies to, taken from the route. For a progress operation it has to be the  same ID that was passed when the job was started. (required)
   * @return TaskProgressResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public TaskProgressResponseWrapper getUserTypeUpdateProgress(@javax.annotation.Nonnull UUID userId) throws ApiException {
    return this.getUserTypeUpdateProgress(userId, Collections.emptyMap());
  }


  /**
   * Get the user type change progress
   * Returns the state of the type change job of an account. Start the job with `POST api/2.0/people/type`. Requires  a DocSpace admin. Other callers get 403. A room admin also gets 403, even for its own job. Only the portal owner  can read the job of a DocSpace admin, until the job changes the type. Other DocSpace admins get 403 for it. The  call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. If no job exists for the account,  the call returns 200 with an empty body. A failed job has its message in `error`. To cancel a running job, use  `PUT api/2.0/people/type/terminate`.
   *
   * REST API Reference for getUserTypeUpdateProgress Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-user-type-update-progress/
   *
   * @param userId The ID of the user the operation applies to, taken from the route. For a progress operation it has to be the  same ID that was passed when the job was started. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return TaskProgressResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public TaskProgressResponseWrapper getUserTypeUpdateProgress(@javax.annotation.Nonnull UUID userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling getUserTypeUpdateProgress");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/type/progress/{userId}"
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

    TypeReference<TaskProgressResponseWrapper> localVarReturnType = new TypeReference<TaskProgressResponseWrapper>() {};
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
   * Start updating user type
   * Starts a job that changes an account to `Guest` or `User`. The same job moves the rooms and shared files of the  account to another admin. Changing an account to `Guest` also removes it from every AI project. The job deletes  its chat threads there, with their files. For other types, use `PUT api/2.0/people/type/{type}`. Any other type  returns 400. Requires a room admin or a DocSpace admin. Other callers get 403. A room admin also gets 403 for a  guest they are not related to, such as one another member invited. The `Guest` type also returns 403 if the  portal does not allow inviting guests. Only the portal owner can change a DocSpace admin. Otherwise the call  returns 400. The call also returns 400 for a system or disabled account, or for the account of the caller. The  recipient is `reassignUserId`, or the caller if it is empty. It must be an active room admin or DocSpace admin,  other than the account. Otherwise the call returns 400. A new guest leaves every private room. The recipient  gets its own private rooms. Its file keys and key pair are deleted, and a later type change restores none of  it. If the recipient lacks an encryption key or a key of an encrypted file there, the call returns 403. The  call queues work. While the job runs, a repeated call returns its state and starts nothing. After the job ends,  a repeat starts a new job, which emails the caller again. Poll `GET api/2.0/people/type/progress/{userId}`  until `isCompleted` is true. To cancel the job, use `PUT api/2.0/people/type/terminate`. A failure inside the  job shows in `error` of the progress, not as a status code. Terminating the job after it took a user out of  private rooms brings back no room, key, or key pair.  Raises the `user.updated` webhook once the queued type change succeeds, not when it is cancelled or fails. Raises the `room.updated` webhook for every room of the account, once the job moves it to the recipient. Raises the `agent.updated` webhook instead for an AI agent the account owns. Raises the `skillSet.updated` webhook instead for a skill set the account owns. Raises the `knowledgeBase.updated` webhook instead for a knowledge base the account owns.
   *
   * REST API Reference for startUserTypeUpdate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-user-type-update/
   *
   * @param startUpdateUserTypeDto  (optional)
   * @return TaskProgressResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public TaskProgressResponseWrapper startUserTypeUpdate(@javax.annotation.Nullable StartUpdateUserTypeDto startUpdateUserTypeDto) throws ApiException {
    return this.startUserTypeUpdate(startUpdateUserTypeDto, Collections.emptyMap());
  }


  /**
   * Start updating user type
   * Starts a job that changes an account to `Guest` or `User`. The same job moves the rooms and shared files of the  account to another admin. Changing an account to `Guest` also removes it from every AI project. The job deletes  its chat threads there, with their files. For other types, use `PUT api/2.0/people/type/{type}`. Any other type  returns 400. Requires a room admin or a DocSpace admin. Other callers get 403. A room admin also gets 403 for a  guest they are not related to, such as one another member invited. The `Guest` type also returns 403 if the  portal does not allow inviting guests. Only the portal owner can change a DocSpace admin. Otherwise the call  returns 400. The call also returns 400 for a system or disabled account, or for the account of the caller. The  recipient is `reassignUserId`, or the caller if it is empty. It must be an active room admin or DocSpace admin,  other than the account. Otherwise the call returns 400. A new guest leaves every private room. The recipient  gets its own private rooms. Its file keys and key pair are deleted, and a later type change restores none of  it. If the recipient lacks an encryption key or a key of an encrypted file there, the call returns 403. The  call queues work. While the job runs, a repeated call returns its state and starts nothing. After the job ends,  a repeat starts a new job, which emails the caller again. Poll `GET api/2.0/people/type/progress/{userId}`  until `isCompleted` is true. To cancel the job, use `PUT api/2.0/people/type/terminate`. A failure inside the  job shows in `error` of the progress, not as a status code. Terminating the job after it took a user out of  private rooms brings back no room, key, or key pair.  Raises the `user.updated` webhook once the queued type change succeeds, not when it is cancelled or fails. Raises the `room.updated` webhook for every room of the account, once the job moves it to the recipient. Raises the `agent.updated` webhook instead for an AI agent the account owns. Raises the `skillSet.updated` webhook instead for a skill set the account owns. Raises the `knowledgeBase.updated` webhook instead for a knowledge base the account owns.
   *
   * REST API Reference for startUserTypeUpdate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-user-type-update/
   *
   * @param startUpdateUserTypeDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TaskProgressResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public TaskProgressResponseWrapper startUserTypeUpdate(@javax.annotation.Nullable StartUpdateUserTypeDto startUpdateUserTypeDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = startUpdateUserTypeDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/type";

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

    TypeReference<TaskProgressResponseWrapper> localVarReturnType = new TypeReference<TaskProgressResponseWrapper>() {};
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
   * Terminate updating user type
   * Cancels the type change job of an account. Requires a DocSpace admin. Other callers get 403. Only the portal  owner can cancel the job of a DocSpace admin, until the job changes the type. Other DocSpace admins get 403  for it. The call changes  data, and you can repeat it. If no job exists for the account, the call returns 200 with an empty body.  Cancelling does not undo the type change or the moves that the job already made. You cannot resume a cancelled  job. To try again, start a new job with `POST api/2.0/people/type`. The response has `status` set to `Canceled`  and `isCompleted` set to true. If `userId` is missing, the call returns 400.
   *
   * REST API Reference for terminateUserTypeUpdate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-user-type-update/
   *
   * @param terminateRequestDto  (optional)
   * @return TaskProgressResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public TaskProgressResponseWrapper terminateUserTypeUpdate(@javax.annotation.Nullable TerminateRequestDto terminateRequestDto) throws ApiException {
    return this.terminateUserTypeUpdate(terminateRequestDto, Collections.emptyMap());
  }


  /**
   * Terminate updating user type
   * Cancels the type change job of an account. Requires a DocSpace admin. Other callers get 403. Only the portal  owner can cancel the job of a DocSpace admin, until the job changes the type. Other DocSpace admins get 403  for it. The call changes  data, and you can repeat it. If no job exists for the account, the call returns 200 with an empty body.  Cancelling does not undo the type change or the moves that the job already made. You cannot resume a cancelled  job. To try again, start a new job with `POST api/2.0/people/type`. The response has `status` set to `Canceled`  and `isCompleted` set to true. If `userId` is missing, the call returns 400.
   *
   * REST API Reference for terminateUserTypeUpdate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-user-type-update/
   *
   * @param terminateRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TaskProgressResponseWrapper
   * @throws ApiException if fails to make API call
   */
  public TaskProgressResponseWrapper terminateUserTypeUpdate(@javax.annotation.Nullable TerminateRequestDto terminateRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = terminateRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/type/terminate";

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

    TypeReference<TaskProgressResponseWrapper> localVarReturnType = new TypeReference<TaskProgressResponseWrapper>() {};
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
   * Change a user type
   * Changes the type of the listed accounts to the type in the route. Only these changes work: a guest to `User`, a  user or guest to `RoomAdmin`, and any account to `DocSpaceAdmin`. The portal owner can also make a DocSpace  admin a `RoomAdmin`. Any other change returns 403, including any change to `Guest`. A room admin can make a  guest a `User`. Only a DocSpace admin can set `RoomAdmin`, and only the portal owner can set `DocSpaceAdmin`.  Other callers get 403. Nobody can change their own type or the type of the portal owner. The caller must see  each account, and no account can be disabled. Otherwise the call returns 403. The call changes data, and a  repeated call returns 403. It emails each changed account. An account that got an email about the same type  recently gets no new one. The call changes the accounts one by one, so an error in the middle leaves the earlier  ones changed. A paid type takes a paid seat. If the tariff has no free paid seat, the call returns 402. A change  to a paid type also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff`  shows. If `userIds` is missing, the call returns 400. The call does not move rooms or shared files. To move them  in the same step, use `POST api/2.0/people/type`.  Raises the `user.updated` webhook for every changed account, one by one.
   *
   * REST API Reference for updateUserType Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-type/
   *
   * @param type The type to convert the listed accounts to, taken from the route: `User`, `Guest`, `RoomAdmin` or  `DocSpaceAdmin`. `RoomAdmin` and `DocSpaceAdmin` take a paid seat. (required)
   * @param updateMembersRequestDto The accounts to convert. Only `userIds` is read by this operation; `resendAll` belongs to the invitation  operations and is ignored here. (required)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserType(@javax.annotation.Nonnull EmployeeType type, @javax.annotation.Nonnull UpdateMembersRequestDto updateMembersRequestDto) throws ApiException {
    return this.updateUserType(type, updateMembersRequestDto, Collections.emptyMap());
  }


  /**
   * Change a user type
   * Changes the type of the listed accounts to the type in the route. Only these changes work: a guest to `User`, a  user or guest to `RoomAdmin`, and any account to `DocSpaceAdmin`. The portal owner can also make a DocSpace  admin a `RoomAdmin`. Any other change returns 403, including any change to `Guest`. A room admin can make a  guest a `User`. Only a DocSpace admin can set `RoomAdmin`, and only the portal owner can set `DocSpaceAdmin`.  Other callers get 403. Nobody can change their own type or the type of the portal owner. The caller must see  each account, and no account can be disabled. Otherwise the call returns 403. The call changes data, and a  repeated call returns 403. It emails each changed account. An account that got an email about the same type  recently gets no new one. The call changes the accounts one by one, so an error in the middle leaves the earlier  ones changed. A paid type takes a paid seat. If the tariff has no free paid seat, the call returns 402. A change  to a paid type also returns 402 if the tariff is restricted, as `restricted` of `GET api/2.0/portal/tariff`  shows. If `userIds` is missing, the call returns 400. The call does not move rooms or shared files. To move them  in the same step, use `POST api/2.0/people/type`.  Raises the `user.updated` webhook for every changed account, one by one.
   *
   * REST API Reference for updateUserType Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-user-type/
   *
   * @param type The type to convert the listed accounts to, taken from the route: `User`, `Guest`, `RoomAdmin` or  `DocSpaceAdmin`. `RoomAdmin` and `DocSpaceAdmin` take a paid seat. (required)
   * @param updateMembersRequestDto The accounts to convert. Only `userIds` is read by this operation; `resendAll` belongs to the invitation  operations and is ignored here. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper updateUserType(@javax.annotation.Nonnull EmployeeType type, @javax.annotation.Nonnull UpdateMembersRequestDto updateMembersRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMembersRequestDto;
    
    // verify the required parameter 'type' is set
    if (type == null) {
      throw new ApiException(400, "Missing the required parameter 'type' when calling updateUserType");
    }
    
    // verify the required parameter 'updateMembersRequestDto' is set
    if (updateMembersRequestDto == null) {
      throw new ApiException(400, "Missing the required parameter 'updateMembersRequestDto' when calling updateUserType");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/type/{type}"
      .replaceAll("\\{" + "type" + "\\}", apiClient.escapeString(apiClient.parameterToString(type)));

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
