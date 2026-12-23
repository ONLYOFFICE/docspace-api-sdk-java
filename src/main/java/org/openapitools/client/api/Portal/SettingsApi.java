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

package org.openapitools.client.api.Portal;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StringWrapper;
import org.openapitools.client.model.TenantWrapper;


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
   * Restore a portal
   * Makes a deactivated portal active again, so its users can sign in. Sign the request with the confirmation  token from the second link of the email that `POST api/2.0/portal/suspend` sends. An ordinary sign-in token  does not work here. The call changes data, and you can repeat it. An active portal stays active. The call  returns no data. To check the result, read `status` from `GET api/2.0/portal`. The call cannot bring back a  deleted portal.
   *
   * REST API Reference for continuePortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/continue-portal/
   *
   * @throws ApiException if fails to make API call
   */
  public void continuePortal() throws ApiException {
    this.continuePortal(Collections.emptyMap());
  }


  /**
   * Restore a portal
   * Makes a deactivated portal active again, so its users can sign in. Sign the request with the confirmation  token from the second link of the email that `POST api/2.0/portal/suspend` sends. An ordinary sign-in token  does not work here. The call changes data, and you can repeat it. An active portal stays active. The call  returns no data. To check the result, read `status` from `GET api/2.0/portal`. The call cannot bring back a  deleted portal.
   *
   * REST API Reference for continuePortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/continue-portal/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void continuePortal(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/continue";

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

    apiClient.invokeAPI(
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
        null
    );
  }

  /**
   * Delete a portal
   * Deletes the portal with its rooms, files, accounts, settings, and OAuth apps. Its domain then stops serving  the portal. Sign the request with the confirmation token from the email that `POST api/2.0/portal/delete`  sends. The call also checks that the token belongs to the portal owner. Other callers get 403, including an  ordinary sign-in token. The call cannot be undone, and no operation restores the portal. To keep the content,  first start a backup with `POST api/2.0/backup/startbackup`. The call also works while the portal is unpaid.  Do not repeat it. The portal emails the owner a confirmation. The call returns the absolute URL of a feedback  form to send the owner to. To deactivate the portal instead, use `POST api/2.0/portal/suspend`. On a server  installation, you cannot delete the last space. Spaces with limited access do not count. For the last space,  the call returns 400. If the OAuth service refuses to delete the OAuth apps of the portal, the call returns 403.  If it fails, the call returns 502. In both cases the call keeps the portal.
   *
   * REST API Reference for deletePortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper deletePortal() throws ApiException {
    return this.deletePortal(Collections.emptyMap());
  }


  /**
   * Delete a portal
   * Deletes the portal with its rooms, files, accounts, settings, and OAuth apps. Its domain then stops serving  the portal. Sign the request with the confirmation token from the email that `POST api/2.0/portal/delete`  sends. The call also checks that the token belongs to the portal owner. Other callers get 403, including an  ordinary sign-in token. The call cannot be undone, and no operation restores the portal. To keep the content,  first start a backup with `POST api/2.0/backup/startbackup`. The call also works while the portal is unpaid.  Do not repeat it. The portal emails the owner a confirmation. The call returns the absolute URL of a feedback  form to send the owner to. To deactivate the portal instead, use `POST api/2.0/portal/suspend`. On a server  installation, you cannot delete the last space. Spaces with limited access do not count. For the last space,  the call returns 400. If the OAuth service refuses to delete the OAuth apps of the portal, the call returns 403.  If it fails, the call returns 502. In both cases the call keeps the portal.
   *
   * REST API Reference for deletePortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper deletePortal(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/delete";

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

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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
   * Get portal information
   * Returns the record of the current portal, with its name, alias, owner, language, time zone, status, and dates.  Any signed-in user can call it, including a guest. A caller with the EditPortalSettings permission, which the  portal owner and DocSpace admins have, gets the full record. Other callers get an object with only `tenantId`  filled. So check `tenantAlias` for null first. The call is read-only and also works while the portal is  unpaid. To read the portal settings, use `GET api/2.0/settings`. To read the tariff and the quota, use  `GET api/2.0/portal/tariff` and `GET api/2.0/portal/quota`.
   *
   * REST API Reference for getPortalInformation Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-information/
   *
   * @return TenantWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantWrapper getPortalInformation() throws ApiException {
    return this.getPortalInformation(Collections.emptyMap());
  }


  /**
   * Get portal information
   * Returns the record of the current portal, with its name, alias, owner, language, time zone, status, and dates.  Any signed-in user can call it, including a guest. A caller with the EditPortalSettings permission, which the  portal owner and DocSpace admins have, gets the full record. Other callers get an object with only `tenantId`  filled. So check `tenantAlias` for null first. The call is read-only and also works while the portal is  unpaid. To read the portal settings, use `GET api/2.0/settings`. To read the tariff and the quota, use  `GET api/2.0/portal/tariff` and `GET api/2.0/portal/quota`.
   *
   * REST API Reference for getPortalInformation Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-information/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantWrapper getPortalInformation(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal";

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

    TypeReference<TenantWrapper> localVarReturnType = new TypeReference<TenantWrapper>() {};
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
   * Get a path to the portal
   * Returns the absolute URL of a path on the portal, with the scheme, the current domain, and the virtual root.  Any signed-in user can call it, including a guest. The call is read-only. It does not check the path or the  access of the caller to it. An empty `virtualPath` returns the portal root. The call adds a path that starts  with `/` to the root and resolves `~/` against the virtual root. It returns a value that starts with  `http://`, `https://`, or `mailto:` unchanged. The answer is a JSON string. It has the current domain, so  after a rename the call returns the new domain.
   *
   * REST API Reference for getPortalPath Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-path/
   *
   * @param virtualPath The path to resolve. It is taken as it is: an omitted or empty value yields the portal root, a value starting  with `/` is appended to that root, a value starting with `~/` is resolved against the virtual root, and one  that already begins with `http://`, `https://` or `mailto:` is handed back unchanged. Nothing checks that the  path exists or that the caller may open it. (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getPortalPath(@javax.annotation.Nullable String virtualPath) throws ApiException {
    return this.getPortalPath(virtualPath, Collections.emptyMap());
  }


  /**
   * Get a path to the portal
   * Returns the absolute URL of a path on the portal, with the scheme, the current domain, and the virtual root.  Any signed-in user can call it, including a guest. The call is read-only. It does not check the path or the  access of the caller to it. An empty `virtualPath` returns the portal root. The call adds a path that starts  with `/` to the root and resolves `~/` against the virtual root. It returns a value that starts with  `http://`, `https://`, or `mailto:` unchanged. The answer is a JSON string. It has the current domain, so  after a rename the call returns the new domain.
   *
   * REST API Reference for getPortalPath Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-path/
   *
   * @param virtualPath The path to resolve. It is taken as it is: an omitted or empty value yields the portal root, a value starting  with `/` is appended to that root, a value starting with `~/` is resolved against the virtual root, and one  that already begins with `http://`, `https://` or `mailto:` is handed back unchanged. Nothing checks that the  path exists or that the caller may open it. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getPortalPath(@javax.annotation.Nullable String virtualPath, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/path";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("virtualPath", virtualPath));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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
   * Send removal instructions
   * Sends the portal owner an email with the link that deletes the portal. This call does not change the portal.  Only the portal owner can call it. Other callers get 403, including a DocSpace admin. The call also works while  the portal is unpaid. By default, a repeated call within 10 minutes of the email sends nothing and returns 200.  A later call sends a new email, and the links of earlier emails keep working for 7 days by default. If the  portal has payments and is not on trial, the email also warns that the subscription stops renewing. The link  signs `DELETE api/2.0/portal/delete`, which deletes the portal and cannot be undone. To deactivate the portal  instead, use `POST api/2.0/portal/suspend`. On a server installation, you cannot delete the last space. Spaces  with limited access do not count. For the last space, the call returns 400.
   *
   * REST API Reference for sendDeleteInstructions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-delete-instructions/
   *
   * @throws ApiException if fails to make API call
   */
  public void sendDeleteInstructions() throws ApiException {
    this.sendDeleteInstructions(Collections.emptyMap());
  }


  /**
   * Send removal instructions
   * Sends the portal owner an email with the link that deletes the portal. This call does not change the portal.  Only the portal owner can call it. Other callers get 403, including a DocSpace admin. The call also works while  the portal is unpaid. By default, a repeated call within 10 minutes of the email sends nothing and returns 200.  A later call sends a new email, and the links of earlier emails keep working for 7 days by default. If the  portal has payments and is not on trial, the email also warns that the subscription stops renewing. The link  signs `DELETE api/2.0/portal/delete`, which deletes the portal and cannot be undone. To deactivate the portal  instead, use `POST api/2.0/portal/suspend`. On a server installation, you cannot delete the last space. Spaces  with limited access do not count. For the last space, the call returns 400.
   *
   * REST API Reference for sendDeleteInstructions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-delete-instructions/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void sendDeleteInstructions(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/delete";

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
   * Send suspension instructions
   * Sends the portal owner an email with the links that deactivate the portal and make it active again. This call  does not change the portal. Only the portal owner can call it. Other callers get 403, including a DocSpace  admin. The call also works while the portal is unpaid. By default, a repeated call within 10 minutes of the  email sends nothing and returns 200. A later call sends a new email, and the links of earlier emails keep  working. The first link signs `PUT api/2.0/portal/suspend`, and the second signs `PUT api/2.0/portal/continue`.  By default, the first link works for 7 days, and the second never expires. To delete the portal instead, use  `POST api/2.0/portal/delete`. On a server installation, you cannot deactivate the last space. Spaces with  limited access do not count. For the last space, the call returns 400.
   *
   * REST API Reference for sendSuspendInstructions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-suspend-instructions/
   *
   * @throws ApiException if fails to make API call
   */
  public void sendSuspendInstructions() throws ApiException {
    this.sendSuspendInstructions(Collections.emptyMap());
  }


  /**
   * Send suspension instructions
   * Sends the portal owner an email with the links that deactivate the portal and make it active again. This call  does not change the portal. Only the portal owner can call it. Other callers get 403, including a DocSpace  admin. The call also works while the portal is unpaid. By default, a repeated call within 10 minutes of the  email sends nothing and returns 200. A later call sends a new email, and the links of earlier emails keep  working. The first link signs `PUT api/2.0/portal/suspend`, and the second signs `PUT api/2.0/portal/continue`.  By default, the first link works for 7 days, and the second never expires. To delete the portal instead, use  `POST api/2.0/portal/delete`. On a server installation, you cannot deactivate the last space. Spaces with  limited access do not count. For the last space, the call returns 400.
   *
   * REST API Reference for sendSuspendInstructions Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-suspend-instructions/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void sendSuspendInstructions(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/suspend";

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
   * Deactivate a portal
   * Deactivates the portal. Its users can no longer work in it, and its rooms, files, and accounts stay. Sign the  request with the confirmation token from the first link of the email that `POST api/2.0/portal/suspend` sends.  The call also checks that the token belongs to the portal owner. Other callers get 403, including an ordinary  sign-in token. The call changes data. After it, the portal returns 404 for most calls, and a repeated call also  returns 404. To make the portal active again, use `PUT api/2.0/portal/continue` with the second link of the  email. To delete the portal for good, use `DELETE api/2.0/portal/delete`. On a server installation, you cannot  deactivate the last space. Spaces with limited access do not count. For the last space, the call returns 400.
   *
   * REST API Reference for suspendPortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/suspend-portal/
   *
   * @throws ApiException if fails to make API call
   */
  public void suspendPortal() throws ApiException {
    this.suspendPortal(Collections.emptyMap());
  }


  /**
   * Deactivate a portal
   * Deactivates the portal. Its users can no longer work in it, and its rooms, files, and accounts stay. Sign the  request with the confirmation token from the first link of the email that `POST api/2.0/portal/suspend` sends.  The call also checks that the token belongs to the portal owner. Other callers get 403, including an ordinary  sign-in token. The call changes data. After it, the portal returns 404 for most calls, and a repeated call also  returns 404. To make the portal active again, use `PUT api/2.0/portal/continue` with the second link of the  email. To delete the portal for good, use `DELETE api/2.0/portal/delete`. On a server installation, you cannot  deactivate the last space. Spaces with limited access do not count. For the last space, the call returns 400.
   *
   * REST API Reference for suspendPortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/suspend-portal/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void suspendPortal(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/suspend";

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

    apiClient.invokeAPI(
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
        null
    );
  }

  /**
   * Unblock a portal
   * Unblocks the portal after the retention policy blocked it for a long time without use. Its users can then sign  in again. Sign the request with the confirmation token from the unblocking link in the retention email to the  owner. An ordinary sign-in token gets 403. The call changes data and makes the portal active. It also restarts  the retention count. A repeated call returns 401. It also returns 401 for an invalid link, an earlier block's  link, or a portal that is not blocked. The call returns no data. To check the status, read `tenantStatus` from  `GET api/2.0/settings`, which a blocked portal still answers. A lapsed paid tariff stays unpaid, so renew it  next. The emails of a free portal have no such link, and support unblocks it. The call does not bring back a  deleted portal or one that its owner deactivated. To make a deactivated portal active, use  `PUT api/2.0/portal/continue`.
   *
   * REST API Reference for unblockPortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unblock-portal/
   *
   * @throws ApiException if fails to make API call
   */
  public void unblockPortal() throws ApiException {
    this.unblockPortal(Collections.emptyMap());
  }


  /**
   * Unblock a portal
   * Unblocks the portal after the retention policy blocked it for a long time without use. Its users can then sign  in again. Sign the request with the confirmation token from the unblocking link in the retention email to the  owner. An ordinary sign-in token gets 403. The call changes data and makes the portal active. It also restarts  the retention count. A repeated call returns 401. It also returns 401 for an invalid link, an earlier block's  link, or a portal that is not blocked. The call returns no data. To check the status, read `tenantStatus` from  `GET api/2.0/settings`, which a blocked portal still answers. A lapsed paid tariff stays unpaid, so renew it  next. The emails of a free portal have no such link, and support unblocks it. The call does not bring back a  deleted portal or one that its owner deactivated. To make a deactivated portal active, use  `PUT api/2.0/portal/continue`.
   *
   * REST API Reference for unblockPortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unblock-portal/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void unblockPortal(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/unblock";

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

    apiClient.invokeAPI(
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
