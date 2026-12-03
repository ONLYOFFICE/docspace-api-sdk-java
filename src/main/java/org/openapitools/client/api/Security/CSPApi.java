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

package org.openapitools.client.api.Security;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.CspRequestDto;
import org.openapitools.client.model.CspWrapper;
import org.openapitools.client.model.ErrorApiResponse;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class CSPApi extends BaseApi {

  public CSPApi() {
    super(Configuration.getDefaultApiClient());
  }

  public CSPApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Configure CSP settings
   * Replaces the list of external domains that the Content Security Policy of the portal trusts. It returns the  stored list and the policy header of the portal. It also returns the value for the page of a private item's  link. Send the complete list in `domains`. An empty or omitted list restores the built-in policy of the portal.  Every domain becomes an allowed source for scripts, styles, images, fonts, frames, media, and connections.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call changes data for the whole portal, and you can repeat it with the same body. The call returns 400  for an unreadable body, an invalid address, or an entry with non-ASCII characters. It then saves nothing. It  also returns 403 if the built header is larger than the installation allows, 15 KB by default. To read the  current policy, use `GET api/2.0/security/csp`.
   *
   * REST API Reference for configureCsp Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-csp/
   *
   * @param cspRequestDto  (optional)
   * @return CspWrapper
   * @throws ApiException if fails to make API call
   */
  public CspWrapper configureCsp(@javax.annotation.Nullable CspRequestDto cspRequestDto) throws ApiException {
    return this.configureCsp(cspRequestDto, Collections.emptyMap());
  }


  /**
   * Configure CSP settings
   * Replaces the list of external domains that the Content Security Policy of the portal trusts. It returns the  stored list and the policy header of the portal. It also returns the value for the page of a private item's  link. Send the complete list in `domains`. An empty or omitted list restores the built-in policy of the portal.  Every domain becomes an allowed source for scripts, styles, images, fonts, frames, media, and connections.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call changes data for the whole portal, and you can repeat it with the same body. The call returns 400  for an unreadable body, an invalid address, or an entry with non-ASCII characters. It then saves nothing. It  also returns 403 if the built header is larger than the installation allows, 15 KB by default. To read the  current policy, use `GET api/2.0/security/csp`.
   *
   * REST API Reference for configureCsp Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-csp/
   *
   * @param cspRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return CspWrapper
   * @throws ApiException if fails to make API call
   */
  public CspWrapper configureCsp(@javax.annotation.Nullable CspRequestDto cspRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = cspRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/csp";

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

    TypeReference<CspWrapper> localVarReturnType = new TypeReference<CspWrapper>() {};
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
   * Get CSP settings
   * Returns the Content Security Policy of the portal, with the allowed external domains and the full header  value. It also returns `privateLinkHeader`. That narrower value is for the page of a private item's link.  Anyone can call it without signing in, from any origin. The call is read-only. To skip an unchanged  policy, send the `Last-Modified` value of an earlier answer in `If-Modified-Since`. Send the value exactly  as you got it. If the policy has not changed since then, the call returns 304 with an empty body. With the  `asc_personal_csp` cookie, a signed-in member's header also allows their enabled personal plugins' domains.  A personal plugin that a portal or installation-wide plugin shadows adds no domains. A header that would  grow too large keeps the portal's domains only. A member with the cookie and personal domains never gets  304. Newly loaded pages may get a member's earlier header for up to a day. A re-cached portal header over  the size limit returns 403. The `domains` field and `privateLinkHeader` stay the portal's. The list call  `GET api/2.0/settings/webplugins` without `personal` sets or clears the cookie. Calls with `personal` to  `POST api/2.0/settings/webplugins` and to `PUT` or `DELETE api/2.0/settings/webplugins/{name}` do the same.  To change the allowed domains, use `POST api/2.0/security/csp`, which requires the EditPortalSettings  permission.
   *
   * REST API Reference for getCspSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-csp-settings/
   *
   * @return CspWrapper
   * @throws ApiException if fails to make API call
   */
  public CspWrapper getCspSettings() throws ApiException {
    return this.getCspSettings(Collections.emptyMap());
  }


  /**
   * Get CSP settings
   * Returns the Content Security Policy of the portal, with the allowed external domains and the full header  value. It also returns `privateLinkHeader`. That narrower value is for the page of a private item's link.  Anyone can call it without signing in, from any origin. The call is read-only. To skip an unchanged  policy, send the `Last-Modified` value of an earlier answer in `If-Modified-Since`. Send the value exactly  as you got it. If the policy has not changed since then, the call returns 304 with an empty body. With the  `asc_personal_csp` cookie, a signed-in member's header also allows their enabled personal plugins' domains.  A personal plugin that a portal or installation-wide plugin shadows adds no domains. A header that would  grow too large keeps the portal's domains only. A member with the cookie and personal domains never gets  304. Newly loaded pages may get a member's earlier header for up to a day. A re-cached portal header over  the size limit returns 403. The `domains` field and `privateLinkHeader` stay the portal's. The list call  `GET api/2.0/settings/webplugins` without `personal` sets or clears the cookie. Calls with `personal` to  `POST api/2.0/settings/webplugins` and to `PUT` or `DELETE api/2.0/settings/webplugins/{name}` do the same.  To change the allowed domains, use `POST api/2.0/security/csp`, which requires the EditPortalSettings  permission.
   *
   * REST API Reference for getCspSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-csp-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return CspWrapper
   * @throws ApiException if fails to make API call
   */
  public CspWrapper getCspSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/csp";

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

    TypeReference<CspWrapper> localVarReturnType = new TypeReference<CspWrapper>() {};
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
