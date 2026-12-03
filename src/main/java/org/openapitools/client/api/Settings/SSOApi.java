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

package org.openapitools.client.api.Settings;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.SsoSettingsConstantsWrapper;
import org.openapitools.client.model.SsoSettingsRequestDto;
import org.openapitools.client.model.SsoSettingsWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SSOApi extends BaseApi {

  public SSOApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SSOApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get the default SSO settings
   * Returns the built-in SSO configuration that a portal starts from. It has empty identity provider fields,  the usual SAML values, and SSO turned off. The values are the same for every portal and do not depend on the  saved configuration. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins  have. Other callers get 403. If the plan of a cloud portal does not include SSO or SSO settings are hidden,  the call returns 402. The call is read-only. To create a configuration, fill in the identity provider entity  ID, sign-in URL, and certificates of the result. Then send it to `POST api/2.0/settings/ssov2`. To reset the  saved configuration to these values, use `DELETE api/2.0/settings/ssov2`.
   *
   * REST API Reference for getDefaultSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-default-sso-settings-v2/
   *
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper getDefaultSsoSettingsV2() throws ApiException {
    return this.getDefaultSsoSettingsV2(Collections.emptyMap());
  }


  /**
   * Get the default SSO settings
   * Returns the built-in SSO configuration that a portal starts from. It has empty identity provider fields,  the usual SAML values, and SSO turned off. The values are the same for every portal and do not depend on the  saved configuration. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins  have. Other callers get 403. If the plan of a cloud portal does not include SSO or SSO settings are hidden,  the call returns 402. The call is read-only. To create a configuration, fill in the identity provider entity  ID, sign-in URL, and certificates of the result. Then send it to `POST api/2.0/settings/ssov2`. To reset the  saved configuration to these values, use `DELETE api/2.0/settings/ssov2`.
   *
   * REST API Reference for getDefaultSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-default-sso-settings-v2/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper getDefaultSsoSettingsV2(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ssov2/default";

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

    TypeReference<SsoSettingsWrapper> localVarReturnType = new TypeReference<SsoSettingsWrapper>() {};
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
   * Get the SSO settings
   * Returns the SAML single sign-on (SSO) configuration of the portal. Anyone can call it without signing in.  An anonymous caller gets only `hideAuthPage`, and every other field is empty. This flag says if the sign-in  page hides the built-in login form. It is false if a cloud plan lacks SSO or SSO settings are hidden. A  signed-in caller gets the full configuration and needs the EditPortalSettings permission. The portal owner  and DocSpace admins have it. Other signed-in callers get 403. If a cloud plan lacks SSO or SSO settings are  hidden, the call returns 402 to a signed-in caller. The call is read-only. An empty  login label comes back as `Single Sign-on`. A null `enableSso` means that SSO is off. For a blank  configuration, use `GET api/2.0/settings/ssov2/default`. For the values that the SAML fields accept, use  `GET api/2.0/settings/ssov2/constants`.
   *
   * REST API Reference for getSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-sso-settings-v2/
   *
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper getSsoSettingsV2() throws ApiException {
    return this.getSsoSettingsV2(Collections.emptyMap());
  }


  /**
   * Get the SSO settings
   * Returns the SAML single sign-on (SSO) configuration of the portal. Anyone can call it without signing in.  An anonymous caller gets only `hideAuthPage`, and every other field is empty. This flag says if the sign-in  page hides the built-in login form. It is false if a cloud plan lacks SSO or SSO settings are hidden. A  signed-in caller gets the full configuration and needs the EditPortalSettings permission. The portal owner  and DocSpace admins have it. Other signed-in callers get 403. If a cloud plan lacks SSO or SSO settings are  hidden, the call returns 402 to a signed-in caller. The call is read-only. An empty  login label comes back as `Single Sign-on`. A null `enableSso` means that SSO is off. For a blank  configuration, use `GET api/2.0/settings/ssov2/default`. For the values that the SAML fields accept, use  `GET api/2.0/settings/ssov2/constants`.
   *
   * REST API Reference for getSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-sso-settings-v2/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper getSsoSettingsV2(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ssov2";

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

    TypeReference<SsoSettingsWrapper> localVarReturnType = new TypeReference<SsoSettingsWrapper>() {};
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
   * Get the SSO settings constants
   * Returns every value that the SAML fields of the SSO configuration accept, grouped by field. The groups are  name ID formats, bindings, signing and encryption algorithms, and certificate uses. Any signed-in user can  call it. The call is read-only. The values are SAML URNs and algorithm URIs, so copy them into the  configuration as they are. The save call `POST api/2.0/settings/ssov2` stores these fields without checks.  So a misspelled value fails only later, at sign-in. The list is the same for every portal and changes only  with a new release, so you can cache it. For a configuration with the usual values, use  `GET api/2.0/settings/ssov2/default`.
   *
   * REST API Reference for getSsoSettingsV2Constants Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-sso-settings-v2-constants/
   *
   * @return SsoSettingsConstantsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsConstantsWrapper getSsoSettingsV2Constants() throws ApiException {
    return this.getSsoSettingsV2Constants(Collections.emptyMap());
  }


  /**
   * Get the SSO settings constants
   * Returns every value that the SAML fields of the SSO configuration accept, grouped by field. The groups are  name ID formats, bindings, signing and encryption algorithms, and certificate uses. Any signed-in user can  call it. The call is read-only. The values are SAML URNs and algorithm URIs, so copy them into the  configuration as they are. The save call `POST api/2.0/settings/ssov2` stores these fields without checks.  So a misspelled value fails only later, at sign-in. The list is the same for every portal and changes only  with a new release, so you can cache it. For a configuration with the usual values, use  `GET api/2.0/settings/ssov2/default`.
   *
   * REST API Reference for getSsoSettingsV2Constants Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-sso-settings-v2-constants/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SsoSettingsConstantsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsConstantsWrapper getSsoSettingsV2Constants(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ssov2/constants";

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

    TypeReference<SsoSettingsConstantsWrapper> localVarReturnType = new TypeReference<SsoSettingsConstantsWrapper>() {};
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
   * Reset the SSO settings
   * Deletes the SAML SSO configuration of the portal and saves the built-in default one instead. It returns the  saved configuration, which matches `GET api/2.0/settings/ssov2/default`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If the plan of a cloud  portal does not include SSO or SSO settings are hidden, the call returns 402. The call cannot be undone, and  you can repeat it. It turns SSO off and deletes the identity provider addresses, certificates, attribute  mapping, and login label. It also unlinks every SSO account from the identity provider. These accounts  become ordinary portal accounts and keep their data and contacts. To keep a copy, first save the result of  `GET api/2.0/settings/ssov2`. To turn SSO off and keep the configuration, set `enableSso` to false in  `POST api/2.0/settings/ssov2`.
   *
   * REST API Reference for resetSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-sso-settings-v2/
   *
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper resetSsoSettingsV2() throws ApiException {
    return this.resetSsoSettingsV2(Collections.emptyMap());
  }


  /**
   * Reset the SSO settings
   * Deletes the SAML SSO configuration of the portal and saves the built-in default one instead. It returns the  saved configuration, which matches `GET api/2.0/settings/ssov2/default`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If the plan of a cloud  portal does not include SSO or SSO settings are hidden, the call returns 402. The call cannot be undone, and  you can repeat it. It turns SSO off and deletes the identity provider addresses, certificates, attribute  mapping, and login label. It also unlinks every SSO account from the identity provider. These accounts  become ordinary portal accounts and keep their data and contacts. To keep a copy, first save the result of  `GET api/2.0/settings/ssov2`. To turn SSO off and keep the configuration, set `enableSso` to false in  `POST api/2.0/settings/ssov2`.
   *
   * REST API Reference for resetSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-sso-settings-v2/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper resetSsoSettingsV2(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ssov2";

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

    TypeReference<SsoSettingsWrapper> localVarReturnType = new TypeReference<SsoSettingsWrapper>() {};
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
   * Save the SSO settings
   * Replaces the SAML SSO configuration of the portal with the JSON object in `serializeSettings`. It returns the  saved configuration. The object is a full configuration, not a patch. Left-out fields become empty. Start from  `GET api/2.0/settings/ssov2` or `GET api/2.0/settings/ssov2/default`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If a cloud plan lacks SSO  or SSO settings are hidden, the call returns 402. The call changes data, and you can repeat it with the same  body. It changes a `usersType` other than room admin (1), DocSpace admin (3), or user (4) to 4. It saves an  empty login label as `Single Sign-on` and cuts a longer one to 100 characters. If `enableSso` is false or  missing, the call unlinks every SSO account from the identity provider. These accounts become ordinary portal  accounts. Turning SSO back on does not link them again. The call returns 400 if `serializeSettings` is empty,  the JSON `null`, or not valid JSON. A value of the wrong type also returns 400. It also returns 400 if the  JSON lacks `idpSettings` or `fieldMapping`. An empty entity ID, sign-in URL, first name, last name, or email  mapping also returns 400. A sign-in or sign-out URL that is not an absolute http or https address also returns  400. Then the call saves nothing. For the values of the SAML fields, use  `GET api/2.0/settings/ssov2/constants`.
   *
   * REST API Reference for saveSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-sso-settings-v2/
   *
   * @param ssoSettingsRequestDto  (optional)
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper saveSsoSettingsV2(@javax.annotation.Nullable SsoSettingsRequestDto ssoSettingsRequestDto) throws ApiException {
    return this.saveSsoSettingsV2(ssoSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the SSO settings
   * Replaces the SAML SSO configuration of the portal with the JSON object in `serializeSettings`. It returns the  saved configuration. The object is a full configuration, not a patch. Left-out fields become empty. Start from  `GET api/2.0/settings/ssov2` or `GET api/2.0/settings/ssov2/default`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If a cloud plan lacks SSO  or SSO settings are hidden, the call returns 402. The call changes data, and you can repeat it with the same  body. It changes a `usersType` other than room admin (1), DocSpace admin (3), or user (4) to 4. It saves an  empty login label as `Single Sign-on` and cuts a longer one to 100 characters. If `enableSso` is false or  missing, the call unlinks every SSO account from the identity provider. These accounts become ordinary portal  accounts. Turning SSO back on does not link them again. The call returns 400 if `serializeSettings` is empty,  the JSON `null`, or not valid JSON. A value of the wrong type also returns 400. It also returns 400 if the  JSON lacks `idpSettings` or `fieldMapping`. An empty entity ID, sign-in URL, first name, last name, or email  mapping also returns 400. A sign-in or sign-out URL that is not an absolute http or https address also returns  400. Then the call saves nothing. For the values of the SAML fields, use  `GET api/2.0/settings/ssov2/constants`.
   *
   * REST API Reference for saveSsoSettingsV2 Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-sso-settings-v2/
   *
   * @param ssoSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return SsoSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SsoSettingsWrapper saveSsoSettingsV2(@javax.annotation.Nullable SsoSettingsRequestDto ssoSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = ssoSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ssov2";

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

    TypeReference<SsoSettingsWrapper> localVarReturnType = new TypeReference<SsoSettingsWrapper>() {};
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
