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

import org.openapitools.client.model.AiErrorResponse;
import org.openapitools.client.model.AiSettingsGetDocumentAgent200Response;
import org.openapitools.client.model.AiSettingsGetPluginAgent200Response;
import org.openapitools.client.model.AiSettingsSetDocumentAgent200Response;
import org.openapitools.client.model.AiSettingsWrapper;
import org.openapitools.client.model.AiToolPermissionModeWrapper;
import org.openapitools.client.model.AiUserSettingsWrapper;
import org.openapitools.client.model.AiVectorizationSettingsWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SettingsApi extends BaseApi {

  public SettingsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SettingsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get AI settings
   * Reports the portal's AI configuration and whether AI is usable at all, which is the first call a client makes before offering any AI feature. It takes no parameters and is proxied unchanged to the DocSpace AI service, so the answer is that service's settings payload. Among other things it says whether the portal runs on the central AI gateway, which decides whether provider profiles can be edited here at all. This is a read-only operation.
   *
   * REST API Reference for aiSettingsGet Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get/
   *
   * @return AiSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSettingsWrapper aiSettingsGet() throws ApiException {
    return this.aiSettingsGet(Collections.emptyMap());
  }


  /**
   * Get AI settings
   * Reports the portal's AI configuration and whether AI is usable at all, which is the first call a client makes before offering any AI feature. It takes no parameters and is proxied unchanged to the DocSpace AI service, so the answer is that service's settings payload. Among other things it says whether the portal runs on the central AI gateway, which decides whether provider profiles can be edited here at all. This is a read-only operation.
   *
   * REST API Reference for aiSettingsGet Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiSettingsWrapper aiSettingsGet(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config";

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

    TypeReference<AiSettingsWrapper> localVarReturnType = new TypeReference<AiSettingsWrapper>() {};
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
   * Get the document agent settings
   * Returns the portal's document agent settings, as the Document Agent tab of the portal settings shows them: `enabled` (whether the `document_agent` tool is offered to the chat), `profileId` (the model profile its tasks run on, null for the chat's own model), `reasoning` (`default` for the model's own default, else `off`, `low`, `medium`, `high`, `max`), `maxToolCalls` and `maxFileBytes` (the limits of one task, at most the agent's own ceilings of 150 and 32 MiB), `taskLog` (whether every task leaves its full log as a file) and `taskLogFolderId` (where the logs go, null for next to the task's results). The settings are kept by the DocSpace AI service and proxied from it; a portal that never saved any gets the defaults, and a profile or a log folder that no longer exists comes back as null. Any member of the portal may read them, a guest may not.
   *
   * REST API Reference for aiSettingsGetDocumentAgent Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-document-agent/
   *
   * @return AiSettingsGetDocumentAgent200Response
   * @throws ApiException if fails to make API call
   */
  public AiSettingsGetDocumentAgent200Response aiSettingsGetDocumentAgent() throws ApiException {
    return this.aiSettingsGetDocumentAgent(Collections.emptyMap());
  }


  /**
   * Get the document agent settings
   * Returns the portal's document agent settings, as the Document Agent tab of the portal settings shows them: `enabled` (whether the `document_agent` tool is offered to the chat), `profileId` (the model profile its tasks run on, null for the chat's own model), `reasoning` (`default` for the model's own default, else `off`, `low`, `medium`, `high`, `max`), `maxToolCalls` and `maxFileBytes` (the limits of one task, at most the agent's own ceilings of 150 and 32 MiB), `taskLog` (whether every task leaves its full log as a file) and `taskLogFolderId` (where the logs go, null for next to the task's results). The settings are kept by the DocSpace AI service and proxied from it; a portal that never saved any gets the defaults, and a profile or a log folder that no longer exists comes back as null. Any member of the portal may read them, a guest may not.
   *
   * REST API Reference for aiSettingsGetDocumentAgent Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-document-agent/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSettingsGetDocumentAgent200Response
   * @throws ApiException if fails to make API call
   */
  public AiSettingsGetDocumentAgent200Response aiSettingsGetDocumentAgent(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/document-agent/settings";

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

    TypeReference<AiSettingsGetDocumentAgent200Response> localVarReturnType = new TypeReference<AiSettingsGetDocumentAgent200Response>() {};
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
   * Get the availability of the plugin agent
   * Reports whether the calling user can have a plugin built in the chat: `available` is true when the installation configures a plugin agent with its plugin skill and switches plugins and their upload on, and the caller is the portal owner or a DocSpace admin, who installs for the portal, or any other member but a Guest when the installation switches personal plugins on too and the portal does not limit the developer tools to admins, who installs for themselves alone. It is the same condition under which the chat offers the model its `plugin_agent` and `install_plugin` tools. No reason is given for a false: an installation without a plugin agent and a caller who may not use one answer alike. A client reads it before it offers to build a plugin.
   *
   * REST API Reference for aiSettingsGetPluginAgent Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-plugin-agent/
   *
   * @return AiSettingsGetPluginAgent200Response
   * @throws ApiException if fails to make API call
   */
  public AiSettingsGetPluginAgent200Response aiSettingsGetPluginAgent() throws ApiException {
    return this.aiSettingsGetPluginAgent(Collections.emptyMap());
  }


  /**
   * Get the availability of the plugin agent
   * Reports whether the calling user can have a plugin built in the chat: `available` is true when the installation configures a plugin agent with its plugin skill and switches plugins and their upload on, and the caller is the portal owner or a DocSpace admin, who installs for the portal, or any other member but a Guest when the installation switches personal plugins on too and the portal does not limit the developer tools to admins, who installs for themselves alone. It is the same condition under which the chat offers the model its `plugin_agent` and `install_plugin` tools. No reason is given for a false: an installation without a plugin agent and a caller who may not use one answer alike. A client reads it before it offers to build a plugin.
   *
   * REST API Reference for aiSettingsGetPluginAgent Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-plugin-agent/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSettingsGetPluginAgent200Response
   * @throws ApiException if fails to make API call
   */
  public AiSettingsGetPluginAgent200Response aiSettingsGetPluginAgent(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/plugin-agent";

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

    TypeReference<AiSettingsGetPluginAgent200Response> localVarReturnType = new TypeReference<AiSettingsGetPluginAgent200Response>() {};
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
   * Get the tool permission mode
   * Returns the calling user's tool permission mode as the DocSpace AI service spells it - `{ mode }` with the service's `ToolPermissionMode` enum (`Ask`, `Auto`, `Allow`), inside the service's `response` envelope, proxied unchanged. The chat reads the same value in its own spelling through `GET api/2.0/ai/preferences/get-tool-permission-mode`. This is a read-only operation.
   *
   * REST API Reference for aiSettingsGetToolMode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-tool-mode/
   *
   * @return AiToolPermissionModeWrapper
   * @throws ApiException if fails to make API call
   */
  public AiToolPermissionModeWrapper aiSettingsGetToolMode() throws ApiException {
    return this.aiSettingsGetToolMode(Collections.emptyMap());
  }


  /**
   * Get the tool permission mode
   * Returns the calling user's tool permission mode as the DocSpace AI service spells it - `{ mode }` with the service's `ToolPermissionMode` enum (`Ask`, `Auto`, `Allow`), inside the service's `response` envelope, proxied unchanged. The chat reads the same value in its own spelling through `GET api/2.0/ai/preferences/get-tool-permission-mode`. This is a read-only operation.
   *
   * REST API Reference for aiSettingsGetToolMode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-tool-mode/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AiToolPermissionModeWrapper
   * @throws ApiException if fails to make API call
   */
  public AiToolPermissionModeWrapper aiSettingsGetToolMode(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config/tool-mode";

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

    TypeReference<AiToolPermissionModeWrapper> localVarReturnType = new TypeReference<AiToolPermissionModeWrapper>() {};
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
   * Get user AI settings
   * Returns the AI settings of the calling user, as opposed to the portal-wide ones. It takes no parameters - the user is the authenticated caller, and there is no way to read somebody else's settings - and is proxied unchanged to the DocSpace AI service. Use `GET api/2.0/ai/config` for the portal-wide configuration. This is a read-only operation.
   *
   * REST API Reference for aiSettingsGetUser Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-user/
   *
   * @return AiUserSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiUserSettingsWrapper aiSettingsGetUser() throws ApiException {
    return this.aiSettingsGetUser(Collections.emptyMap());
  }


  /**
   * Get user AI settings
   * Returns the AI settings of the calling user, as opposed to the portal-wide ones. It takes no parameters - the user is the authenticated caller, and there is no way to read somebody else's settings - and is proxied unchanged to the DocSpace AI service. Use `GET api/2.0/ai/config` for the portal-wide configuration. This is a read-only operation.
   *
   * REST API Reference for aiSettingsGetUser Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-user/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AiUserSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiUserSettingsWrapper aiSettingsGetUser(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config/user";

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

    TypeReference<AiUserSettingsWrapper> localVarReturnType = new TypeReference<AiUserSettingsWrapper>() {};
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
   * Get vectorization settings
   * Returns the portal's vectorization settings - the embedding provider and the options used when portal content is indexed for retrieval. It takes no parameters and is proxied unchanged to the DocSpace AI service. Vectorization is a portal-wide setting, so there is no room-scoped form of it. Change it with `PUT api/2.0/ai/config/vectorization`.
   *
   * REST API Reference for aiSettingsGetVectorization Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-vectorization/
   *
   * @return AiVectorizationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiVectorizationSettingsWrapper aiSettingsGetVectorization() throws ApiException {
    return this.aiSettingsGetVectorization(Collections.emptyMap());
  }


  /**
   * Get vectorization settings
   * Returns the portal's vectorization settings - the embedding provider and the options used when portal content is indexed for retrieval. It takes no parameters and is proxied unchanged to the DocSpace AI service. Vectorization is a portal-wide setting, so there is no room-scoped form of it. Change it with `PUT api/2.0/ai/config/vectorization`.
   *
   * REST API Reference for aiSettingsGetVectorization Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-get-vectorization/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AiVectorizationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiVectorizationSettingsWrapper aiSettingsGetVectorization(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config/vectorization";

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

    TypeReference<AiVectorizationSettingsWrapper> localVarReturnType = new TypeReference<AiVectorizationSettingsWrapper>() {};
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
   * Set the document agent settings
   * Replaces the portal's document agent settings and returns the stored result. The whole object is required, every field as `GET api/2.0/ai/document-agent/settings` returns it; a limit above the agent's ceiling, an unknown reasoning level or a missing field is rejected rather than coerced. The DocSpace AI service stores them and checks the rest: the profile has to exist, and the log folder has to be a portal folder (not a third-party one, not in the trash) the caller may create files in. Only a portal administrator may write.
   *
   * REST API Reference for aiSettingsSetDocumentAgent Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-document-agent/
   *
   * @param aiSettingsSetDocumentAgentRequest The portal's document agent settings, every field required. Read the current one with `GET api/2.0/ai/document-agent/settings` and send it back changed. (required)
   * @return AiSettingsSetDocumentAgent200Response
   * @throws ApiException if fails to make API call
   */
  public AiSettingsSetDocumentAgent200Response aiSettingsSetDocumentAgent(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetDocumentAgentRequest) throws ApiException {
    return this.aiSettingsSetDocumentAgent(aiSettingsSetDocumentAgentRequest, Collections.emptyMap());
  }


  /**
   * Set the document agent settings
   * Replaces the portal's document agent settings and returns the stored result. The whole object is required, every field as `GET api/2.0/ai/document-agent/settings` returns it; a limit above the agent's ceiling, an unknown reasoning level or a missing field is rejected rather than coerced. The DocSpace AI service stores them and checks the rest: the profile has to exist, and the log folder has to be a portal folder (not a third-party one, not in the trash) the caller may create files in. Only a portal administrator may write.
   *
   * REST API Reference for aiSettingsSetDocumentAgent Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-document-agent/
   *
   * @param aiSettingsSetDocumentAgentRequest The portal's document agent settings, every field required. Read the current one with `GET api/2.0/ai/document-agent/settings` and send it back changed. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSettingsSetDocumentAgent200Response
   * @throws ApiException if fails to make API call
   */
  public AiSettingsSetDocumentAgent200Response aiSettingsSetDocumentAgent(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetDocumentAgentRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiSettingsSetDocumentAgentRequest;
    
    // verify the required parameter 'aiSettingsSetDocumentAgentRequest' is set
    if (aiSettingsSetDocumentAgentRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiSettingsSetDocumentAgentRequest' when calling aiSettingsSetDocumentAgent");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/document-agent/settings";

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

    TypeReference<AiSettingsSetDocumentAgent200Response> localVarReturnType = new TypeReference<AiSettingsSetDocumentAgent200Response>() {};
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
   * Set the tool permission mode
   * Stores the calling user's tool permission mode and returns the stored result. The body (`{ mode }`) is proxied unchanged to the DocSpace AI service, which rejects a value outside its `ToolPermissionMode` enum with 400; the answer is the stored mode inside the service's `response` envelope. The mode applies to every chat of the user in the portal.
   *
   * REST API Reference for aiSettingsSetToolMode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-tool-mode/
   *
   * @param aiSettingsSetToolModeRequest `{ mode }` with the AI service's `ToolPermissionMode` enum, proxied unchanged; the service rejects anything outside the enum. (required)
   * @return AiToolPermissionModeWrapper
   * @throws ApiException if fails to make API call
   */
  public AiToolPermissionModeWrapper aiSettingsSetToolMode(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetToolModeRequest) throws ApiException {
    return this.aiSettingsSetToolMode(aiSettingsSetToolModeRequest, Collections.emptyMap());
  }


  /**
   * Set the tool permission mode
   * Stores the calling user's tool permission mode and returns the stored result. The body (`{ mode }`) is proxied unchanged to the DocSpace AI service, which rejects a value outside its `ToolPermissionMode` enum with 400; the answer is the stored mode inside the service's `response` envelope. The mode applies to every chat of the user in the portal.
   *
   * REST API Reference for aiSettingsSetToolMode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-tool-mode/
   *
   * @param aiSettingsSetToolModeRequest `{ mode }` with the AI service's `ToolPermissionMode` enum, proxied unchanged; the service rejects anything outside the enum. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiToolPermissionModeWrapper
   * @throws ApiException if fails to make API call
   */
  public AiToolPermissionModeWrapper aiSettingsSetToolMode(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetToolModeRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiSettingsSetToolModeRequest;
    
    // verify the required parameter 'aiSettingsSetToolModeRequest' is set
    if (aiSettingsSetToolModeRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiSettingsSetToolModeRequest' when calling aiSettingsSetToolMode");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config/tool-mode";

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

    TypeReference<AiToolPermissionModeWrapper> localVarReturnType = new TypeReference<AiToolPermissionModeWrapper>() {};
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
   * Update user AI settings
   * Replaces the AI settings of the calling user and returns the stored result. `chatRecommendedModelVisible` is required and has to be a real boolean - a body the JSON parser cannot read, such as one sent as text/plain, used to arrive empty and answer 200 having stored nothing. The body is then proxied to the DocSpace AI service, which validates the rest, so a rejected value comes back with that service's verdict. Only the caller's own settings can be written. Portal-wide configuration is not touched by this operation.
   *
   * REST API Reference for aiSettingsSetUser Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-user/
   *
   * @param aiSettingsSetUserRequest The user's AI settings: `chatRecommendedModelVisible` as a boolean, required. Read the current one with `GET api/2.0/ai/config/user` and send it back changed. (required)
   * @return AiUserSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiUserSettingsWrapper aiSettingsSetUser(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetUserRequest) throws ApiException {
    return this.aiSettingsSetUser(aiSettingsSetUserRequest, Collections.emptyMap());
  }


  /**
   * Update user AI settings
   * Replaces the AI settings of the calling user and returns the stored result. `chatRecommendedModelVisible` is required and has to be a real boolean - a body the JSON parser cannot read, such as one sent as text/plain, used to arrive empty and answer 200 having stored nothing. The body is then proxied to the DocSpace AI service, which validates the rest, so a rejected value comes back with that service's verdict. Only the caller's own settings can be written. Portal-wide configuration is not touched by this operation.
   *
   * REST API Reference for aiSettingsSetUser Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-user/
   *
   * @param aiSettingsSetUserRequest The user's AI settings: `chatRecommendedModelVisible` as a boolean, required. Read the current one with `GET api/2.0/ai/config/user` and send it back changed. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiUserSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiUserSettingsWrapper aiSettingsSetUser(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetUserRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiSettingsSetUserRequest;
    
    // verify the required parameter 'aiSettingsSetUserRequest' is set
    if (aiSettingsSetUserRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiSettingsSetUserRequest' when calling aiSettingsSetUser");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config/user";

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

    TypeReference<AiUserSettingsWrapper> localVarReturnType = new TypeReference<AiUserSettingsWrapper>() {};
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
   * Update vectorization settings
   * Replaces the portal's vectorization settings and returns the stored result. The body is proxied unchanged to the DocSpace AI service, which validates it, so a rejected value is reported with that service's own verdict rather than being checked here. Changing the embedding provider does not re-index anything already indexed - start that separately with `POST api/2.0/ai/vectorization/tasks`. This is a portal-wide setting and requires the permissions the AI service demands for it.
   *
   * REST API Reference for aiSettingsSetVectorization Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-vectorization/
   *
   * @param aiSettingsSetVectorizationRequest The portal's vectorization settings, proxied unchanged to the DocSpace AI service, which owns and validates the shape. Read the current one with `GET api/2.0/ai/config/vectorization` and send it back changed. (required)
   * @return AiVectorizationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiVectorizationSettingsWrapper aiSettingsSetVectorization(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetVectorizationRequest) throws ApiException {
    return this.aiSettingsSetVectorization(aiSettingsSetVectorizationRequest, Collections.emptyMap());
  }


  /**
   * Update vectorization settings
   * Replaces the portal's vectorization settings and returns the stored result. The body is proxied unchanged to the DocSpace AI service, which validates it, so a rejected value is reported with that service's own verdict rather than being checked here. Changing the embedding provider does not re-index anything already indexed - start that separately with `POST api/2.0/ai/vectorization/tasks`. This is a portal-wide setting and requires the permissions the AI service demands for it.
   *
   * REST API Reference for aiSettingsSetVectorization Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-settings-set-vectorization/
   *
   * @param aiSettingsSetVectorizationRequest The portal's vectorization settings, proxied unchanged to the DocSpace AI service, which owns and validates the shape. Read the current one with `GET api/2.0/ai/config/vectorization` and send it back changed. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiVectorizationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AiVectorizationSettingsWrapper aiSettingsSetVectorization(@javax.annotation.Nonnull Map<String, Object> aiSettingsSetVectorizationRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiSettingsSetVectorizationRequest;
    
    // verify the required parameter 'aiSettingsSetVectorizationRequest' is set
    if (aiSettingsSetVectorizationRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiSettingsSetVectorizationRequest' when calling aiSettingsSetVectorization");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/config/vectorization";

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

    TypeReference<AiVectorizationSettingsWrapper> localVarReturnType = new TypeReference<AiVectorizationSettingsWrapper>() {};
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
      "application/json", "text/plain"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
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
