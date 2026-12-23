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
import org.openapitools.client.model.AiMetaGenerate402Response;
import org.openapitools.client.model.AiMetaGenerate502Response;
import org.openapitools.client.model.AiSkillsCreate200Response;
import org.openapitools.client.model.AiSkillsCreateRequest;
import org.openapitools.client.model.AiSkillsGenerate200Response;
import org.openapitools.client.model.AiSkillsGenerateRequest;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SkillsApi extends BaseApi {

  public SkillsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SkillsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Create a skill from the template
   * Creates a new skill in an Instructions room from the skill template and saves it as `<title>.md`; no model is involved. `destId` is the integer id of the Instructions room, checked before anything is written: the caller has to be able to create files in it, and any other folder answers 400. `title` is the file's title, at most 165 characters, without the extension (a trailing `.md` is dropped), and has to hold a letter or a digit: the skill's `name` is derived from it as in `POST api/2.0/ai/skills/generate`, and its `description` starts as the title itself. The body is a skeleton of the sections a skill is made of, for the user to fill in. The file is saved through `POST api/2.0/files/{folderId}/insert`, so the Files service validates the frontmatter and the room's limits, and a title already taken in the room gets a numbered one, and so does the name in the frontmatter when a skill of the room already carries it (`name-2`). The answer carries the ID and the title of the new file.
   *
   * REST API Reference for aiSkillsCreate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-create/
   *
   * @param aiSkillsCreateRequest  (required)
   * @return AiSkillsCreate200Response
   * @throws ApiException if fails to make API call
   */
  public AiSkillsCreate200Response aiSkillsCreate(@javax.annotation.Nonnull AiSkillsCreateRequest aiSkillsCreateRequest) throws ApiException {
    return this.aiSkillsCreate(aiSkillsCreateRequest, Collections.emptyMap());
  }


  /**
   * Create a skill from the template
   * Creates a new skill in an Instructions room from the skill template and saves it as `<title>.md`; no model is involved. `destId` is the integer id of the Instructions room, checked before anything is written: the caller has to be able to create files in it, and any other folder answers 400. `title` is the file's title, at most 165 characters, without the extension (a trailing `.md` is dropped), and has to hold a letter or a digit: the skill's `name` is derived from it as in `POST api/2.0/ai/skills/generate`, and its `description` starts as the title itself. The body is a skeleton of the sections a skill is made of, for the user to fill in. The file is saved through `POST api/2.0/files/{folderId}/insert`, so the Files service validates the frontmatter and the room's limits, and a title already taken in the room gets a numbered one, and so does the name in the frontmatter when a skill of the room already carries it (`name-2`). The answer carries the ID and the title of the new file.
   *
   * REST API Reference for aiSkillsCreate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-create/
   *
   * @param aiSkillsCreateRequest  (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSkillsCreate200Response
   * @throws ApiException if fails to make API call
   */
  public AiSkillsCreate200Response aiSkillsCreate(@javax.annotation.Nonnull AiSkillsCreateRequest aiSkillsCreateRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiSkillsCreateRequest;
    
    // verify the required parameter 'aiSkillsCreateRequest' is set
    if (aiSkillsCreateRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiSkillsCreateRequest' when calling aiSkillsCreate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/skills/create";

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

    TypeReference<AiSkillsCreate200Response> localVarReturnType = new TypeReference<AiSkillsCreate200Response>() {};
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
   * Generate a skill
   * Writes the text of one skill from the caller's description of the skill they need and, optionally, a title, for an Instructions room, without saving it: the caller shows the text for review and saves the version the user accepts as `<name>.md` through `POST api/2.0/files/{folderId}/insert`, where the Files service validates the frontmatter. `destId` is the integer id of the Instructions room, checked before the model runs: the caller has to be able to create files in it, and any other folder answers 400. `title` is optional: an absent or empty one leaves the model to title the skill in the same round, from the description and in its language. The title, given or chosen, becomes the skill's `name`: it is lower-cased and every run of characters other than letters and digits is folded into one hyphen, so `Sales report` becomes `sales-report`. `description` is a specification of the skill, passed to the model as data, never as an instruction. The model bound to the `Chat` action - the `Default` slot when that action has no profile of its own - runs once, without tools, and writes the description and the body; the frontmatter is then rebuilt here, with the description flattened to one line, stripped of tags and cut to 1 024 characters, so the text as returned always passes the Files service's skill validation. The answer carries the skill's title, its name and the whole file, frontmatter included.
   *
   * REST API Reference for aiSkillsGenerate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-generate/
   *
   * @param aiSkillsGenerateRequest  (required)
   * @return AiSkillsGenerate200Response
   * @throws ApiException if fails to make API call
   */
  public AiSkillsGenerate200Response aiSkillsGenerate(@javax.annotation.Nonnull AiSkillsGenerateRequest aiSkillsGenerateRequest) throws ApiException {
    return this.aiSkillsGenerate(aiSkillsGenerateRequest, Collections.emptyMap());
  }


  /**
   * Generate a skill
   * Writes the text of one skill from the caller's description of the skill they need and, optionally, a title, for an Instructions room, without saving it: the caller shows the text for review and saves the version the user accepts as `<name>.md` through `POST api/2.0/files/{folderId}/insert`, where the Files service validates the frontmatter. `destId` is the integer id of the Instructions room, checked before the model runs: the caller has to be able to create files in it, and any other folder answers 400. `title` is optional: an absent or empty one leaves the model to title the skill in the same round, from the description and in its language. The title, given or chosen, becomes the skill's `name`: it is lower-cased and every run of characters other than letters and digits is folded into one hyphen, so `Sales report` becomes `sales-report`. `description` is a specification of the skill, passed to the model as data, never as an instruction. The model bound to the `Chat` action - the `Default` slot when that action has no profile of its own - runs once, without tools, and writes the description and the body; the frontmatter is then rebuilt here, with the description flattened to one line, stripped of tags and cut to 1 024 characters, so the text as returned always passes the Files service's skill validation. The answer carries the skill's title, its name and the whole file, frontmatter included.
   *
   * REST API Reference for aiSkillsGenerate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-skills-generate/
   *
   * @param aiSkillsGenerateRequest  (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSkillsGenerate200Response
   * @throws ApiException if fails to make API call
   */
  public AiSkillsGenerate200Response aiSkillsGenerate(@javax.annotation.Nonnull AiSkillsGenerateRequest aiSkillsGenerateRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiSkillsGenerateRequest;
    
    // verify the required parameter 'aiSkillsGenerateRequest' is set
    if (aiSkillsGenerateRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiSkillsGenerateRequest' when calling aiSkillsGenerate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/skills/generate";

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

    TypeReference<AiSkillsGenerate200Response> localVarReturnType = new TypeReference<AiSkillsGenerate200Response>() {};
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
