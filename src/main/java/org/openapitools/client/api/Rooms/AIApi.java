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
import org.openapitools.client.model.AiSkillsWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.LinkAiProjectSourcesRequest;
import java.util.Set;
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
   * Get the AI project model
   * Returns the AI model selected for the chat of an AI project, as the ID of an AI model profile. Any project member with read access may call it. The call is read-only. The result holds only the project's own choice: `profileId` is null when nobody has selected a model for the project yet, or when the selected profile has been removed from the portal since. In both cases the portal-wide model is used instead, which this operation does not return. To change the model, use `PUT api/2.0/files/rooms/{id}/model`.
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
   * Get the AI project model
   * Returns the AI model selected for the chat of an AI project, as the ID of an AI model profile. Any project member with read access may call it. The call is read-only. The result holds only the project's own choice: `profileId` is null when nobody has selected a model for the project yet, or when the selected profile has been removed from the portal since. In both cases the portal-wide model is used instead, which this operation does not return. To change the model, use `PUT api/2.0/files/rooms/{id}/model`.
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
   * Get the AI project sources
   * Returns the Instructions and Knowledge rooms linked to an AI project as its sources.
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
   * Get the AI project sources
   * Returns the Instructions and Knowledge rooms linked to an AI project as its sources.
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
   * Get the skills of an AI room
   * Returns the skills of an Instructions room, or of the Instructions rooms linked to an AI project.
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
   * Returns the skills of an Instructions room, or of the Instructions rooms linked to an AI project.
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
   * Get the skills of Instructions rooms
   * Returns the skills of several Instructions rooms. Rooms the caller cannot read are left out.
   *
   * REST API Reference for getRoomsSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/
   *
   * @param roomIds IDs of the Instructions rooms, one `roomIds` query item per room; 1 to 20 items. (optional)
   * @return AiSkillsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSkillsWrapper getRoomsSkills(@javax.annotation.Nullable Set<Integer> roomIds) throws ApiException {
    return this.getRoomsSkills(roomIds, Collections.emptyMap());
  }


  /**
   * Get the skills of Instructions rooms
   * Returns the skills of several Instructions rooms. Rooms the caller cannot read are left out.
   *
   * REST API Reference for getRoomsSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-rooms-skills/
   *
   * @param roomIds IDs of the Instructions rooms, one `roomIds` query item per room; 1 to 20 items. (optional)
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
   * Link sources to an AI project
   * Links Instructions and Knowledge rooms to an AI project as its sources, which gives every project member read access to them. The caller must manage the project and each listed room; rooms that are already linked are skipped.
   *
   * REST API Reference for linkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/
   *
   * @param id ID of the project. (required)
   * @param linkAiProjectSourcesRequest The rooms to link. (required)
   * @throws ApiException if fails to make API call
   */
  public void linkProjectSources(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull LinkAiProjectSourcesRequest linkAiProjectSourcesRequest) throws ApiException {
    this.linkProjectSources(id, linkAiProjectSourcesRequest, Collections.emptyMap());
  }


  /**
   * Link sources to an AI project
   * Links Instructions and Knowledge rooms to an AI project as its sources, which gives every project member read access to them. The caller must manage the project and each listed room; rooms that are already linked are skipped.
   *
   * REST API Reference for linkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/link-project-sources/
   *
   * @param id ID of the project. (required)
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
   * Set the AI project model
   * Selects the AI model that answers in the chat of an AI project, replacing the previous choice, and returns the model now selected. Take `profileId` from the profiles that `GET api/2.0/ai/profiles/list` returns. The caller must be able to edit the project; reading it is not enough. The change applies to every member of the project, is recorded in the audit trail and notifies the project's open clients. Repeating the call with the same profile changes nothing. A model can only be replaced by another one: there is no operation that clears the selection and returns the project to the portal-wide model. The profile must exist on the portal and be able to chat; a profile known to serve only other kinds of tasks, such as image generation, is refused with 400.
   *
   * REST API Reference for setProjectModel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/
   *
   * @param id ID of the project. (required)
   * @param updateAiProjectModelRequest The model to set. (required)
   * @return AiProjectModelWrapper
   * @throws ApiException if fails to make API call
   */
  public AiProjectModelWrapper setProjectModel(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UpdateAiProjectModelRequest updateAiProjectModelRequest) throws ApiException {
    return this.setProjectModel(id, updateAiProjectModelRequest, Collections.emptyMap());
  }


  /**
   * Set the AI project model
   * Selects the AI model that answers in the chat of an AI project, replacing the previous choice, and returns the model now selected. Take `profileId` from the profiles that `GET api/2.0/ai/profiles/list` returns. The caller must be able to edit the project; reading it is not enough. The change applies to every member of the project, is recorded in the audit trail and notifies the project's open clients. Repeating the call with the same profile changes nothing. A model can only be replaced by another one: there is no operation that clears the selection and returns the project to the portal-wide model. The profile must exist on the portal and be able to chat; a profile known to serve only other kinds of tasks, such as image generation, is refused with 400.
   *
   * REST API Reference for setProjectModel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-project-model/
   *
   * @param id ID of the project. (required)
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
   * Unlink sources from an AI project
   * Unlinks Instructions and Knowledge rooms from an AI project; project members lose the access the link gave them. The caller must manage the project, rights on the rooms are not checked; the rooms themselves are not changed.
   *
   * REST API Reference for unlinkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/
   *
   * @param id ID of the project. (required)
   * @param unlinkAiProjectSourcesRequest The rooms to unlink. (required)
   * @throws ApiException if fails to make API call
   */
  public void unlinkProjectSources(@javax.annotation.Nonnull Integer id, @javax.annotation.Nonnull UnlinkAiProjectSourcesRequest unlinkAiProjectSourcesRequest) throws ApiException {
    this.unlinkProjectSources(id, unlinkAiProjectSourcesRequest, Collections.emptyMap());
  }


  /**
   * Unlink sources from an AI project
   * Unlinks Instructions and Knowledge rooms from an AI project; project members lose the access the link gave them. The caller must manage the project, rights on the rooms are not checked; the rooms themselves are not changed.
   *
   * REST API Reference for unlinkProjectSources Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-project-sources/
   *
   * @param id ID of the project. (required)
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
