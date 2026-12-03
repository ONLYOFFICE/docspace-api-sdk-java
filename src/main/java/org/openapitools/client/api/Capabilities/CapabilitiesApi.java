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

package org.openapitools.client.api.Capabilities;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.CapabilitiesWrapper;
import org.openapitools.client.model.ErrorApiResponse;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class CapabilitiesApi extends BaseApi {

  public CapabilitiesApi() {
    super(Configuration.getDefaultApiClient());
  }

  public CapabilitiesApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get portal capabilities
   * Returns the portal sign-in methods: LDAP, external identity providers, SAML single sign-on, and the built-in  identity server. A login app calls it before the user signs in. Anyone can call it without signing  in. It also works while the portal is not paid. The call is read-only. Only the `providers` list depends on  the caller. Its order follows the country of the caller's IP address. On a server installation, mobile apps  do not get Facebook and Apple ID in it. If the portal cannot read the settings of a method, it reports the  method as off. The call still succeeds. The answer holds no settings of these methods. To read them, use  `GET api/2.0/settings/ssov2` and `GET api/2.0/settings/authservice`. Both need the EditPortalSettings  permission, which the portal owner and DocSpace admins have.
   *
   * REST API Reference for getPortalCapabilities Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-capabilities/
   *
   * @return CapabilitiesWrapper
   * @throws ApiException if fails to make API call
   */
  public CapabilitiesWrapper getPortalCapabilities() throws ApiException {
    return this.getPortalCapabilities(Collections.emptyMap());
  }


  /**
   * Get portal capabilities
   * Returns the portal sign-in methods: LDAP, external identity providers, SAML single sign-on, and the built-in  identity server. A login app calls it before the user signs in. Anyone can call it without signing  in. It also works while the portal is not paid. The call is read-only. Only the `providers` list depends on  the caller. Its order follows the country of the caller's IP address. On a server installation, mobile apps  do not get Facebook and Apple ID in it. If the portal cannot read the settings of a method, it reports the  method as off. The call still succeeds. The answer holds no settings of these methods. To read them, use  `GET api/2.0/settings/ssov2` and `GET api/2.0/settings/authservice`. Both need the EditPortalSettings  permission, which the portal owner and DocSpace admins have.
   *
   * REST API Reference for getPortalCapabilities Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-capabilities/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return CapabilitiesWrapper
   * @throws ApiException if fails to make API call
   */
  public CapabilitiesWrapper getPortalCapabilities(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/capabilities";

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

    TypeReference<CapabilitiesWrapper> localVarReturnType = new TypeReference<CapabilitiesWrapper>() {};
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
