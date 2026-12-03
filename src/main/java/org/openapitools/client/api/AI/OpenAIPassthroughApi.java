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
import org.openapitools.client.model.AiOpenaiChatCompletions400Response;
import org.openapitools.client.model.AiOpenaiImagesGenerations403Response;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class OpenAIPassthroughApi extends BaseApi {

  public OpenAIPassthroughApi() {
    super(Configuration.getDefaultApiClient());
  }

  public OpenAIPassthroughApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * OpenAI chat completions passthrough
   * OpenAI-compatible chat completions for the document editor's AI plugin. The profile is resolved server-side, its credentials are attached, and the body is forwarded to the provider as sent - the payload is owned by the plugin's SDK on one end and the provider on the other - with two exceptions: a JSON body which names no `model` gets the profile's model filled in (a `model` the body carries wins), and for a profile of the ONLYOFFICE provider a `metadata` object naming the entry the round is billed to is added, and a streaming body of up to 2 MB that carries no prompt-cache breakpoints gets them placed in its `messages`. The provider's 4xx answers are relayed with their status and body, so a 429 and the provider's own error envelope surface as they stand; a 5xx from the provider or from the hop in front of it is not relayed - the server log names its status, not its body, and the call answers a fixed 502 envelope. That holds while the status line is still to be sent. A request with `stream: true` whose provider has sent no headers 10 seconds after the request arrived is answered 200 as an event stream kept alive with comment lines; whatever the provider answers after that other than a stream - a 4xx, a 5xx, no answer at all - arrives as one error event of that stream, a 4xx with the provider's own envelope and anything else with a generic one. A client disconnect cancels the provider call.
   *
   * REST API Reference for aiOpenaiChatCompletions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-openai-chat-completions/
   *
   * @param profileId The AI provider profile identifier. (required)
   * @param aiOpenaiChatCompletionsRequest An OpenAI Chat Completions request, forwarded to the provider as sent. The shape is the provider's, not this API's, so consult the provider's own reference. The credentials come from the profile in the path and must not be sent here; the profile's model is used when the body names none, and a `model` in the body takes precedence. For a profile of the ONLYOFFICE provider the service adds `metadata` and, to a streaming body, prompt-cache breakpoints. (required)
   * @return Map&lt;String, Object&gt;
   * @throws ApiException if fails to make API call
   */
  public Map<String, Object> aiOpenaiChatCompletions(@javax.annotation.Nonnull String profileId, @javax.annotation.Nonnull Map<String, Object> aiOpenaiChatCompletionsRequest) throws ApiException {
    return this.aiOpenaiChatCompletions(profileId, aiOpenaiChatCompletionsRequest, Collections.emptyMap());
  }


  /**
   * OpenAI chat completions passthrough
   * OpenAI-compatible chat completions for the document editor's AI plugin. The profile is resolved server-side, its credentials are attached, and the body is forwarded to the provider as sent - the payload is owned by the plugin's SDK on one end and the provider on the other - with two exceptions: a JSON body which names no `model` gets the profile's model filled in (a `model` the body carries wins), and for a profile of the ONLYOFFICE provider a `metadata` object naming the entry the round is billed to is added, and a streaming body of up to 2 MB that carries no prompt-cache breakpoints gets them placed in its `messages`. The provider's 4xx answers are relayed with their status and body, so a 429 and the provider's own error envelope surface as they stand; a 5xx from the provider or from the hop in front of it is not relayed - the server log names its status, not its body, and the call answers a fixed 502 envelope. That holds while the status line is still to be sent. A request with `stream: true` whose provider has sent no headers 10 seconds after the request arrived is answered 200 as an event stream kept alive with comment lines; whatever the provider answers after that other than a stream - a 4xx, a 5xx, no answer at all - arrives as one error event of that stream, a 4xx with the provider's own envelope and anything else with a generic one. A client disconnect cancels the provider call.
   *
   * REST API Reference for aiOpenaiChatCompletions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-openai-chat-completions/
   *
   * @param profileId The AI provider profile identifier. (required)
   * @param aiOpenaiChatCompletionsRequest An OpenAI Chat Completions request, forwarded to the provider as sent. The shape is the provider's, not this API's, so consult the provider's own reference. The credentials come from the profile in the path and must not be sent here; the profile's model is used when the body names none, and a `model` in the body takes precedence. For a profile of the ONLYOFFICE provider the service adds `metadata` and, to a streaming body, prompt-cache breakpoints. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return Map&lt;String, Object&gt;
   * @throws ApiException if fails to make API call
   */
  public Map<String, Object> aiOpenaiChatCompletions(@javax.annotation.Nonnull String profileId, @javax.annotation.Nonnull Map<String, Object> aiOpenaiChatCompletionsRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiOpenaiChatCompletionsRequest;
    
    // verify the required parameter 'profileId' is set
    if (profileId == null) {
      throw new ApiException(400, "Missing the required parameter 'profileId' when calling aiOpenaiChatCompletions");
    }
    
    // verify the required parameter 'aiOpenaiChatCompletionsRequest' is set
    if (aiOpenaiChatCompletionsRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiOpenaiChatCompletionsRequest' when calling aiOpenaiChatCompletions");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/openai/{profileId}/v1/chat/completions"
      .replaceAll("\\{" + "profileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(profileId)));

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

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<Map<String, Object>> localVarReturnType = new TypeReference<Map<String, Object>>() {};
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
   * OpenAI image generation passthrough
   * OpenAI-compatible image generation for the document editor's AI plugin, working as the chat-completions passthrough does: the profile named by `profileId` is resolved server-side, its credentials are attached, and the body reaches the provider as sent, except that a profile of the ONLYOFFICE provider gets a `metadata` object naming the entry the request is billed to added to a JSON body. The documented OpenAI fields are checked first - a body sent as JSON has to be a JSON object, `prompt` a non-empty string, `n` a positive integer, `model`, `size`, `quality`, `style` and `response_format` strings when present - and a body failing that answers 400 instead of whatever the provider would have made of it; fields outside that set are passed on untouched. The provider's 4xx status and body are relayed, so its 429 and its own error envelope surface as they stand; a 5xx is replaced by a fixed 502 envelope with only its status named in the server log. That holds while the status line is still to be sent: when the provider has sent no headers 20 seconds after the request arrived, the call answers 200 with a JSON content type and whitespace that keeps the connection alive, and the outcome follows in the body - the provider's own body for a 2xx or a 4xx, the fixed error envelope for a 5xx or a provider that could not be reached - so a client has to read `error` from a 200 as well. A body larger than this route accepts is refused before it is forwarded, and so is a body sent as JSON that is larger than 2 MB: the documented fields of such a body are not checked, so it is not relayed either. A client disconnect aborts the provider call.
   *
   * REST API Reference for aiOpenaiImagesGenerations Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-openai-images-generations/
   *
   * @param profileId The AI provider profile identifier. (required)
   * @param aiOpenaiImagesGenerationsRequest An OpenAI image-generation request, forwarded to the provider as sent once its documented fields pass a type check. The shape is the provider's, not this API's, and the credentials come from the profile in the path. For a profile of the ONLYOFFICE provider the service adds `metadata` to a JSON body. (required)
   * @return Map&lt;String, Object&gt;
   * @throws ApiException if fails to make API call
   */
  public Map<String, Object> aiOpenaiImagesGenerations(@javax.annotation.Nonnull String profileId, @javax.annotation.Nonnull Map<String, Object> aiOpenaiImagesGenerationsRequest) throws ApiException {
    return this.aiOpenaiImagesGenerations(profileId, aiOpenaiImagesGenerationsRequest, Collections.emptyMap());
  }


  /**
   * OpenAI image generation passthrough
   * OpenAI-compatible image generation for the document editor's AI plugin, working as the chat-completions passthrough does: the profile named by `profileId` is resolved server-side, its credentials are attached, and the body reaches the provider as sent, except that a profile of the ONLYOFFICE provider gets a `metadata` object naming the entry the request is billed to added to a JSON body. The documented OpenAI fields are checked first - a body sent as JSON has to be a JSON object, `prompt` a non-empty string, `n` a positive integer, `model`, `size`, `quality`, `style` and `response_format` strings when present - and a body failing that answers 400 instead of whatever the provider would have made of it; fields outside that set are passed on untouched. The provider's 4xx status and body are relayed, so its 429 and its own error envelope surface as they stand; a 5xx is replaced by a fixed 502 envelope with only its status named in the server log. That holds while the status line is still to be sent: when the provider has sent no headers 20 seconds after the request arrived, the call answers 200 with a JSON content type and whitespace that keeps the connection alive, and the outcome follows in the body - the provider's own body for a 2xx or a 4xx, the fixed error envelope for a 5xx or a provider that could not be reached - so a client has to read `error` from a 200 as well. A body larger than this route accepts is refused before it is forwarded, and so is a body sent as JSON that is larger than 2 MB: the documented fields of such a body are not checked, so it is not relayed either. A client disconnect aborts the provider call.
   *
   * REST API Reference for aiOpenaiImagesGenerations Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-openai-images-generations/
   *
   * @param profileId The AI provider profile identifier. (required)
   * @param aiOpenaiImagesGenerationsRequest An OpenAI image-generation request, forwarded to the provider as sent once its documented fields pass a type check. The shape is the provider's, not this API's, and the credentials come from the profile in the path. For a profile of the ONLYOFFICE provider the service adds `metadata` to a JSON body. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return Map&lt;String, Object&gt;
   * @throws ApiException if fails to make API call
   */
  public Map<String, Object> aiOpenaiImagesGenerations(@javax.annotation.Nonnull String profileId, @javax.annotation.Nonnull Map<String, Object> aiOpenaiImagesGenerationsRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiOpenaiImagesGenerationsRequest;
    
    // verify the required parameter 'profileId' is set
    if (profileId == null) {
      throw new ApiException(400, "Missing the required parameter 'profileId' when calling aiOpenaiImagesGenerations");
    }
    
    // verify the required parameter 'aiOpenaiImagesGenerationsRequest' is set
    if (aiOpenaiImagesGenerationsRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'aiOpenaiImagesGenerationsRequest' when calling aiOpenaiImagesGenerations");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/openai/{profileId}/v1/images/generations"
      .replaceAll("\\{" + "profileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(profileId)));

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

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<Map<String, Object>> localVarReturnType = new TypeReference<Map<String, Object>>() {};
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
