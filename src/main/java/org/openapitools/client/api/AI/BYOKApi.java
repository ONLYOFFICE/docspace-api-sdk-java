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

import org.openapitools.client.model.AiByokKey;
import org.openapitools.client.model.AiByokKeyInput;
import org.openapitools.client.model.AiByokProvider;
import org.openapitools.client.model.AiErrorResponse;
import org.openapitools.client.model.AiSuccessResponse;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class BYOKApi extends BaseApi {

  public BYOKApi() {
    super(Configuration.getDefaultApiClient());
  }

  public BYOKApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Delete a BYOK key
   * 
   *
   * REST API Reference for aiByokKeysDelete Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-delete/
   *
   * @param id  (required)
   * @return AiSuccessResponse
   * @throws ApiException if fails to make API call
   */
  public AiSuccessResponse aiByokKeysDelete(@javax.annotation.Nonnull String id) throws ApiException {
    return this.aiByokKeysDelete(id, Collections.emptyMap());
  }


  /**
   * Delete a BYOK key
   * 
   *
   * REST API Reference for aiByokKeysDelete Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-delete/
   *
   * @param id  (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiSuccessResponse
   * @throws ApiException if fails to make API call
   */
  public AiSuccessResponse aiByokKeysDelete(@javax.annotation.Nonnull String id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling aiByokKeysDelete");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/byok/{id}"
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

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<AiSuccessResponse> localVarReturnType = new TypeReference<AiSuccessResponse>() {};
    return apiClient.invokeAPI(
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
        localVarReturnType
    );
  }

  /**
   * List BYOK keys
   * 
   *
   * REST API Reference for aiByokKeysList Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-list/
   *
   * @return List&lt;AiByokKey&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiByokKey> aiByokKeysList() throws ApiException {
    return this.aiByokKeysList(Collections.emptyMap());
  }


  /**
   * List BYOK keys
   * 
   *
   * REST API Reference for aiByokKeysList Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-list/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return List&lt;AiByokKey&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiByokKey> aiByokKeysList(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/byok";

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

    TypeReference<List<AiByokKey>> localVarReturnType = new TypeReference<List<AiByokKey>>() {};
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
   * Set a BYOK key
   * 
   *
   * REST API Reference for aiByokKeysSet Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-set/
   *
   * @param id  (required)
   * @param aiByokKeyInput  (required)
   * @return AiByokKey
   * @throws ApiException if fails to make API call
   */
  public AiByokKey aiByokKeysSet(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull AiByokKeyInput aiByokKeyInput) throws ApiException {
    return this.aiByokKeysSet(id, aiByokKeyInput, Collections.emptyMap());
  }


  /**
   * Set a BYOK key
   * 
   *
   * REST API Reference for aiByokKeysSet Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-keys-set/
   *
   * @param id  (required)
   * @param aiByokKeyInput  (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return AiByokKey
   * @throws ApiException if fails to make API call
   */
  public AiByokKey aiByokKeysSet(@javax.annotation.Nonnull String id, @javax.annotation.Nonnull AiByokKeyInput aiByokKeyInput, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = aiByokKeyInput;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling aiByokKeysSet");
    }
    
    // verify the required parameter 'aiByokKeyInput' is set
    if (aiByokKeyInput == null) {
      throw new ApiException(400, "Missing the required parameter 'aiByokKeyInput' when calling aiByokKeysSet");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/byok/{id}"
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
      "application/json", "text/plain"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "application/json"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "cookieAuth", "bearerAuth" };

    TypeReference<AiByokKey> localVarReturnType = new TypeReference<AiByokKey>() {};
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
   * List BYOK providers
   * 
   *
   * REST API Reference for aiByokProviders Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-providers/
   *
   * @return List&lt;AiByokProvider&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiByokProvider> aiByokProviders() throws ApiException {
    return this.aiByokProviders(Collections.emptyMap());
  }


  /**
   * List BYOK providers
   * 
   *
   * REST API Reference for aiByokProviders Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/ai-byok-providers/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return List&lt;AiByokProvider&gt;
   * @throws ApiException if fails to make API call
   */
  public List<AiByokProvider> aiByokProviders(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/ai/byok/providers";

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

    TypeReference<List<AiByokProvider>> localVarReturnType = new TypeReference<List<AiByokProvider>>() {};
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
