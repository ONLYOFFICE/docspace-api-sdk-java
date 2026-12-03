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

import org.openapitools.client.model.AiEditorToolsCall200Response;
import org.openapitools.client.model.AiEditorToolsCallRequest;
import org.openapitools.client.model.AiEditorToolsList200Response;
import org.openapitools.client.model.AiErrorResponse;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class EditorToolsApi extends BaseApi {

  public EditorToolsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public EditorToolsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Call an editor tool
   * Executes one DocSpace tool on behalf of the document editor's AI plugin, server-side and under the caller's own credentials, so the browser never holds the transport. `name` has to be exactly one of the tools `GET api/2.0/ai/editor-tools/list` reports (surrounding whitespace is ignored, letter case is not); anything else, including a tool the editor is not allowed to reach, is refused with 400 before anything runs. The result is always returned as a string - a structured result is serialised - because the plugin relays it to the model verbatim. A tool that fails does so inside that string as an error payload rather than as an HTTP status, so check the content before trusting it. The knowledge search runs only over the rooms in `knowledgeRoomIds` - pass the same ones the catalogue was listed with; without them the tool is unknown here.
   *
   * REST API Reference for aiEditorToolsCall Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-call/
   *
   * @param aiEditorToolsCallRequest The tool to run: `name` from `GET api/2.0/ai/editor-tools/list`, `arguments` matching that tool's input schema, and an optional `entityId` for the room to run it in. (required)
   * @return AiEditorToolsCall200Response
   * @throws ApiException if fails to make API call
   */
  public AiEditorToolsCall200Response aiEditorToolsCall(@javax.annotation.Nonnull AiEditorToolsCallRequest aiEditorToolsCallRequest) throws ApiException {
    return this.aiEditorToolsCall(aiEditorToolsCallRequest, Collections.emptyMap());
  }


  /**
   * Call an editor tool
   * Executes one DocSpace tool on behalf of the document editor's AI plugin, server-side and under the caller's own credentials, so the browser never holds the transport. `name` has to be exactly one of the tools `GET api/2.0/ai/editor-tools/list` reports (surrounding whitespace is ignored, letter case is not); anything else, including a tool the editor is not allowed to reach, is refused with 400 before anything runs. The result is always returned as a string - a structured result is serialised - because the plugin relays it to the model verbatim. A tool that fails does so inside that string as an error payload rather than as an HTTP status, so check the content before trusting it. The knowledge search runs only over the rooms in `knowledgeRoomIds` - pass the same ones the catalogue was listed with; without them the tool is unknown here.
   *
   * REST API Reference for aiEditorToolsCall Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-call/
   *
   * @param aiEditorToolsCallRequest The tool to run: `name` from `GET api/2.0/ai/editor-tools/list`, `arguments` matching that tool's input schema, and an optional `entityId` for the room to run it in. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiEditorToolsCall200Response
   * @throws ApiException if fails to make API call
   */
  public AiEditorToolsCall200Response aiEditorToolsCall(@javax.annotation.Nonnull AiEditorToolsCallRequest aiEditorToolsCallRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiEditorToolsCallRequest;
    
    // verify the required parameter 'aiEditorToolsCallRequest' is set
    if (aiEditorToolsCallRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiEditorToolsCallRequest' when calling aiEditorToolsCall");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/editor-tools/call";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json", "text/plain"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<AiEditorToolsCall200Response> localVarReturnType = new TypeReference<AiEditorToolsCall200Response>() {};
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
   * List editor tools
   * Returns the catalogue of DocSpace tools the document editor's AI plugin may offer the model - the same composed set the DocSpace chat sees, minus the two web-search tools the editor already reaches through its own passthrough. `entityId` scopes the catalogue to a room, which decides the room-specific tools it contains. Each entry carries exactly four fields: the tool name, its description, its input schema, and whether calling it requires an approval dialog; nothing else is exposed, because the raw listings of system servers carry transport details that must not reach a browser. The approval flag follows the same policy the chat engine applies, and a read-only tool comes back needing none - execute a tool with `POST api/2.0/ai/editor-tools/call`, which accepts only the names this catalogue reports. `knowledgeRoomIds` names the Knowledge rooms the editor's chat has connected: with at least one of them readable by the caller, and vectorization set up on the portal, the catalogue carries the knowledge search scoped to those rooms, as the DocSpace chat's does for the knowledge bases of its round. `prompt` is the system-prompt fragment the tools ship for this catalogue, the one the DocSpace chat appends to its own system prompt - the knowledge search's instructions among them.
   *
   * REST API Reference for aiEditorToolsList Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-list/
   *
   * @param entityId Room the catalogue is scoped to. Left out for a portal-wide catalogue. (optional)
   * @param knowledgeRoomIds Knowledge rooms the editor's chat has connected, one parameter per room. With at least one Knowledge room the caller can read, and vectorization set up on the portal, the catalogue carries the knowledge search, scoped to those rooms. Values that are not positive integer ids are skipped, duplicates count once, and only the first 20 are read. (optional)
   * @return AiEditorToolsList200Response
   * @throws ApiException if fails to make API call
   */
  public AiEditorToolsList200Response aiEditorToolsList(@javax.annotation.Nullable String entityId, @javax.annotation.Nullable List<Integer> knowledgeRoomIds) throws ApiException {
    return this.aiEditorToolsList(entityId, knowledgeRoomIds, Collections.emptyMap());
  }


  /**
   * List editor tools
   * Returns the catalogue of DocSpace tools the document editor's AI plugin may offer the model - the same composed set the DocSpace chat sees, minus the two web-search tools the editor already reaches through its own passthrough. `entityId` scopes the catalogue to a room, which decides the room-specific tools it contains. Each entry carries exactly four fields: the tool name, its description, its input schema, and whether calling it requires an approval dialog; nothing else is exposed, because the raw listings of system servers carry transport details that must not reach a browser. The approval flag follows the same policy the chat engine applies, and a read-only tool comes back needing none - execute a tool with `POST api/2.0/ai/editor-tools/call`, which accepts only the names this catalogue reports. `knowledgeRoomIds` names the Knowledge rooms the editor's chat has connected: with at least one of them readable by the caller, and vectorization set up on the portal, the catalogue carries the knowledge search scoped to those rooms, as the DocSpace chat's does for the knowledge bases of its round. `prompt` is the system-prompt fragment the tools ship for this catalogue, the one the DocSpace chat appends to its own system prompt - the knowledge search's instructions among them.
   *
   * REST API Reference for aiEditorToolsList Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-editor-tools-list/
   *
   * @param entityId Room the catalogue is scoped to. Left out for a portal-wide catalogue. (optional)
   * @param knowledgeRoomIds Knowledge rooms the editor's chat has connected, one parameter per room. With at least one Knowledge room the caller can read, and vectorization set up on the portal, the catalogue carries the knowledge search, scoped to those rooms. Values that are not positive integer ids are skipped, duplicates count once, and only the first 20 are read. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiEditorToolsList200Response
   * @throws ApiException if fails to make API call
   */
  public AiEditorToolsList200Response aiEditorToolsList(@javax.annotation.Nullable String entityId, @javax.annotation.Nullable List<Integer> knowledgeRoomIds, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/editor-tools/list";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("entityId", entityId));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "knowledgeRoomIds", knowledgeRoomIds));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<AiEditorToolsList200Response> localVarReturnType = new TypeReference<AiEditorToolsList200Response>() {};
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
