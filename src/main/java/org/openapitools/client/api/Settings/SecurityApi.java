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

import org.openapitools.client.model.BooleanWrapper;
import org.openapitools.client.model.EmployeeArrayWrapper;
import org.openapitools.client.model.EnabledModuleArrayWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.PasswordSettingsRequestDto;
import org.openapitools.client.model.PasswordSettingsWrapper;
import org.openapitools.client.model.ProductAdministratorWrapper;
import org.openapitools.client.model.SecurityArrayWrapper;
import org.openapitools.client.model.SecurityRequestDto;
import java.util.UUID;
import org.openapitools.client.model.WebItemSecurityRequestDto;
import org.openapitools.client.model.WebItemsSecurityRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SecurityApi extends BaseApi {

  public SecurityApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SecurityApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get enabled modules
   * Returns the portal modules that the calling user can open now. Each entry has the product class name in `id` and  the display name in `title`. Both values are HTML-encoded. Any signed-in user can call it. The call is read-only  and takes no parameters. The list depends on the caller. It leaves out hidden modules, modules whose access rules  exclude the caller, and nested sub-modules. Entries follow the portal's own module order, not the alphabet. An  empty list means the installation registers no such modules. This is the normal case on DocSpace, not an error.  The `id` values are class names, not module GUIDs. Do not pass them to `GET api/2.0/settings/security/{id}`.
   *
   * REST API Reference for getEnabledModules Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-enabled-modules/
   *
   * @return EnabledModuleArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EnabledModuleArrayWrapper getEnabledModules() throws ApiException {
    return this.getEnabledModules(Collections.emptyMap());
  }


  /**
   * Get enabled modules
   * Returns the portal modules that the calling user can open now. Each entry has the product class name in `id` and  the display name in `title`. Both values are HTML-encoded. Any signed-in user can call it. The call is read-only  and takes no parameters. The list depends on the caller. It leaves out hidden modules, modules whose access rules  exclude the caller, and nested sub-modules. Entries follow the portal's own module order, not the alphabet. An  empty list means the installation registers no such modules. This is the normal case on DocSpace, not an error.  The `id` values are class names, not module GUIDs. Do not pass them to `GET api/2.0/settings/security/{id}`.
   *
   * REST API Reference for getEnabledModules Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-enabled-modules/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return EnabledModuleArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EnabledModuleArrayWrapper getEnabledModules(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/modules";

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

    TypeReference<EnabledModuleArrayWrapper> localVarReturnType = new TypeReference<EnabledModuleArrayWrapper>() {};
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
   * Check product administrator
   * Returns whether one user administers one portal module. The answer repeats `productId` and `userId` and adds the  `administrator` flag. The all-zero `productId` asks about the whole portal. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The  flag is `true` if the user is in the DocSpace admin group or in the module group. So a DocSpace admin is an  administrator of every module. Unknown user or module IDs give `false`, not an error. So `false` does not prove  that the user exists. The flag comes only from group membership and does not show whether the module is available.  To check that, use `GET api/2.0/settings/security/{id}`. To list all administrators of a module, use  `GET api/2.0/settings/security/administrator/{productId}`. To change the role, use  `PUT api/2.0/settings/security/administrator`.
   *
   * REST API Reference for getIsProductAdministrator Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-product-administrator/
   *
   * @param productId The module being asked about, by module GUID. The all-zero GUID asks about the portal itself rather than a  single module. (required)
   * @param userId The account being asked about, by portal user ID. An ID that names no account is answered as a plain negative  rather than a failure, so a negative answer does not prove the account exists. (required)
   * @return ProductAdministratorWrapper
   * @throws ApiException if fails to make API call
   */
  public ProductAdministratorWrapper getIsProductAdministrator(@javax.annotation.Nonnull UUID productId, @javax.annotation.Nonnull UUID userId) throws ApiException {
    return this.getIsProductAdministrator(productId, userId, Collections.emptyMap());
  }


  /**
   * Check product administrator
   * Returns whether one user administers one portal module. The answer repeats `productId` and `userId` and adds the  `administrator` flag. The all-zero `productId` asks about the whole portal. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The  flag is `true` if the user is in the DocSpace admin group or in the module group. So a DocSpace admin is an  administrator of every module. Unknown user or module IDs give `false`, not an error. So `false` does not prove  that the user exists. The flag comes only from group membership and does not show whether the module is available.  To check that, use `GET api/2.0/settings/security/{id}`. To list all administrators of a module, use  `GET api/2.0/settings/security/administrator/{productId}`. To change the role, use  `PUT api/2.0/settings/security/administrator`.
   *
   * REST API Reference for getIsProductAdministrator Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-product-administrator/
   *
   * @param productId The module being asked about, by module GUID. The all-zero GUID asks about the portal itself rather than a  single module. (required)
   * @param userId The account being asked about, by portal user ID. An ID that names no account is answered as a plain negative  rather than a failure, so a negative answer does not prove the account exists. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return ProductAdministratorWrapper
   * @throws ApiException if fails to make API call
   */
  public ProductAdministratorWrapper getIsProductAdministrator(@javax.annotation.Nonnull UUID productId, @javax.annotation.Nonnull UUID userId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'productId' is set
    if (productId == null) {
      throw new ApiException(400, "Missing the required parameter 'productId' when calling getIsProductAdministrator");
    }
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling getIsProductAdministrator");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/administrator";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("productId", productId));
    localVarQueryParams.addAll(apiClient.parameterToPair("userId", userId));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<ProductAdministratorWrapper> localVarReturnType = new TypeReference<ProductAdministratorWrapper>() {};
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
   * Get password settings
   * Returns the password policy of the portal. It has the minimum length and the flags that require an uppercase  letter, a digit, and a special symbol. It also has regular expressions to check a password before sending it. Any  signed-in user can call it. A request signed with the confirmation token from an emailed link also works. So an  invited user or a user who resets a password can check the new password. The call works even if the portal payment  is overdue. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified` value of an earlier  answer. If the policy has not changed since then, the call returns 304 with an empty body. A portal that nobody  configured requires 8 characters with all three flags off. The portal also refuses passwords over 30 characters,  and the answer does not show this limit. To change the policy, use `PUT api/2.0/settings/security/password`.
   *
   * REST API Reference for getPasswordSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-password-settings/
   *
   * @return PasswordSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public PasswordSettingsWrapper getPasswordSettings() throws ApiException {
    return this.getPasswordSettings(Collections.emptyMap());
  }


  /**
   * Get password settings
   * Returns the password policy of the portal. It has the minimum length and the flags that require an uppercase  letter, a digit, and a special symbol. It also has regular expressions to check a password before sending it. Any  signed-in user can call it. A request signed with the confirmation token from an emailed link also works. So an  invited user or a user who resets a password can check the new password. The call works even if the portal payment  is overdue. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified` value of an earlier  answer. If the policy has not changed since then, the call returns 304 with an empty body. A portal that nobody  configured requires 8 characters with all three flags off. The portal also refuses passwords over 30 characters,  and the answer does not show this limit. To change the policy, use `PUT api/2.0/settings/security/password`.
   *
   * REST API Reference for getPasswordSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-password-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return PasswordSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public PasswordSettingsWrapper getPasswordSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/password";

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

    TypeReference<PasswordSettingsWrapper> localVarReturnType = new TypeReference<PasswordSettingsWrapper>() {};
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
   * Get product administrators
   * Returns the users who administer the portal module with the GUID `productId`. The all-zero GUID means the whole  portal. Then the list covers the DocSpace admin group and every product group, and it includes the portal owner.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. If `productId` names no group, the call returns an empty list. Entries come in  group order, with the DocSpace admin group first. A user who is in several of these groups appears once per group.  The list has no paging and no filter. To check one user against one module, use  `GET api/2.0/settings/security/administrator`. To add or remove an administrator, use  `PUT api/2.0/settings/security/administrator`.
   *
   * REST API Reference for getProductAdministrators Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-product-administrators/
   *
   * @param productId The module the operation acts on, by module GUID. The all-zero GUID stands for the portal itself rather than  for a single module, and a GUID that names no module group is answered with an empty result instead of a  failure. (required)
   * @return EmployeeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeArrayWrapper getProductAdministrators(@javax.annotation.Nonnull UUID productId) throws ApiException {
    return this.getProductAdministrators(productId, Collections.emptyMap());
  }


  /**
   * Get product administrators
   * Returns the users who administer the portal module with the GUID `productId`. The all-zero GUID means the whole  portal. Then the list covers the DocSpace admin group and every product group, and it includes the portal owner.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. If `productId` names no group, the call returns an empty list. Entries come in  group order, with the DocSpace admin group first. A user who is in several of these groups appears once per group.  The list has no paging and no filter. To check one user against one module, use  `GET api/2.0/settings/security/administrator`. To add or remove an administrator, use  `PUT api/2.0/settings/security/administrator`.
   *
   * REST API Reference for getProductAdministrators Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-product-administrators/
   *
   * @param productId The module the operation acts on, by module GUID. The all-zero GUID stands for the portal itself rather than  for a single module, and a GUID that names no module group is answered with an empty result instead of a  failure. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeArrayWrapper getProductAdministrators(@javax.annotation.Nonnull UUID productId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'productId' is set
    if (productId == null) {
      throw new ApiException(400, "Missing the required parameter 'productId' when calling getProductAdministrators");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/administrator/{productId}"
      .replaceAll("\\{" + "productId" + "\\}", apiClient.escapeString(apiClient.parameterToString(productId)));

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

    TypeReference<EmployeeArrayWrapper> localVarReturnType = new TypeReference<EmployeeArrayWrapper>() {};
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
   * Check module availability
   * Returns whether the calling user can open the portal module with the GUID `id`. The answer is a single boolean.  Any signed-in user can call it. The call is read-only, and the answer depends on the caller. The value `true`  means the module is registered and visible, and the caller may read it. The value `false` covers all other cases:  an unknown module, a hidden module, or a caller outside the allow-list. So `false` does not tell these cases  apart, and an unknown `id` is not an error. A value that is not a GUID does not match the route. To read the  allow-list, use `GET api/2.0/settings/security`. To list the modules the caller can open, use  `GET api/2.0/settings/security/modules`. To change access, use `PUT api/2.0/settings/security`.
   *
   * REST API Reference for getWebItemSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-item-security-info/
   *
   * @param id The identifier of the object the operation acts on, as the listing operation of that kind of object reports  it. It has to match the shape the route declares - a GUID where the route is typed as one - since a value of  another shape does not match the route at all and is answered as not found. (required)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getWebItemSecurityInfo(@javax.annotation.Nonnull UUID id) throws ApiException {
    return this.getWebItemSecurityInfo(id, Collections.emptyMap());
  }


  /**
   * Check module availability
   * Returns whether the calling user can open the portal module with the GUID `id`. The answer is a single boolean.  Any signed-in user can call it. The call is read-only, and the answer depends on the caller. The value `true`  means the module is registered and visible, and the caller may read it. The value `false` covers all other cases:  an unknown module, a hidden module, or a caller outside the allow-list. So `false` does not tell these cases  apart, and an unknown `id` is not an error. A value that is not a GUID does not match the route. To read the  allow-list, use `GET api/2.0/settings/security`. To list the modules the caller can open, use  `GET api/2.0/settings/security/modules`. To change access, use `PUT api/2.0/settings/security`.
   *
   * REST API Reference for getWebItemSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-item-security-info/
   *
   * @param id The identifier of the object the operation acts on, as the listing operation of that kind of object reports  it. It has to match the shape the route declares - a GUID where the route is typed as one - since a value of  another shape does not match the route at all and is answered as not found. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getWebItemSecurityInfo(@javax.annotation.Nonnull UUID id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getWebItemSecurityInfo");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/{id}"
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

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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
   * Get module access settings
   * Returns the access rules of portal modules, one entry per GUID in `ids`. Entries follow the order of `ids`. Each  entry says whether the module is enabled and which groups and users may open it. Without `ids`, the call reports  every module the portal registers. DocSpace registers none, so the list is then empty. Any signed-in user can call  it. The call is read-only. If an `ids` value is not a GUID, the call returns 400. A module that nobody configured  has `enabled` set to `false`. The `users` list leaves out users the caller cannot see. So two callers can get  different lists for one module. The `isSubItem` flag is `true` for a module nested under another module. To change  the rules, use `PUT api/2.0/settings/security`.
   *
   * REST API Reference for getWebItemSettingsSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-item-settings-security-info/
   *
   * @param ids The modules to report on, each given as a GUID and sent as a repeated query value. An entry that is not a  GUID fails the whole request as invalid. Leaving the list out asks about every module registered in the  portal, which on a DocSpace installation is none, so the answer is then empty rather than complete. (optional)
   * @return SecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public SecurityArrayWrapper getWebItemSettingsSecurityInfo(@javax.annotation.Nullable List<String> ids) throws ApiException {
    return this.getWebItemSettingsSecurityInfo(ids, Collections.emptyMap());
  }


  /**
   * Get module access settings
   * Returns the access rules of portal modules, one entry per GUID in `ids`. Entries follow the order of `ids`. Each  entry says whether the module is enabled and which groups and users may open it. Without `ids`, the call reports  every module the portal registers. DocSpace registers none, so the list is then empty. Any signed-in user can call  it. The call is read-only. If an `ids` value is not a GUID, the call returns 400. A module that nobody configured  has `enabled` set to `false`. The `users` list leaves out users the caller cannot see. So two callers can get  different lists for one module. The `isSubItem` flag is `true` for a module nested under another module. To change  the rules, use `PUT api/2.0/settings/security`.
   *
   * REST API Reference for getWebItemSettingsSecurityInfo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-item-settings-security-info/
   *
   * @param ids The modules to report on, each given as a GUID and sent as a repeated query value. An entry that is not a  GUID fails the whole request as invalid. Leaving the list out asks about every module registered in the  portal, which on a DocSpace installation is none, so the answer is then empty rather than complete. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return SecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public SecurityArrayWrapper getWebItemSettingsSecurityInfo(@javax.annotation.Nullable List<String> ids, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "ids", ids));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<SecurityArrayWrapper> localVarReturnType = new TypeReference<SecurityArrayWrapper>() {};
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
   * Set access to modules in bulk
   * Turns several portal modules on or off in one call. Each `items` entry has a module GUID in `key` and the enabled  flag in `value`. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call also returns 403 on an open portal, where everyone is admitted. The call changes  data, and you can repeat it with the same body. If a module is listed twice, the call applies only its first  entry. The body has no list of users and groups. Turning a product module on restores its last list of users and  groups. In all other cases, the call allows or denies the module for everyone. To change that list, use  `PUT api/2.0/settings/security`. If the body cannot be read or a `key` is not a GUID, the call returns 400. It  returns the resulting rules of the listed modules in the shape of `GET api/2.0/settings/security`.
   *
   * REST API Reference for setAccessToWebItems Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-access-to-web-items/
   *
   * @param webItemsSecurityRequestDto  (optional)
   * @return SecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public SecurityArrayWrapper setAccessToWebItems(@javax.annotation.Nullable WebItemsSecurityRequestDto webItemsSecurityRequestDto) throws ApiException {
    return this.setAccessToWebItems(webItemsSecurityRequestDto, Collections.emptyMap());
  }


  /**
   * Set access to modules in bulk
   * Turns several portal modules on or off in one call. Each `items` entry has a module GUID in `key` and the enabled  flag in `value`. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call also returns 403 on an open portal, where everyone is admitted. The call changes  data, and you can repeat it with the same body. If a module is listed twice, the call applies only its first  entry. The body has no list of users and groups. Turning a product module on restores its last list of users and  groups. In all other cases, the call allows or denies the module for everyone. To change that list, use  `PUT api/2.0/settings/security`. If the body cannot be read or a `key` is not a GUID, the call returns 400. It  returns the resulting rules of the listed modules in the shape of `GET api/2.0/settings/security`.
   *
   * REST API Reference for setAccessToWebItems Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-access-to-web-items/
   *
   * @param webItemsSecurityRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return SecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public SecurityArrayWrapper setAccessToWebItems(@javax.annotation.Nullable WebItemsSecurityRequestDto webItemsSecurityRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = webItemsSecurityRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/access";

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

    TypeReference<SecurityArrayWrapper> localVarReturnType = new TypeReference<SecurityArrayWrapper>() {};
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
   * Set product administrator
   * Adds a portal member to the administrators of one module, or removes the member, by the `administrator` flag.  The all-zero `productId` means the DocSpace admin role for the whole portal. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. Only the portal owner can  grant the DocSpace admin role or take any role away from a DocSpace admin. Other callers get 403 for these  changes. On a free cloud plan, the call returns 402. Promoting a guest or a user takes a paid seat. If no paid  seat is left, the call returns 402. It also returns 402 for a promotion that takes a paid seat if the tariff is  restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Removing the DocSpace admin role also removes  the member from every product group. The call changes data immediately, and you can repeat it with the same  body. It never creates a user, so invite the member first. If the body cannot be read or has no `productId` or  `userId`, the call returns 400. The call returns the identifiers and the flag as sent. To check membership, use  `GET api/2.0/settings/security/administrator`.
   *
   * REST API Reference for setProductAdministrator Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-product-administrator/
   *
   * @param securityRequestDto  (optional)
   * @return ProductAdministratorWrapper
   * @throws ApiException if fails to make API call
   */
  public ProductAdministratorWrapper setProductAdministrator(@javax.annotation.Nullable SecurityRequestDto securityRequestDto) throws ApiException {
    return this.setProductAdministrator(securityRequestDto, Collections.emptyMap());
  }


  /**
   * Set product administrator
   * Adds a portal member to the administrators of one module, or removes the member, by the `administrator` flag.  The all-zero `productId` means the DocSpace admin role for the whole portal. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. Only the portal owner can  grant the DocSpace admin role or take any role away from a DocSpace admin. Other callers get 403 for these  changes. On a free cloud plan, the call returns 402. Promoting a guest or a user takes a paid seat. If no paid  seat is left, the call returns 402. It also returns 402 for a promotion that takes a paid seat if the tariff is  restricted, as `restricted` of `GET api/2.0/portal/tariff` shows. Removing the DocSpace admin role also removes  the member from every product group. The call changes data immediately, and you can repeat it with the same  body. It never creates a user, so invite the member first. If the body cannot be read or has no `productId` or  `userId`, the call returns 400. The call returns the identifiers and the flag as sent. To check membership, use  `GET api/2.0/settings/security/administrator`.
   *
   * REST API Reference for setProductAdministrator Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-product-administrator/
   *
   * @param securityRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return ProductAdministratorWrapper
   * @throws ApiException if fails to make API call
   */
  public ProductAdministratorWrapper setProductAdministrator(@javax.annotation.Nullable SecurityRequestDto securityRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = securityRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/administrator";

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

    TypeReference<ProductAdministratorWrapper> localVarReturnType = new TypeReference<ProductAdministratorWrapper>() {};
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
   * Set module access
   * Replaces the access rule of one portal module. The rule says whether the module may be opened, and for which users  and groups. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call also returns 403 on an open portal, where everyone is admitted. The call changes data,  and you can repeat it with the same body. It deletes the stored subjects instead of adding to them. So send the  full list of subjects every time. If `subjects` is left out, `enabled` applies to everyone. An empty `subjects`  array gives access to everyone, whatever `enabled` says. The call returns 400 if the body cannot be read, has no  `id`, or `id` is not a GUID. It returns the resulting rule as a list with one entry, in the shape of  `GET api/2.0/settings/security`. To switch several modules in one call, use  `PUT api/2.0/settings/security/access`.
   *
   * REST API Reference for setWebItemSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-web-item-security/
   *
   * @param webItemSecurityRequestDto  (optional)
   * @return SecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public SecurityArrayWrapper setWebItemSecurity(@javax.annotation.Nullable WebItemSecurityRequestDto webItemSecurityRequestDto) throws ApiException {
    return this.setWebItemSecurity(webItemSecurityRequestDto, Collections.emptyMap());
  }


  /**
   * Set module access
   * Replaces the access rule of one portal module. The rule says whether the module may be opened, and for which users  and groups. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call also returns 403 on an open portal, where everyone is admitted. The call changes data,  and you can repeat it with the same body. It deletes the stored subjects instead of adding to them. So send the  full list of subjects every time. If `subjects` is left out, `enabled` applies to everyone. An empty `subjects`  array gives access to everyone, whatever `enabled` says. The call returns 400 if the body cannot be read, has no  `id`, or `id` is not a GUID. It returns the resulting rule as a list with one entry, in the shape of  `GET api/2.0/settings/security`. To switch several modules in one call, use  `PUT api/2.0/settings/security/access`.
   *
   * REST API Reference for setWebItemSecurity Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-web-item-security/
   *
   * @param webItemSecurityRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return SecurityArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public SecurityArrayWrapper setWebItemSecurity(@javax.annotation.Nullable WebItemSecurityRequestDto webItemSecurityRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = webItemSecurityRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security";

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

    TypeReference<SecurityArrayWrapper> localVarReturnType = new TypeReference<SecurityArrayWrapper>() {};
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
   * Update password settings
   * Updates the password policy of the portal with `minLength`, `upperCase`, `digits`, and `specSymbols`. The call  replaces all four values, and a flag left out of the body is stored as `false`. So first read the policy with  `GET api/2.0/settings/security/password`. Then send it back with your change. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and you  can repeat it with the same body. The new policy applies only to passwords set after this call. Existing passwords  keep working, and nobody is asked to change them. The call returns 400 if the body cannot be read, `minLength` is  missing, or `minLength` is out of range. It returns the stored policy with its regular expressions.
   *
   * REST API Reference for updatePasswordSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-password-settings/
   *
   * @param passwordSettingsRequestDto  (optional)
   * @return PasswordSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public PasswordSettingsWrapper updatePasswordSettings(@javax.annotation.Nullable PasswordSettingsRequestDto passwordSettingsRequestDto) throws ApiException {
    return this.updatePasswordSettings(passwordSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Update password settings
   * Updates the password policy of the portal with `minLength`, `upperCase`, `digits`, and `specSymbols`. The call  replaces all four values, and a flag left out of the body is stored as `false`. So first read the policy with  `GET api/2.0/settings/security/password`. Then send it back with your change. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data, and you  can repeat it with the same body. The new policy applies only to passwords set after this call. Existing passwords  keep working, and nobody is asked to change them. The call returns 400 if the body cannot be read, `minLength` is  missing, or `minLength` is out of range. It returns the stored policy with its regular expressions.
   *
   * REST API Reference for updatePasswordSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-password-settings/
   *
   * @param passwordSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PasswordSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public PasswordSettingsWrapper updatePasswordSettings(@javax.annotation.Nullable PasswordSettingsRequestDto passwordSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = passwordSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/security/password";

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

    TypeReference<PasswordSettingsWrapper> localVarReturnType = new TypeReference<PasswordSettingsWrapper>() {};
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
