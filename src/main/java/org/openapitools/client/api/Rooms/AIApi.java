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

import org.openapitools.client.model.AiProjectModelWrapper;
import org.openapitools.client.model.AiProjectSourcesWrapper;
import org.openapitools.client.model.AiRoomProjectArrayWrapper;
import org.openapitools.client.model.AiSkillsWrapper;
import org.openapitools.client.model.CreateKnowledgeBaseFromRoomRequest;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.FileArrayWrapper;
import org.openapitools.client.model.KnowledgeBaseCreatingStatusArrayWrapper;
import org.openapitools.client.model.KnowledgeBaseCreatingStatusWrapper;
import org.openapitools.client.model.KnowledgeBaseSourceSummaryWrapper;
import org.openapitools.client.model.LinkAiProjectSourcesRequest;
import java.util.Set;
import org.openapitools.client.model.SortOrder;
import java.util.UUID;
import org.openapitools.client.model.UnlinkAiProjectSourcesRequest;
import org.openapitools.client.model.UpdateAiProjectModelRequest;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class AIApi extends BaseApi {

  public AIApi() {
    super(Configuration.getDefaultApiClient());
  }

  public AIApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Create knowledge base from a room
   * Starts a job that makes a knowledge base from a room and returns the progress record of the job.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call queues work. The knowledge base does not exist yet when the response arrives.  Pass `id` of the answer to `GET api/2.0/files/rooms/knowledgebase/status` and repeat it until `isCompleted` is true.  A non-null `error` means that the job failed or stopped. A failed job deletes its copies and the knowledge base.  It keeps the knowledge base if it holds a folder or a file the job did not copy.  The job fails if the room has no eligible file when it runs. It then creates no knowledge base.  The job copies the current version of every eligible file into the root of the knowledge base.  Folders are not kept. A copy whose name is taken gets a free name.  The source room is not changed. Its members, links, tags, logo, and settings are not carried over.  The job skips a file that it cannot copy and counts it in `skippedCount`.  Each copied file is queued for indexing.  Each call starts a new job, even while other jobs of yours are queued or running.  The job checks the AI agent limit again when it creates the knowledge base. Past the limit, it ends with an `error`.  The call returns 400 if the body cannot be read, or if `title` is missing, blank or too long.  It also returns 400 for a protected room without `confirmProtected`.  Call `GET api/2.0/files/rooms/{id}/knowledgebase/summary` first to see whether the room is protected and has eligible files.  It returns 402 if the portal reached the AI agent limit of its plan.  It also returns 402 if the tariff of the portal is restricted.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  Raises the `knowledgeBase.created` webhook once the queued job creates the knowledge base. Raises the `file.copied` webhook for each file the queued job copies. Raises the `file.deleted` webhook for each copy a failed job deletes from a knowledge base it keeps. Raises the `knowledgeBase.deleted` webhook when a failed job deletes the knowledge base it created.
   *
   * REST API Reference for createKnowledgeBaseFromRoom Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-knowledge-base-from-room/
   *
   * @param id ID of the room to take the files from, as `GET api/2.0/files/rooms` lists it. (required)
   * @param createKnowledgeBaseFromRoomRequest The parameters of the knowledge base. (required)
   * @return KnowledgeBaseCreatingStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public KnowledgeBaseCreatingStatusWrapper createKnowledgeBaseFromRoom(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull CreateKnowledgeBaseFromRoomRequest createKnowledgeBaseFromRoomRequest) throws ApiException {
    return this.createKnowledgeBaseFromRoom(id, createKnowledgeBaseFromRoomRequest, Collections.emptyMap());
  }


  /**
   * Create knowledge base from a room
   * Starts a job that makes a knowledge base from a room and returns the progress record of the job.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call queues work. The knowledge base does not exist yet when the response arrives.  Pass `id` of the answer to `GET api/2.0/files/rooms/knowledgebase/status` and repeat it until `isCompleted` is true.  A non-null `error` means that the job failed or stopped. A failed job deletes its copies and the knowledge base.  It keeps the knowledge base if it holds a folder or a file the job did not copy.  The job fails if the room has no eligible file when it runs. It then creates no knowledge base.  The job copies the current version of every eligible file into the root of the knowledge base.  Folders are not kept. A copy whose name is taken gets a free name.  The source room is not changed. Its members, links, tags, logo, and settings are not carried over.  The job skips a file that it cannot copy and counts it in `skippedCount`.  Each copied file is queued for indexing.  Each call starts a new job, even while other jobs of yours are queued or running.  The job checks the AI agent limit again when it creates the knowledge base. Past the limit, it ends with an `error`.  The call returns 400 if the body cannot be read, or if `title` is missing, blank or too long.  It also returns 400 for a protected room without `confirmProtected`.  Call `GET api/2.0/files/rooms/{id}/knowledgebase/summary` first to see whether the room is protected and has eligible files.  It returns 402 if the portal reached the AI agent limit of its plan.  It also returns 402 if the tariff of the portal is restricted.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  Raises the `knowledgeBase.created` webhook once the queued job creates the knowledge base. Raises the `file.copied` webhook for each file the queued job copies. Raises the `file.deleted` webhook for each copy a failed job deletes from a knowledge base it keeps. Raises the `knowledgeBase.deleted` webhook when a failed job deletes the knowledge base it created.
   *
   * REST API Reference for createKnowledgeBaseFromRoom Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-knowledge-base-from-room/
   *
   * @param id ID of the room to take the files from, as `GET api/2.0/files/rooms` lists it. (required)
   * @param createKnowledgeBaseFromRoomRequest The parameters of the knowledge base. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return KnowledgeBaseCreatingStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public KnowledgeBaseCreatingStatusWrapper createKnowledgeBaseFromRoom(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull CreateKnowledgeBaseFromRoomRequest createKnowledgeBaseFromRoomRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = createKnowledgeBaseFromRoomRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling createKnowledgeBaseFromRoom");
    }
    
    // verify the required parameter 'createKnowledgeBaseFromRoomRequest' is set
    if (createKnowledgeBaseFromRoomRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'createKnowledgeBaseFromRoomRequest' when calling createKnowledgeBaseFromRoom");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/knowledgebase"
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

    TypeReference<KnowledgeBaseCreatingStatusWrapper> localVarReturnType = new TypeReference<KnowledgeBaseCreatingStatusWrapper>() {};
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
   * Get the knowledge base creation progress
   * Returns the progress of the jobs that `POST api/2.0/files/rooms/{id}/knowledgebase` started for your account.  Pass `id` to read one job. Without it, the call lists all your jobs, oldest first.  Any signed-in user can call it. The call shows only the jobs of your own account.  The call is read-only. This is the call to poll.  Repeat it until `isCompleted` is true. Then pass `roomId` to `GET api/2.0/files/rooms/{id}` to read the room.  A non-null `error` means that the job failed. The job then deletes the knowledge base and sets `roomId` to -1.  If `roomId` still names a room next to an `error`, the job kept that room.  It keeps a room it cannot delete, or one that holds a folder or a file it did not copy.  From a room it keeps, it deletes the copies it can name. A stopped job may leave some copies.  If the job fails while it creates the knowledge base, `roomId` stays -1, even if the room was saved.  If the worker stops before the job ends, the job deletes nothing. Its record is gone within about 11 minutes.  The record is kept for about 11 minutes after the job ends.  A job that waits in the queue for more than 11 minutes is missing from the list until it ends.  Read with its `id`, it is shown again once it starts.  If you have no job, or none with this `id`, the list is empty.  It returns 403 if AI features are turned off on the portal.  It also returns 402 if the tariff of the portal is restricted.
   *
   * REST API Reference for getKnowledgeBaseCreatingStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-creating-status/
   *
   * @param id The job to report on, as `id` of the answer that started it. Without it, every job of the caller is reported.  An ID that is not among the caller's jobs gives an empty list, not an error. (optional)
   * @return KnowledgeBaseCreatingStatusArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public KnowledgeBaseCreatingStatusArrayWrapper getKnowledgeBaseCreatingStatus(@javax.annotation.Nullable String id) throws ApiException {
    return this.getKnowledgeBaseCreatingStatus(id, Collections.emptyMap());
  }


  /**
   * Get the knowledge base creation progress
   * Returns the progress of the jobs that `POST api/2.0/files/rooms/{id}/knowledgebase` started for your account.  Pass `id` to read one job. Without it, the call lists all your jobs, oldest first.  Any signed-in user can call it. The call shows only the jobs of your own account.  The call is read-only. This is the call to poll.  Repeat it until `isCompleted` is true. Then pass `roomId` to `GET api/2.0/files/rooms/{id}` to read the room.  A non-null `error` means that the job failed. The job then deletes the knowledge base and sets `roomId` to -1.  If `roomId` still names a room next to an `error`, the job kept that room.  It keeps a room it cannot delete, or one that holds a folder or a file it did not copy.  From a room it keeps, it deletes the copies it can name. A stopped job may leave some copies.  If the job fails while it creates the knowledge base, `roomId` stays -1, even if the room was saved.  If the worker stops before the job ends, the job deletes nothing. Its record is gone within about 11 minutes.  The record is kept for about 11 minutes after the job ends.  A job that waits in the queue for more than 11 minutes is missing from the list until it ends.  Read with its `id`, it is shown again once it starts.  If you have no job, or none with this `id`, the list is empty.  It returns 403 if AI features are turned off on the portal.  It also returns 402 if the tariff of the portal is restricted.
   *
   * REST API Reference for getKnowledgeBaseCreatingStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-creating-status/
   *
   * @param id The job to report on, as `id` of the answer that started it. Without it, every job of the caller is reported.  An ID that is not among the caller's jobs gives an empty list, not an error. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return KnowledgeBaseCreatingStatusArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public KnowledgeBaseCreatingStatusArrayWrapper getKnowledgeBaseCreatingStatus(@javax.annotation.Nullable String id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/knowledgebase/status";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("id", id));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<KnowledgeBaseCreatingStatusArrayWrapper> localVarReturnType = new TypeReference<KnowledgeBaseCreatingStatusArrayWrapper>() {};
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
   * Get the knowledge base source summary
   * Returns what a knowledge base made from a room would take and what it would leave out.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call is read-only. Call it before `POST api/2.0/files/rooms/{id}/knowledgebase`.  It counts the files at every depth of the room.  Files in the form filling folders of a Form filling room or a Virtual Data Room are left out.  Each skipped file is counted under one reason.  A file the caller cannot read is neither counted nor listed.  If the caller may not copy or download files of the room, every readable file counts as `noAccess`.  The call reads no more than 2000 files of the room, for no more than 20 seconds.  If it stops before the last file, `complete` is false and the counts cover only the files it looked at.  The `files` list names at most 1000 of the counted files, those with the lowest IDs.  The numbers describe the room at the moment of the call. The job counts again when it copies.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  It returns 402 if the tariff of the portal is restricted.
   *
   * REST API Reference for getKnowledgeBaseSourceSummary Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-source-summary/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @return KnowledgeBaseSourceSummaryWrapper
   * @throws ApiException if fails to make API call
   */
  public KnowledgeBaseSourceSummaryWrapper getKnowledgeBaseSourceSummary(@javax.annotation.Nonnull Integer id) throws ApiException {
    return this.getKnowledgeBaseSourceSummary(id, Collections.emptyMap());
  }


  /**
   * Get the knowledge base source summary
   * Returns what a knowledge base made from a room would take and what it would leave out.  Requires `security.CreateKnowledgeBase` of the room to be true for the caller. Other callers get 403.  The call is read-only. Call it before `POST api/2.0/files/rooms/{id}/knowledgebase`.  It counts the files at every depth of the room.  Files in the form filling folders of a Form filling room or a Virtual Data Room are left out.  Each skipped file is counted under one reason.  A file the caller cannot read is neither counted nor listed.  If the caller may not copy or download files of the room, every readable file counts as `noAccess`.  The call reads no more than 2000 files of the room, for no more than 20 seconds.  If it stops before the last file, `complete` is false and the counts cover only the files it looked at.  The `files` list names at most 1000 of the counted files, those with the lowest IDs.  The numbers describe the room at the moment of the call. The job counts again when it copies.  It also returns 403 if AI features are turned off on the portal.  If no room has this id, the call returns 404.  It returns 402 if the tariff of the portal is restricted.
   *
   * REST API Reference for getKnowledgeBaseSourceSummary Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-knowledge-base-source-summary/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return KnowledgeBaseSourceSummaryWrapper
   * @throws ApiException if fails to make API call
   */
  public KnowledgeBaseSourceSummaryWrapper getKnowledgeBaseSourceSummary(@javax.annotation.Nonnull Integer id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getKnowledgeBaseSourceSummary");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/knowledgebase/summary"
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

    TypeReference<KnowledgeBaseSourceSummaryWrapper> localVarReturnType = new TypeReference<KnowledgeBaseSourceSummaryWrapper>() {};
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
   * Get the AI agent model
   * Returns the AI model selected for the chat of an AI agent, as the ID of an AI model profile.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns only the agent's own choice.  If `profileId` is null, the chat uses the portal-wide model, which this call does not return.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To change the model, use `PUT api/2.0/files/rooms/{id}/model`.
   *
   * REST API Reference for getProjectModel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-model/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @return AiProjectModelWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectModelWrapper getProjectModel(@javax.annotation.Nonnull Integer id) throws ApiException {
    return this.getProjectModel(id, Collections.emptyMap());
  }


  /**
   * Get the AI agent model
   * Returns the AI model selected for the chat of an AI agent, as the ID of an AI model profile.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns only the agent's own choice.  If `profileId` is null, the chat uses the portal-wide model, which this call does not return.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To change the model, use `PUT api/2.0/files/rooms/{id}/model`.
   *
   * REST API Reference for getProjectModel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-model/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiProjectModelWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectModelWrapper getProjectModel(@javax.annotation.Nonnull Integer id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getProjectModel");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/model"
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

    TypeReference<AiProjectModelWrapper> localVarReturnType = new TypeReference<AiProjectModelWrapper>() {};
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
   * Get the AI agent sources
   * Returns the skill sets and knowledge bases linked to an AI agent as its sources.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns the two kinds of rooms in separate lists.  Both lists are empty when nothing is linked.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To link sources, use `POST api/2.0/files/rooms/{id}/sources`.  To unlink them, use `DELETE api/2.0/files/rooms/{id}/sources`.
   *
   * REST API Reference for getProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-sources/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @return AiProjectSourcesWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectSourcesWrapper getProjectSources(@javax.annotation.Nonnull Integer id) throws ApiException {
    return this.getProjectSources(id, Collections.emptyMap());
  }


  /**
   * Get the AI agent sources
   * Returns the skill sets and knowledge bases linked to an AI agent as its sources.  Requires read access to the agent. Other callers get 403.  The call is read-only and returns the two kinds of rooms in separate lists.  Both lists are empty when nothing is linked.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To link sources, use `POST api/2.0/files/rooms/{id}/sources`.  To unlink them, use `DELETE api/2.0/files/rooms/{id}/sources`.
   *
   * REST API Reference for getProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-project-sources/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiProjectSourcesWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectSourcesWrapper getProjectSources(@javax.annotation.Nonnull Integer id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getProjectSources");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/sources"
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

    TypeReference<AiProjectSourcesWrapper> localVarReturnType = new TypeReference<AiProjectSourcesWrapper>() {};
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
   * Get the AI agents of a room
   * Returns the AI agents that use a knowledge base or skill set as a source, one page at a time.  Requires read access to the room. Other callers get 403.  The call is read-only.  It lists only the agents the caller created or is a member of, for a DocSpace admin too.  So the list can be shorter than `linkedProjectsCount` of the room, which counts every agent.  The call sorts the agents by title.  The total in the answer counts the listed agents of all pages.  A room that no listed agent uses gives an empty list.  An unknown ID or another kind of room, such as an AI agent, returns 404.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To see the sources of an agent, use `GET api/2.0/files/rooms/{id}/sources`.
   *
   * REST API Reference for getRoomProjects Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-projects/
   *
   * @param id ID of the knowledge base or skill set. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`. (required)
   * @param count The size of the page: the maximum number of agents to return. (optional)
   * @param startIndex The number of agents to skip from the start of the list sorted by title. (optional)
   * @return AiRoomProjectArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AiRoomProjectArrayWrapper getRoomProjects(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getRoomProjects(id, count, startIndex, Collections.emptyMap());
  }


  /**
   * Get the AI agents of a room
   * Returns the AI agents that use a knowledge base or skill set as a source, one page at a time.  Requires read access to the room. Other callers get 403.  The call is read-only.  It lists only the agents the caller created or is a member of, for a DocSpace admin too.  So the list can be shorter than `linkedProjectsCount` of the room, which counts every agent.  The call sorts the agents by title.  The total in the answer counts the listed agents of all pages.  A room that no listed agent uses gives an empty list.  An unknown ID or another kind of room, such as an AI agent, returns 404.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To see the sources of an agent, use `GET api/2.0/files/rooms/{id}/sources`.
   *
   * REST API Reference for getRoomProjects Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-projects/
   *
   * @param id ID of the knowledge base or skill set. Take it from `GET api/2.0/files/rooms` with `searchArea=AiHub`. (required)
   * @param count The size of the page: the maximum number of agents to return. (optional)
   * @param startIndex The number of agents to skip from the start of the list sorted by title. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiRoomProjectArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AiRoomProjectArrayWrapper getRoomProjects(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getRoomProjects");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/projects"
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

    TypeReference<AiRoomProjectArrayWrapper> localVarReturnType = new TypeReference<AiRoomProjectArrayWrapper>() {};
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
   * Get the skills of an AI room
   * Returns the skills of a skill set, or of the skill sets linked to an AI agent.  Requires read access to the room or the agent. Other callers get 403.  The call is read-only.  For an agent, it lists the linked skill sets but no knowledge bases.  It sorts the rooms by title, then by ID.  It sorts the skills of a room by file name, then by `id`.  The call lists a room without skills with an empty `skills` list.  An agent without linked skill sets gives an empty `rooms` list.  An unknown ID or another kind of room, such as a knowledge base, returns 404.  It also returns 403 if AI features are turned off on the portal.  To get the skills of several skill sets, use `GET api/2.0/files/rooms/skills`.
   *
   * REST API Reference for getRoomSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-skills/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @return AiSkillsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSkillsWrapper getRoomSkills(@javax.annotation.Nonnull Integer id) throws ApiException {
    return this.getRoomSkills(id, Collections.emptyMap());
  }


  /**
   * Get the skills of an AI room
   * Returns the skills of a skill set, or of the skill sets linked to an AI agent.  Requires read access to the room or the agent. Other callers get 403.  The call is read-only.  For an agent, it lists the linked skill sets but no knowledge bases.  It sorts the rooms by title, then by ID.  It sorts the skills of a room by file name, then by `id`.  The call lists a room without skills with an empty `skills` list.  An agent without linked skill sets gives an empty `rooms` list.  An unknown ID or another kind of room, such as a knowledge base, returns 404.  It also returns 403 if AI features are turned off on the portal.  To get the skills of several skill sets, use `GET api/2.0/files/rooms/skills`.
   *
   * REST API Reference for getRoomSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-room-skills/
   *
   * @param id The room to act on, named by the identifier that `GET api/2.0/files/rooms` reports for it. Rooms kept in the  portal itself use whole numbers, while a room backed by a connected third-party account uses the string form  of the same listing. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSkillsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSkillsWrapper getRoomSkills(@javax.annotation.Nonnull Integer id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getRoomSkills");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/skills"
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

    TypeReference<AiSkillsWrapper> localVarReturnType = new TypeReference<AiSkillsWrapper>() {};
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
   * Get the skills of skill sets
   * Returns the skills of several skill sets.  Any signed-in user can call it.  The call is read-only.  It returns only the skill sets that the caller can read.  It leaves out unknown IDs and other kinds of rooms without an error.  Each room appears once, even if its ID repeats.  A room without skills has an empty `skills` list.  The call returns 400 if `roomIds` is empty or has more than 20 items.  It returns 403 if AI features are turned off on the portal.  To get the skills of one room or of an AI agent, use `GET api/2.0/files/rooms/{id}/skills`.
   *
   * REST API Reference for getRoomsSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/
   *
   * @param roomIds IDs of the skill sets, one `roomIds` query item per room; 1 to 20 items. (optional)
   * @return AiSkillsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSkillsWrapper getRoomsSkills(@javax.annotation.Nullable Set<Integer> roomIds) throws ApiException {
    return this.getRoomsSkills(roomIds, Collections.emptyMap());
  }


  /**
   * Get the skills of skill sets
   * Returns the skills of several skill sets.  Any signed-in user can call it.  The call is read-only.  It returns only the skill sets that the caller can read.  It leaves out unknown IDs and other kinds of rooms without an error.  Each room appears once, even if its ID repeats.  A room without skills has an empty `skills` list.  The call returns 400 if `roomIds` is empty or has more than 20 items.  It returns 403 if AI features are turned off on the portal.  To get the skills of one room or of an AI agent, use `GET api/2.0/files/rooms/{id}/skills`.
   *
   * REST API Reference for getRoomsSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/
   *
   * @param roomIds IDs of the skill sets, one `roomIds` query item per room; 1 to 20 items. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSkillsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSkillsWrapper getRoomsSkills(@javax.annotation.Nullable Set<Integer> roomIds, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/skills";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "roomIds", roomIds));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AiSkillsWrapper> localVarReturnType = new TypeReference<AiSkillsWrapper>() {};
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
   * Get the AI thread artifacts
   * Returns the artifacts of a thread of an AI agent, one page at a time.  They are the files that the chat tools created in the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no artifacts yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the user sent with the messages of the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments`.
   *
   * REST API Reference for getThreadArtifacts Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-artifacts/
   *
   * @param id ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms. (required)
   * @param threadId ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID. (required)
   * @param count The maximum number of files to return. (optional)
   * @param startIndex The number of files to skip. (optional)
   * @param sortBy The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. (optional)
   * @param sortOrder The sort order. (optional)
   * @param filterValue The text to search for in the file titles. (optional)
   * @return FileArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileArrayWrapper getThreadArtifacts(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UUID threadId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getThreadArtifacts(id, threadId, count, startIndex, sortBy, sortOrder, filterValue, Collections.emptyMap());
  }


  /**
   * Get the AI thread artifacts
   * Returns the artifacts of a thread of an AI agent, one page at a time.  They are the files that the chat tools created in the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no artifacts yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the user sent with the messages of the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/attachments`.
   *
   * REST API Reference for getThreadArtifacts Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-artifacts/
   *
   * @param id ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms. (required)
   * @param threadId ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID. (required)
   * @param count The maximum number of files to return. (optional)
   * @param startIndex The number of files to skip. (optional)
   * @param sortBy The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. (optional)
   * @param sortOrder The sort order. (optional)
   * @param filterValue The text to search for in the file titles. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileArrayWrapper getThreadArtifacts(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UUID threadId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getThreadArtifacts");
    }
    
    // verify the required parameter 'threadId' is set
    if (threadId == null) {
      throw new ApiException(400, "Missing the required parameter 'threadId' when calling getThreadArtifacts");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/threads/{threadId}/artifacts"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)))
      .replaceAll("\\{" + "threadId" + "\\}", apiClient.escapeString(apiClient.parameterToString(threadId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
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

    TypeReference<FileArrayWrapper> localVarReturnType = new TypeReference<FileArrayWrapper>() {};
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
   * Get the AI thread attachments
   * Returns the attachments of a thread of an AI agent, one page at a time.  They are the files that the user sent with the messages of the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no attachments yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the chat tools created in the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts`.
   *
   * REST API Reference for getThreadAttachments Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-attachments/
   *
   * @param id ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms. (required)
   * @param threadId ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID. (required)
   * @param count The maximum number of files to return. (optional)
   * @param startIndex The number of files to skip. (optional)
   * @param sortBy The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. (optional)
   * @param sortOrder The sort order. (optional)
   * @param filterValue The text to search for in the file titles. (optional)
   * @return FileArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileArrayWrapper getThreadAttachments(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UUID threadId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getThreadAttachments(id, threadId, count, startIndex, sortBy, sortOrder, filterValue, Collections.emptyMap());
  }


  /**
   * Get the AI thread attachments
   * Returns the attachments of a thread of an AI agent, one page at a time.  They are the files that the user sent with the messages of the thread.  Requires read access to the agent. Other callers get 403.  Only the author of the thread sees these files.  The call is read-only.  The total in the answer counts the files of all pages.  A thread with no attachments yet gives an empty list.  Without a valid `sortBy`, the call uses the saved default order of the account.  The call returns 404 for an unknown AI agent or thread.  A thread of another user also returns 404, even to the agent owner or a DocSpace admin.  The call returns 400 if `count` or `startIndex` is out of range.  It also returns 403 if AI features are turned off on the portal.  To get the files the chat tools created in the thread, use `GET api/2.0/files/rooms/{id}/threads/{threadId}/artifacts`.
   *
   * REST API Reference for getThreadAttachments Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-thread-attachments/
   *
   * @param id ID of the AI agent the thread was started in. Take it from `GET api/2.0/files/rooms` with `searchArea`  set to `AiHub`, which lists the AI agents together with the other AI rooms. (required)
   * @param threadId ID of a thread the caller started with the agent. Take it from `GET api/2.0/ai/threads/list` with `entityId`  set to the agent ID. (required)
   * @param count The maximum number of files to return. (optional)
   * @param startIndex The number of files to skip. (optional)
   * @param sortBy The name of the field the files are ordered by, matched case-insensitively against the file sort fields:  `DateAndTime`, `AZ`, `Size`, `Author`, `Type`, `New`, `DateAndTimeCreation`, `RoomType`, `Tags`, `Room`,  `CustomOrder`, `LastOpened` and `UsedSpace`. Without a recognized value the saved default order of the account applies. (optional)
   * @param sortOrder The sort order. (optional)
   * @param filterValue The text to search for in the file titles. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return FileArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public FileArrayWrapper getThreadAttachments(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UUID threadId, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getThreadAttachments");
    }
    
    // verify the required parameter 'threadId' is set
    if (threadId == null) {
      throw new ApiException(400, "Missing the required parameter 'threadId' when calling getThreadAttachments");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/threads/{threadId}/attachments"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)))
      .replaceAll("\\{" + "threadId" + "\\}", apiClient.escapeString(apiClient.parameterToString(threadId)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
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

    TypeReference<FileArrayWrapper> localVarReturnType = new TypeReference<FileArrayWrapper>() {};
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
   * Link sources to an AI agent
   * Links skill sets and knowledge bases to an AI agent as its sources.  Every agent member then gets read access to these rooms.  A member with a higher role in a room keeps that role.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  Each listed room must be a skill set or knowledge base the caller can read.  Read access that comes only from a membership of another agent does not count.  If any room fails this check, the call returns 400 and links nothing.  The call changes data and skips rooms that are already linked.  So you can repeat it with the same body.  It returns 400 if `roomIds` is empty or too long.  It also returns 400 if the agent would hold more than 20 rooms of one kind.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call links a new source.
   *
   * REST API Reference for linkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/
   *
   * @param id ID of the agent. (required)
   * @param linkAiProjectSourcesRequest The rooms to link. (required)
   * @throws ApiException if fails to make API call
   */
  public void linkProjectSources(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull LinkAiProjectSourcesRequest linkAiProjectSourcesRequest) throws ApiException {
    this.linkProjectSources(id, linkAiProjectSourcesRequest, Collections.emptyMap());
  }


  /**
   * Link sources to an AI agent
   * Links skill sets and knowledge bases to an AI agent as its sources.  Every agent member then gets read access to these rooms.  A member with a higher role in a room keeps that role.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  Each listed room must be a skill set or knowledge base the caller can read.  Read access that comes only from a membership of another agent does not count.  If any room fails this check, the call returns 400 and links nothing.  The call changes data and skips rooms that are already linked.  So you can repeat it with the same body.  It returns 400 if `roomIds` is empty or too long.  It also returns 400 if the agent would hold more than 20 rooms of one kind.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call links a new source.
   *
   * REST API Reference for linkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/
   *
   * @param id ID of the agent. (required)
   * @param linkAiProjectSourcesRequest The rooms to link. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void linkProjectSources(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull LinkAiProjectSourcesRequest linkAiProjectSourcesRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = linkAiProjectSourcesRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling linkProjectSources");
    }
    
    // verify the required parameter 'linkAiProjectSourcesRequest' is set
    if (linkAiProjectSourcesRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'linkAiProjectSourcesRequest' when calling linkProjectSources");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/sources"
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
   * Set the AI agent model
   * Selects the AI model that answers in the chat of an AI agent.  The new choice replaces the previous one for every agent member.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  The call changes data, and a repeated call with the same body changes nothing.  No call clears the selection and returns the agent to the portal-wide model.  The call returns 400 for an invalid body or an unknown `profileId`.  It also returns 400 if the profile serves only other tasks, such as image generation.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  Raises the `agent.updated` webhook for the AI agent, only when the call selects another model.
   *
   * REST API Reference for setProjectModel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/
   *
   * @param id ID of the agent. (required)
   * @param updateAiProjectModelRequest The model to set. (required)
   * @return AiProjectModelWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectModelWrapper setProjectModel(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UpdateAiProjectModelRequest updateAiProjectModelRequest) throws ApiException {
    return this.setProjectModel(id, updateAiProjectModelRequest, Collections.emptyMap());
  }


  /**
   * Set the AI agent model
   * Selects the AI model that answers in the chat of an AI agent.  The new choice replaces the previous one for every agent member.  Requires the right to manage the agent. Other callers get 403, including members with read access only.  The call changes data, and a repeated call with the same body changes nothing.  No call clears the selection and returns the agent to the portal-wide model.  The call returns 400 for an invalid body or an unknown `profileId`.  It also returns 400 if the profile serves only other tasks, such as image generation.  If the ID is not an AI agent, the call returns 404.  AI features turned off on the portal also return 403.  Raises the `agent.updated` webhook for the AI agent, only when the call selects another model.
   *
   * REST API Reference for setProjectModel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/
   *
   * @param id ID of the agent. (required)
   * @param updateAiProjectModelRequest The model to set. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiProjectModelWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectModelWrapper setProjectModel(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UpdateAiProjectModelRequest updateAiProjectModelRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateAiProjectModelRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling setProjectModel");
    }
    
    // verify the required parameter 'updateAiProjectModelRequest' is set
    if (updateAiProjectModelRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'updateAiProjectModelRequest' when calling setProjectModel");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/model"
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

    TypeReference<AiProjectModelWrapper> localVarReturnType = new TypeReference<AiProjectModelWrapper>() {};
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
   * Unlink sources from an AI agent
   * Unlinks skill sets and knowledge bases from an AI agent.  Agent members then lose the read access that the link gave them.  The rooms themselves do not change.  Requires the right to manage the agent. Other callers get 403, even a manager of the listed rooms.  The call does not check rights on the rooms.  The call changes data and ignores IDs that are not linked to the agent.  So you can repeat it with the same body.  The call returns 400 if `roomIds` is empty or too long.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call unlinks a linked source.
   *
   * REST API Reference for unlinkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/
   *
   * @param id ID of the agent. (required)
   * @param unlinkAiProjectSourcesRequest The rooms to unlink. (required)
   * @throws ApiException if fails to make API call
   */
  public void unlinkProjectSources(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UnlinkAiProjectSourcesRequest unlinkAiProjectSourcesRequest) throws ApiException {
    this.unlinkProjectSources(id, unlinkAiProjectSourcesRequest, Collections.emptyMap());
  }


  /**
   * Unlink sources from an AI agent
   * Unlinks skill sets and knowledge bases from an AI agent.  Agent members then lose the read access that the link gave them.  The rooms themselves do not change.  Requires the right to manage the agent. Other callers get 403, even a manager of the listed rooms.  The call does not check rights on the rooms.  The call changes data and ignores IDs that are not linked to the agent.  So you can repeat it with the same body.  The call returns 400 if `roomIds` is empty or too long.  If the ID is not an AI agent, the call returns 404.  It also returns 403 if AI features are turned off on the portal.  To see the linked sources, use `GET api/2.0/files/rooms/{id}/sources`.  Raises the `agent.updated` webhook for the AI agent, only when the call unlinks a linked source.
   *
   * REST API Reference for unlinkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/
   *
   * @param id ID of the agent. (required)
   * @param unlinkAiProjectSourcesRequest The rooms to unlink. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void unlinkProjectSources(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UnlinkAiProjectSourcesRequest unlinkAiProjectSourcesRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = unlinkAiProjectSourcesRequest;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling unlinkProjectSources");
    }
    
    // verify the required parameter 'unlinkAiProjectSourcesRequest' is set
    if (unlinkAiProjectSourcesRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'unlinkAiProjectSourcesRequest' when calling unlinkProjectSources");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/rooms/{id}/sources"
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
