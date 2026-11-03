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

package org.openapitools.client.api.AI;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.AiContextFolder;
import org.openapitools.client.model.AiErrorResponse;
import org.openapitools.client.model.AiRoomSkill;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class ContextApi extends BaseApi {

  public ContextApi() {
    super(Configuration.getDefaultApiClient());
  }

  public ContextApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get context folders
   * Lists the Instructions rooms the caller can connect to a chat as context, grouped under the account they belong to (`docspace` for this portal). Only a room the caller can read that holds at least one skill is listed: one without skills would connect nothing. An empty list means there is nothing to connect. At most 1000 Instructions rooms are read; any beyond them are left out without a signal. Read the skills of one room with `GET api/2.0/ai/context/get-room-skills`. This is a read-only operation.
   *
   * REST API Reference for aiContextGetContextFolders Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-context-folders/
   *
   * @return List&lt;AiContextFolder&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiContextFolder> aiContextGetContextFolders() throws ApiException {
    return this.aiContextGetContextFolders(Collections.emptyMap());
  }


  /**
   * Get context folders
   * Lists the Instructions rooms the caller can connect to a chat as context, grouped under the account they belong to (`docspace` for this portal). Only a room the caller can read that holds at least one skill is listed: one without skills would connect nothing. An empty list means there is nothing to connect. At most 1000 Instructions rooms are read; any beyond them are left out without a signal. Read the skills of one room with `GET api/2.0/ai/context/get-room-skills`. This is a read-only operation.
   *
   * REST API Reference for aiContextGetContextFolders Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-context-folders/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return List&lt;AiContextFolder&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiContextFolder> aiContextGetContextFolders(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/context/get-context-folders";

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

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<List<AiContextFolder>> localVarReturnType = new TypeReference<List<AiContextFolder>>() {};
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
   * Get knowledge folders
   * Lists the Knowledge rooms the caller can connect to a chat as its knowledge base, grouped under the account they belong to (`docspace` for this portal). A connected Knowledge room limits the knowledge search of a round to it (`actionArgs.knowledgeRooms`). An empty list means there is none the caller can read. At most 1000 Knowledge rooms are listed; any beyond them are left out without a signal. This is a read-only operation.
   *
   * REST API Reference for aiContextGetKnowledgeFolders Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-knowledge-folders/
   *
   * @return List&lt;AiContextFolder&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiContextFolder> aiContextGetKnowledgeFolders() throws ApiException {
    return this.aiContextGetKnowledgeFolders(Collections.emptyMap());
  }


  /**
   * Get knowledge folders
   * Lists the Knowledge rooms the caller can connect to a chat as its knowledge base, grouped under the account they belong to (`docspace` for this portal). A connected Knowledge room limits the knowledge search of a round to it (`actionArgs.knowledgeRooms`). An empty list means there is none the caller can read. At most 1000 Knowledge rooms are listed; any beyond them are left out without a signal. This is a read-only operation.
   *
   * REST API Reference for aiContextGetKnowledgeFolders Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-knowledge-folders/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return List&lt;AiContextFolder&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiContextFolder> aiContextGetKnowledgeFolders(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/context/get-knowledge-folders";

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

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<List<AiContextFolder>> localVarReturnType = new TypeReference<List<AiContextFolder>>() {};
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
   * Get room skill
   * Returns the Markdown file of one skill of an Instructions room as a JSON string. `roomId` and `skillId` are required, and the skill has to be one of that room's skills: the ID of any other file, readable or not, answers 404, as does a room that is not an Instructions room the caller can read. Only the first 256 KiB of the file are read, which covers the 64 K characters a chat passes to the model; a longer file comes back cut there without a signal. This is a read-only operation.
   *
   * REST API Reference for aiContextGetRoomSkill Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-room-skill/
   *
   * @param roomId The Instructions room identifier. (required)
   * @param skillId The skill identifier, as `GET api/2.0/ai/context/get-room-skills` lists it. (required)
   * @param cloud The account the room belongs to. Only `docspace`, this portal, exists, and the value is not read; omit it. (optional)
   * @return String
   * @throws ApiException if fails to make API call
   */
  public String aiContextGetRoomSkill(@javax.annotation.Nonnull String roomId, @javax.annotation.Nonnull String skillId, @javax.annotation.Nullable String cloud) throws ApiException {
    return this.aiContextGetRoomSkill(roomId, skillId, cloud, Collections.emptyMap());
  }


  /**
   * Get room skill
   * Returns the Markdown file of one skill of an Instructions room as a JSON string. `roomId` and `skillId` are required, and the skill has to be one of that room's skills: the ID of any other file, readable or not, answers 404, as does a room that is not an Instructions room the caller can read. Only the first 256 KiB of the file are read, which covers the 64 K characters a chat passes to the model; a longer file comes back cut there without a signal. This is a read-only operation.
   *
   * REST API Reference for aiContextGetRoomSkill Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-room-skill/
   *
   * @param roomId The Instructions room identifier. (required)
   * @param skillId The skill identifier, as `GET api/2.0/ai/context/get-room-skills` lists it. (required)
   * @param cloud The account the room belongs to. Only `docspace`, this portal, exists, and the value is not read; omit it. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return String
   * @throws ApiException if fails to make API call
   */
  public String aiContextGetRoomSkill(@javax.annotation.Nonnull String roomId, @javax.annotation.Nonnull String skillId, @javax.annotation.Nullable String cloud, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'roomId' is set
    if (roomId == null) {
      throw new ApiException(400, "Missing the required parameter 'roomId' when calling aiContextGetRoomSkill");
    }
    
    // verify the required parameter 'skillId' is set
    if (skillId == null) {
      throw new ApiException(400, "Missing the required parameter 'skillId' when calling aiContextGetRoomSkill");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/context/get-room-skill";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("cloud", cloud));
    localVarQueryParams.addAll(apiClient.parameterToPair("roomId", roomId));
    localVarQueryParams.addAll(apiClient.parameterToPair("skillId", skillId));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<String> localVarReturnType = new TypeReference<String>() {};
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
   * Get room skills
   * Lists the skills of one Instructions room: the ID, name and description from the frontmatter of each skill file, not its body. `roomId` is required; `cloud` is accepted and not read. A room that is not an Instructions room the caller can read answers 404. Read the body of one skill with `GET api/2.0/ai/context/get-room-skill`. This is a read-only operation.
   *
   * REST API Reference for aiContextGetRoomSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-room-skills/
   *
   * @param roomId The Instructions room identifier. (required)
   * @param cloud The account the room belongs to. Only `docspace`, this portal, exists, and the value is not read; omit it. (optional)
   * @return List&lt;AiRoomSkill&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiRoomSkill> aiContextGetRoomSkills(@javax.annotation.Nonnull String roomId, @javax.annotation.Nullable String cloud) throws ApiException {
    return this.aiContextGetRoomSkills(roomId, cloud, Collections.emptyMap());
  }


  /**
   * Get room skills
   * Lists the skills of one Instructions room: the ID, name and description from the frontmatter of each skill file, not its body. `roomId` is required; `cloud` is accepted and not read. A room that is not an Instructions room the caller can read answers 404. Read the body of one skill with `GET api/2.0/ai/context/get-room-skill`. This is a read-only operation.
   *
   * REST API Reference for aiContextGetRoomSkills Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-context-get-room-skills/
   *
   * @param roomId The Instructions room identifier. (required)
   * @param cloud The account the room belongs to. Only `docspace`, this portal, exists, and the value is not read; omit it. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return List&lt;AiRoomSkill&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiRoomSkill> aiContextGetRoomSkills(@javax.annotation.Nonnull String roomId, @javax.annotation.Nullable String cloud, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'roomId' is set
    if (roomId == null) {
      throw new ApiException(400, "Missing the required parameter 'roomId' when calling aiContextGetRoomSkills");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/context/get-room-skills";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("cloud", cloud));
    localVarQueryParams.addAll(apiClient.parameterToPair("roomId", roomId));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<List<AiRoomSkill>> localVarReturnType = new TypeReference<List<AiRoomSkill>>() {};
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
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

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
