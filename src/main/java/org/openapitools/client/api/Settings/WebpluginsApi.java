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
import org.openapitools.client.model.MemberWebPluginArrayWrapper;
import org.openapitools.client.model.MemberWebPluginWrapper;
import org.openapitools.client.model.SetMemberWebPluginRequest;
import java.util.UUID;
import org.openapitools.client.model.WebPluginArrayWrapper;
import org.openapitools.client.model.WebPluginRequest;
import org.openapitools.client.model.WebPluginWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class WebpluginsApi extends BaseApi {

  public WebpluginsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public WebpluginsApi(ApiClient apiClient) {
    super(apiClient);
  }

  private String fields;

  /**
   * Specifies which fields should be included in the API response.
   * @param fields A comma-separated list of field paths to include in the response
   * @return this (for method chaining)
   */
  public WebpluginsApi withFields(String fields) {
      this.fields = fields;
      return this;
  }

  /**
   * Add a web plugin
   * Installs a web plugin from an uploaded package and switches it on. Without `personal`, the plugin serves the  portal. With `personal` set to true, it serves the caller alone. Send a `.zip` archive with `config.json` and  `plugin.js` as `multipart/form-data`. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. With `personal` set to true, any signed-in user can call it, except  a guest. A guest gets 403. The call also returns 403 while the installation turns off web plugins or their  upload. With `personal`, it also returns 403 while the installation turns off personal plugins. While the portal  limits developer tools to DocSpace admins, a personal upload by any other caller returns 403 too. The personal  plugins installed before keep working, and their owner can only switch them off or delete them. With `system` set to true, a  standalone installation installs an installation-wide plugin. Elsewhere `system` returns 403. An installation-wide  upload returns 400 while a portal plugin of any portal has its `name` or `pluginName`. A package that keeps  the `name` and `pluginName` of an installed installation-wide plugin is accepted. The check skips a portal whose  plugins cannot be read. It also misses a portal plugin uploaded at the same time. With both `system`  and `personal`, the call returns 400. The call changes data and can be repeated. A package with an installed  name replaces its files and keeps its settings. A portal plugin's domains go into the portal Content Security  Policy. A personal plugin's domains apply to the caller's pages only. Domains that would make the header too large  return 403. The call then changes nothing. A concurrent portal policy change can still give 403 after the  install. A personal upload still succeeds when the check fails or a concurrent change overtakes it. The  caller's pages then get the portal header. A personal  plugin whose `cspDomains` lists an invalid address or is too long returns 400. A bad package or manifest returns 400. A `pluginName` that another portal or installation-wide  plugin uses also returns 400. For a personal plugin, so does one that another personal plugin of the caller  uses. A personal plugin with the `name` of a portal plugin returns 400 too. A new plugin returns 400 at 100  portal plugins or 10 personal ones by default. A request that carries the session cookie or Basic credentials must come  from a portal page. Otherwise the call returns 403. A script uses a Bearer token or an API key without the  session cookie.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.  A failure after the upload started to store the package returns 500. The plugin may or may not be installed  then, and the call can be repeated.
   *
   * REST API Reference for addWebPluginFromFile Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-web-plugin-from-file/
   *
   * @param system Whether the plugin is installed for every portal of the installation rather than only this one. An  installation-wide plugin hides a portal plugin that carries the same name. (optional)
   * @param personal Whether the plugin is installed for the calling user alone rather than for the portal. (optional)
   * @return WebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginWrapper addWebPluginFromFile(@javax.annotation.Nullable Boolean system, @javax.annotation.Nullable Boolean personal) throws ApiException {
    return this.addWebPluginFromFile(system, personal, Collections.emptyMap());
  }


  /**
   * Add a web plugin
   * Installs a web plugin from an uploaded package and switches it on. Without `personal`, the plugin serves the  portal. With `personal` set to true, it serves the caller alone. Send a `.zip` archive with `config.json` and  `plugin.js` as `multipart/form-data`. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. With `personal` set to true, any signed-in user can call it, except  a guest. A guest gets 403. The call also returns 403 while the installation turns off web plugins or their  upload. With `personal`, it also returns 403 while the installation turns off personal plugins. While the portal  limits developer tools to DocSpace admins, a personal upload by any other caller returns 403 too. The personal  plugins installed before keep working, and their owner can only switch them off or delete them. With `system` set to true, a  standalone installation installs an installation-wide plugin. Elsewhere `system` returns 403. An installation-wide  upload returns 400 while a portal plugin of any portal has its `name` or `pluginName`. A package that keeps  the `name` and `pluginName` of an installed installation-wide plugin is accepted. The check skips a portal whose  plugins cannot be read. It also misses a portal plugin uploaded at the same time. With both `system`  and `personal`, the call returns 400. The call changes data and can be repeated. A package with an installed  name replaces its files and keeps its settings. A portal plugin's domains go into the portal Content Security  Policy. A personal plugin's domains apply to the caller's pages only. Domains that would make the header too large  return 403. The call then changes nothing. A concurrent portal policy change can still give 403 after the  install. A personal upload still succeeds when the check fails or a concurrent change overtakes it. The  caller's pages then get the portal header. A personal  plugin whose `cspDomains` lists an invalid address or is too long returns 400. A bad package or manifest returns 400. A `pluginName` that another portal or installation-wide  plugin uses also returns 400. For a personal plugin, so does one that another personal plugin of the caller  uses. A personal plugin with the `name` of a portal plugin returns 400 too. A new plugin returns 400 at 100  portal plugins or 10 personal ones by default. A request that carries the session cookie or Basic credentials must come  from a portal page. Otherwise the call returns 403. A script uses a Bearer token or an API key without the  session cookie.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.  A failure after the upload started to store the package returns 500. The plugin may or may not be installed  then, and the call can be repeated.
   *
   * REST API Reference for addWebPluginFromFile Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/add-web-plugin-from-file/
   *
   * @param system Whether the plugin is installed for every portal of the installation rather than only this one. An  installation-wide plugin hides a portal plugin that carries the same name. (optional)
   * @param personal Whether the plugin is installed for the calling user alone rather than for the portal. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return WebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginWrapper addWebPluginFromFile(@javax.annotation.Nullable Boolean system, @javax.annotation.Nullable Boolean personal, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/webplugins";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("system", system));
    localVarQueryParams.addAll(apiClient.parameterToPair("personal", personal));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<WebPluginWrapper> localVarReturnType = new TypeReference<WebPluginWrapper>() {};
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
   * Delete a member's web plugin
   * Deletes a personal web plugin of a member together with the files of its package. Take the member from  `createBy` and the name from `name` of `GET api/2.0/settings/personalwebplugins/plugins`. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 while the installation turns off web plugins. It works on the plugins of every member, the  owner included. It also works while the installation forbids deleting the portal's own plugins. The call ignores  the case of the name. The call cannot be undone. It also deletes the state and the settings the member stored for the plugin. The call returns 400 if  `userId` is not a valid GUID. It returns 404 if the member has no plugin with this name. A repeated call  returns 404 too.  The call returns 409 while another change of the member's personal plugins is still running.
   *
   * REST API Reference for deleteMemberWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member-web-plugin/
   *
   * @param userId The member who installed the plugin for themselves: the `id` of the `createBy` object that  `GET api/2.0/settings/personalwebplugins/plugins` returns with the plugin. (required)
   * @param name The plugin, by the manifest name that `GET api/2.0/settings/personalwebplugins/plugins` publishes as `name`. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteMemberWebPlugin(@javax.annotation.Nonnull UUID userId, @javax.annotation.Nonnull String name) throws ApiException {
    this.deleteMemberWebPlugin(userId, name, Collections.emptyMap());
  }


  /**
   * Delete a member's web plugin
   * Deletes a personal web plugin of a member together with the files of its package. Take the member from  `createBy` and the name from `name` of `GET api/2.0/settings/personalwebplugins/plugins`. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 while the installation turns off web plugins. It works on the plugins of every member, the  owner included. It also works while the installation forbids deleting the portal's own plugins. The call ignores  the case of the name. The call cannot be undone. It also deletes the state and the settings the member stored for the plugin. The call returns 400 if  `userId` is not a valid GUID. It returns 404 if the member has no plugin with this name. A repeated call  returns 404 too.  The call returns 409 while another change of the member's personal plugins is still running.
   *
   * REST API Reference for deleteMemberWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-member-web-plugin/
   *
   * @param userId The member who installed the plugin for themselves: the `id` of the `createBy` object that  `GET api/2.0/settings/personalwebplugins/plugins` returns with the plugin. (required)
   * @param name The plugin, by the manifest name that `GET api/2.0/settings/personalwebplugins/plugins` publishes as `name`. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteMemberWebPlugin(@javax.annotation.Nonnull UUID userId, @javax.annotation.Nonnull String name, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling deleteMemberWebPlugin");
    }
    
    // verify the required parameter 'name' is set
    if (name == null) {
      throw new ApiException(400, "Missing the required parameter 'name' when calling deleteMemberWebPlugin");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/personalwebplugins/plugins/{userId}/{name}"
      .replaceAll("\\{" + "userId" + "\\}", apiClient.escapeString(apiClient.parameterToString(userId)))
      .replaceAll("\\{" + "name" + "\\}", apiClient.escapeString(apiClient.parameterToString(name)));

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
        null
    );
  }

  /**
   * Delete a web plugin
   * Deletes a web plugin together with the files of its package. Without `personal`, it deletes a portal plugin.  With `personal` set to true, it deletes one of the caller's personal plugins. A portal plugin of the same name  stays installed. Take the name, in any case, from the `name` field of `GET api/2.0/settings/webplugins`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. With `personal` set to true, any signed-in user can call it, except a guest. A guest gets 403. The call  also returns 403 while the installation turns off web plugins. With `personal`, it also returns 403 while the  installation turns off personal plugins. A portal plugin also needs plugin deletion on. A plugin with `system` set to true is installation-wide. Only a standalone installation can  delete it, from every portal. Elsewhere the call returns 403. The call cannot be undone. It deletes the stored  state and settings of the plugin. For a portal plugin, it also removes its domains from the portal Content  Security Policy. Uploading the package again with `POST api/2.0/settings/webplugins` restores the plugin without  its old settings. If no plugin has this name or its files are missing, the call returns 404. A repeated call  also returns 404.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.
   *
   * REST API Reference for deleteWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-web-plugin/
   *
   * @param name The plugin to act on, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`. (required)
   * @param personal Whether the plugin addressed is the calling user's personal plugin rather than a plugin of the portal. (optional)
   * @throws ApiException if fails to make API call
   */
  public void deleteWebPlugin(@javax.annotation.Nonnull String name, @javax.annotation.Nullable Boolean personal) throws ApiException {
    this.deleteWebPlugin(name, personal, Collections.emptyMap());
  }


  /**
   * Delete a web plugin
   * Deletes a web plugin together with the files of its package. Without `personal`, it deletes a portal plugin.  With `personal` set to true, it deletes one of the caller's personal plugins. A portal plugin of the same name  stays installed. Take the name, in any case, from the `name` field of `GET api/2.0/settings/webplugins`.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. With `personal` set to true, any signed-in user can call it, except a guest. A guest gets 403. The call  also returns 403 while the installation turns off web plugins. With `personal`, it also returns 403 while the  installation turns off personal plugins. A portal plugin also needs plugin deletion on. A plugin with `system` set to true is installation-wide. Only a standalone installation can  delete it, from every portal. Elsewhere the call returns 403. The call cannot be undone. It deletes the stored  state and settings of the plugin. For a portal plugin, it also removes its domains from the portal Content  Security Policy. Uploading the package again with `POST api/2.0/settings/webplugins` restores the plugin without  its old settings. If no plugin has this name or its files are missing, the call returns 404. A repeated call  also returns 404.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.
   *
   * REST API Reference for deleteWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-web-plugin/
   *
   * @param name The plugin to act on, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`. (required)
   * @param personal Whether the plugin addressed is the calling user's personal plugin rather than a plugin of the portal. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteWebPlugin(@javax.annotation.Nonnull String name, @javax.annotation.Nullable Boolean personal, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'name' is set
    if (name == null) {
      throw new ApiException(400, "Missing the required parameter 'name' when calling deleteWebPlugin");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/webplugins/{name}"
      .replaceAll("\\{" + "name" + "\\}", apiClient.escapeString(apiClient.parameterToString(name)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("personal", personal));
      
    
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
        null
    );
  }

  /**
   * List members' web plugins
   * Returns the personal web plugins that the members of the portal installed for themselves. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 while the installation turns off web plugins. The call is read-only. The list includes  plugins hidden by a portal plugin, and the plugins kept while the installation turns off personal plugins. It  also includes the  plugins of deleted members. It is empty when the installation keeps no storage for personal plugins. The plugins  come without the `settings` field. The `enabled` field is the state stored for the member. A plugin hidden by a  portal plugin keeps that state but does not run. The list is ordered by `name`, then by the member's ID. The  call pages with `startIndex` and `count`, up to 100 plugins a page. The response gives the number of all the  members' plugins in `total`. If `count` or `startIndex` is out of its range, the call returns 400. After a portal restore,  the list can miss the restored plugins for up to an hour. An upload of a new personal  plugin is refused once its member holds 10 by default. To switch a plugin off for its member, use  `PUT api/2.0/settings/personalwebplugins/plugins/{userId}/{name}`.
   *
   * REST API Reference for getMembersWebPlugins Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-members-web-plugins/
   *
   * @param count How many plugins one page may hold. The maximum is also the default. (optional)
   * @param startIndex How many plugins to skip before the page begins, in the order of the list. Advance it by `count` to read the  next page. (optional)
   * @return MemberWebPluginArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MemberWebPluginArrayWrapper getMembersWebPlugins(@javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getMembersWebPlugins(count, startIndex, Collections.emptyMap());
  }


  /**
   * List members' web plugins
   * Returns the personal web plugins that the members of the portal installed for themselves. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The call  also returns 403 while the installation turns off web plugins. The call is read-only. The list includes  plugins hidden by a portal plugin, and the plugins kept while the installation turns off personal plugins. It  also includes the  plugins of deleted members. It is empty when the installation keeps no storage for personal plugins. The plugins  come without the `settings` field. The `enabled` field is the state stored for the member. A plugin hidden by a  portal plugin keeps that state but does not run. The list is ordered by `name`, then by the member's ID. The  call pages with `startIndex` and `count`, up to 100 plugins a page. The response gives the number of all the  members' plugins in `total`. If `count` or `startIndex` is out of its range, the call returns 400. After a portal restore,  the list can miss the restored plugins for up to an hour. An upload of a new personal  plugin is refused once its member holds 10 by default. To switch a plugin off for its member, use  `PUT api/2.0/settings/personalwebplugins/plugins/{userId}/{name}`.
   *
   * REST API Reference for getMembersWebPlugins Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-members-web-plugins/
   *
   * @param count How many plugins one page may hold. The maximum is also the default. (optional)
   * @param startIndex How many plugins to skip before the page begins, in the order of the list. Advance it by `count` to read the  next page. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return MemberWebPluginArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MemberWebPluginArrayWrapper getMembersWebPlugins(@javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/personalwebplugins/plugins";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
      
    if (this.fields != null)
      localVarHeaderParams.put("fields", this.fields);

    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<MemberWebPluginArrayWrapper> localVarReturnType = new TypeReference<MemberWebPluginArrayWrapper>() {};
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
   * Get a web plugin by name
   * Returns one web plugin by its manifest name. Without `personal`, the call searches the portal plugins,  including the installation-wide ones. With `personal` set to true, it searches only the caller's personal  plugins. Take the name from the `name` field of `GET api/2.0/settings/webplugins`. The call ignores the case of  the name. Any signed-in user can call it. With `personal`, a guest gets 403. With `personal`, every caller also gets  403 while the installation turns off personal plugins. If the installation turns off web plugins, the call returns 403. The call is  read-only, except that it switches off a plugin whose stored settings cannot be decrypted. The response  includes the `enabled` state and the `settings` stored for the plugin. If no  plugin has this name, the call returns 404. To change the state of the plugin, use  `PUT api/2.0/settings/webplugins/{name}`.
   *
   * REST API Reference for getWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-plugin/
   *
   * @param name The plugin to act on, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`. (required)
   * @param personal Whether the plugin addressed is the calling user's personal plugin rather than a plugin of the portal. (optional)
   * @return WebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginWrapper getWebPlugin(@javax.annotation.Nonnull String name, @javax.annotation.Nullable Boolean personal) throws ApiException {
    return this.getWebPlugin(name, personal, Collections.emptyMap());
  }


  /**
   * Get a web plugin by name
   * Returns one web plugin by its manifest name. Without `personal`, the call searches the portal plugins,  including the installation-wide ones. With `personal` set to true, it searches only the caller's personal  plugins. Take the name from the `name` field of `GET api/2.0/settings/webplugins`. The call ignores the case of  the name. Any signed-in user can call it. With `personal`, a guest gets 403. With `personal`, every caller also gets  403 while the installation turns off personal plugins. If the installation turns off web plugins, the call returns 403. The call is  read-only, except that it switches off a plugin whose stored settings cannot be decrypted. The response  includes the `enabled` state and the `settings` stored for the plugin. If no  plugin has this name, the call returns 404. To change the state of the plugin, use  `PUT api/2.0/settings/webplugins/{name}`.
   *
   * REST API Reference for getWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-plugin/
   *
   * @param name The plugin to act on, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`. (required)
   * @param personal Whether the plugin addressed is the calling user's personal plugin rather than a plugin of the portal. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return WebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginWrapper getWebPlugin(@javax.annotation.Nonnull String name, @javax.annotation.Nullable Boolean personal, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'name' is set
    if (name == null) {
      throw new ApiException(400, "Missing the required parameter 'name' when calling getWebPlugin");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/webplugins/{name}"
      .replaceAll("\\{" + "name" + "\\}", apiClient.escapeString(apiClient.parameterToString(name)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("personal", personal));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<WebPluginWrapper> localVarReturnType = new TypeReference<WebPluginWrapper>() {};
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
   * Get web plugins
   * Returns the web plugins available to the caller. The installation-wide plugins come first, then the portal  plugins, then the caller's personal plugins. The list leaves out a portal plugin with the name of an  installation-wide plugin. It also leaves out a personal plugin whose `name` or `pluginName` a plugin above uses.  With `personal` set to true, the call returns only the caller's personal plugins, the hidden ones included. Any  signed-in user can call it. With `personal`, a guest gets 403. With `personal`, every caller also gets 403 while  the installation turns off personal plugins. If the installation turns off web plugins, the call returns 403. The call is read-only, except that it  switches off a plugin whose stored settings cannot be decrypted. Without `personal`, it refreshes the caller's  personal Content Security Policy. It also sets or clears the `asc_personal_csp` cookie that  `GET api/2.0/security/csp` reads. Each entry includes the `enabled` state and the `settings` stored for the  plugin. The `personal` field marks the caller's own. With `enabled` set, the call returns only the plugins in  that state. An empty list means that there are no plugins of this kind. The list has no paging. It holds at most 100  portal and installation-wide plugins by default. To get one plugin, use  `GET api/2.0/settings/webplugins/{name}`.
   *
   * REST API Reference for getWebPlugins Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-plugins/
   *
   * @param enabled Which plugins are kept: `true` the ones switched on, `false` the ones switched off. Omitting it lists every  installed plugin whatever its state. (optional)
   * @param personal Whether to list the calling user's personal plugins alone instead of every plugin available to the caller. (optional)
   * @return WebPluginArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginArrayWrapper getWebPlugins(@javax.annotation.Nullable Boolean enabled, @javax.annotation.Nullable Boolean personal) throws ApiException {
    return this.getWebPlugins(enabled, personal, Collections.emptyMap());
  }


  /**
   * Get web plugins
   * Returns the web plugins available to the caller. The installation-wide plugins come first, then the portal  plugins, then the caller's personal plugins. The list leaves out a portal plugin with the name of an  installation-wide plugin. It also leaves out a personal plugin whose `name` or `pluginName` a plugin above uses.  With `personal` set to true, the call returns only the caller's personal plugins, the hidden ones included. Any  signed-in user can call it. With `personal`, a guest gets 403. With `personal`, every caller also gets 403 while  the installation turns off personal plugins. If the installation turns off web plugins, the call returns 403. The call is read-only, except that it  switches off a plugin whose stored settings cannot be decrypted. Without `personal`, it refreshes the caller's  personal Content Security Policy. It also sets or clears the `asc_personal_csp` cookie that  `GET api/2.0/security/csp` reads. Each entry includes the `enabled` state and the `settings` stored for the  plugin. The `personal` field marks the caller's own. With `enabled` set, the call returns only the plugins in  that state. An empty list means that there are no plugins of this kind. The list has no paging. It holds at most 100  portal and installation-wide plugins by default. To get one plugin, use  `GET api/2.0/settings/webplugins/{name}`.
   *
   * REST API Reference for getWebPlugins Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-web-plugins/
   *
   * @param enabled Which plugins are kept: `true` the ones switched on, `false` the ones switched off. Omitting it lists every  installed plugin whatever its state. (optional)
   * @param personal Whether to list the calling user's personal plugins alone instead of every plugin available to the caller. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return WebPluginArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginArrayWrapper getWebPlugins(@javax.annotation.Nullable Boolean enabled, @javax.annotation.Nullable Boolean personal, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/webplugins";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("enabled", enabled));
    localVarQueryParams.addAll(apiClient.parameterToPair("personal", personal));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<WebPluginArrayWrapper> localVarReturnType = new TypeReference<WebPluginArrayWrapper>() {};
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
   * Refresh a web plugin
   * Reloads a web plugin whose files someone replaced in storage without an upload. For example, a deployment can  put a new version of an installation-wide plugin in storage. Take the name from the `name` field of  `GET api/2.0/settings/webplugins`. The call ignores the case of the name. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If the installation turns  off web plugins, the call also returns 403. The call compares the version it serves with the `version` of the  manifest in storage. The server reloads the plugin list if they differ or the plugin appeared or disappeared.  For an installation-wide plugin, it reloads the list of every portal. The call changes data only then, so you  can repeat it. It does not change the stored state, the settings, or the portal Content Security Policy. After a  reload, the members of this portal get their personal policy computed anew. The call does not check personal  plugins. The call returns the plugin as the portal serves it after the check. If no plugin  has this name after the check, the call returns 404. To install a new version, use  `POST api/2.0/settings/webplugins`.
   *
   * REST API Reference for refreshWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/refresh-web-plugin/
   *
   * @param name The plugin to check, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`. It is neither  the localized display name nor the JavaScript object name in `pluginName`. (required)
   * @return WebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginWrapper refreshWebPlugin(@javax.annotation.Nonnull String name) throws ApiException {
    return this.refreshWebPlugin(name, Collections.emptyMap());
  }


  /**
   * Refresh a web plugin
   * Reloads a web plugin whose files someone replaced in storage without an upload. For example, a deployment can  put a new version of an installation-wide plugin in storage. Take the name from the `name` field of  `GET api/2.0/settings/webplugins`. The call ignores the case of the name. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. If the installation turns  off web plugins, the call also returns 403. The call compares the version it serves with the `version` of the  manifest in storage. The server reloads the plugin list if they differ or the plugin appeared or disappeared.  For an installation-wide plugin, it reloads the list of every portal. The call changes data only then, so you  can repeat it. It does not change the stored state, the settings, or the portal Content Security Policy. After a  reload, the members of this portal get their personal policy computed anew. The call does not check personal  plugins. The call returns the plugin as the portal serves it after the check. If no plugin  has this name after the check, the call returns 404. To install a new version, use  `POST api/2.0/settings/webplugins`.
   *
   * REST API Reference for refreshWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/refresh-web-plugin/
   *
   * @param name The plugin to check, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`. It is neither  the localized display name nor the JavaScript object name in `pluginName`. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return WebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public WebPluginWrapper refreshWebPlugin(@javax.annotation.Nonnull String name, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'name' is set
    if (name == null) {
      throw new ApiException(400, "Missing the required parameter 'name' when calling refreshWebPlugin");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/webplugins/{name}/refresh"
      .replaceAll("\\{" + "name" + "\\}", apiClient.escapeString(apiClient.parameterToString(name)));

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

    TypeReference<WebPluginWrapper> localVarReturnType = new TypeReference<WebPluginWrapper>() {};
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
   * Switch a member's web plugin
   * Switches a personal web plugin of a member on or off for that member. Take the member from `createBy` and the  name from `name` of `GET api/2.0/settings/personalwebplugins/plugins`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call also returns 403  while the installation turns off web plugins. It works on the plugins of every member, the owner included. The  call changes data, and you can repeat it with the same body. A call that keeps the state changes nothing.  The call ignores the case of the name. It keeps the settings the member saved. The member can switch the  plugin on again. A member who is not a DocSpace admin cannot while the portal limits developer tools to  administrators. Nor can a guest, or anyone while the installation turns off personal plugins. The call returns 400 if `userId` is not a valid GUID or the body  cannot be read. It returns 404 if the member has no plugin with this name. To remove the plugin, use  `DELETE api/2.0/settings/personalwebplugins/plugins/{userId}/{name}`.  The call returns 409 while another change of the member's personal plugins is still running.
   *
   * REST API Reference for setMemberWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-member-web-plugin/
   *
   * @param userId The member who installed the plugin for themselves: the `id` of the `createBy` object that  `GET api/2.0/settings/personalwebplugins/plugins` returns with the plugin. (required)
   * @param name The plugin, by the manifest name that `GET api/2.0/settings/personalwebplugins/plugins` publishes as `name`. (required)
   * @param setMemberWebPluginRequest The state the plugin is to have for the member. (required)
   * @return MemberWebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public MemberWebPluginWrapper setMemberWebPlugin(@javax.annotation.Nonnull UUID userId, @javax.annotation.Nonnull String name, @javax.annotation.Nonnull SetMemberWebPluginRequest setMemberWebPluginRequest) throws ApiException {
    return this.setMemberWebPlugin(userId, name, setMemberWebPluginRequest, Collections.emptyMap());
  }


  /**
   * Switch a member's web plugin
   * Switches a personal web plugin of a member on or off for that member. Take the member from `createBy` and the  name from `name` of `GET api/2.0/settings/personalwebplugins/plugins`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call also returns 403  while the installation turns off web plugins. It works on the plugins of every member, the owner included. The  call changes data, and you can repeat it with the same body. A call that keeps the state changes nothing.  The call ignores the case of the name. It keeps the settings the member saved. The member can switch the  plugin on again. A member who is not a DocSpace admin cannot while the portal limits developer tools to  administrators. Nor can a guest, or anyone while the installation turns off personal plugins. The call returns 400 if `userId` is not a valid GUID or the body  cannot be read. It returns 404 if the member has no plugin with this name. To remove the plugin, use  `DELETE api/2.0/settings/personalwebplugins/plugins/{userId}/{name}`.  The call returns 409 while another change of the member's personal plugins is still running.
   *
   * REST API Reference for setMemberWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-member-web-plugin/
   *
   * @param userId The member who installed the plugin for themselves: the `id` of the `createBy` object that  `GET api/2.0/settings/personalwebplugins/plugins` returns with the plugin. (required)
   * @param name The plugin, by the manifest name that `GET api/2.0/settings/personalwebplugins/plugins` publishes as `name`. (required)
   * @param setMemberWebPluginRequest The state the plugin is to have for the member. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MemberWebPluginWrapper
   * @throws ApiException if fails to make API call
   */
  public MemberWebPluginWrapper setMemberWebPlugin(@javax.annotation.Nonnull UUID userId, @javax.annotation.Nonnull String name, @javax.annotation.Nonnull SetMemberWebPluginRequest setMemberWebPluginRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setMemberWebPluginRequest;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling setMemberWebPlugin");
    }
    
    // verify the required parameter 'name' is set
    if (name == null) {
      throw new ApiException(400, "Missing the required parameter 'name' when calling setMemberWebPlugin");
    }
    
    // verify the required parameter 'setMemberWebPluginRequest' is set
    if (setMemberWebPluginRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'setMemberWebPluginRequest' when calling setMemberWebPlugin");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/personalwebplugins/plugins/{userId}/{name}"
      .replaceAll("\\{" + "userId" + "\\}", apiClient.escapeString(apiClient.parameterToString(userId)))
      .replaceAll("\\{" + "name" + "\\}", apiClient.escapeString(apiClient.parameterToString(name)));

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

    TypeReference<MemberWebPluginWrapper> localVarReturnType = new TypeReference<MemberWebPluginWrapper>() {};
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
   * Update a web plugin
   * Switches an installed web plugin on or off and saves its settings string. Without `personal`, it changes a  portal plugin. With `personal` set to true, it changes one of the caller's personal plugins. Take the name, in  any case, from the `name` field of `GET api/2.0/settings/webplugins`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `personal` set to true,  any signed-in user can call it, except a guest. A guest gets 403. The call also returns 403 while the  installation turns off web plugins. With `personal`, it also returns 403 while the installation turns off  personal plugins. While the portal limits developer tools to DocSpace admins, other callers can only switch a  personal plugin off. A call with `enabled` true or with other settings returns 403.  The call changes data. The body replaces the stored state and settings, so you can repeat the  call with the same body. Switching a portal plugin on adds its manifest domains to the portal Content Security Policy. Switching it  off removes them. Switching a plugin on can add domains that make a policy header too large. Then the call  returns 403 and changes nothing. A concurrent portal policy change can still give 403 after the switch. A  personal switch-on still succeeds when the check fails or a concurrent change overtakes it. The caller's pages  then get the portal header. A personal plugin keeps its state for the caller alone. The call returns  400 if the body has no `settings` or `settings` is too long. If no plugin has this name, the call returns 404. To install a plugin, use  `POST api/2.0/settings/webplugins`.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.
   *
   * REST API Reference for updateWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-web-plugin/
   *
   * @param name The plugin to change, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`, so it cannot be read off the interface. (required)
   * @param webPluginRequest The whole state the plugin is to have afterwards. It replaces what was stored instead of merging into it, so  both the enabled flag and the settings have to be sent every time. (required)
   * @param personal Whether the plugin to change is the calling user's personal plugin rather than a plugin of the portal. (optional)
   * @throws ApiException if fails to make API call
   */
  public void updateWebPlugin(@javax.annotation.Nonnull String name, @javax.annotation.Nonnull WebPluginRequest webPluginRequest, @javax.annotation.Nullable Boolean personal) throws ApiException {
    this.updateWebPlugin(name, webPluginRequest, personal, Collections.emptyMap());
  }


  /**
   * Update a web plugin
   * Switches an installed web plugin on or off and saves its settings string. Without `personal`, it changes a  portal plugin. With `personal` set to true, it changes one of the caller's personal plugins. Take the name, in  any case, from the `name` field of `GET api/2.0/settings/webplugins`. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. With `personal` set to true,  any signed-in user can call it, except a guest. A guest gets 403. The call also returns 403 while the  installation turns off web plugins. With `personal`, it also returns 403 while the installation turns off  personal plugins. While the portal limits developer tools to DocSpace admins, other callers can only switch a  personal plugin off. A call with `enabled` true or with other settings returns 403.  The call changes data. The body replaces the stored state and settings, so you can repeat the  call with the same body. Switching a portal plugin on adds its manifest domains to the portal Content Security Policy. Switching it  off removes them. Switching a plugin on can add domains that make a policy header too large. Then the call  returns 403 and changes nothing. A concurrent portal policy change can still give 403 after the switch. A  personal switch-on still succeeds when the check fails or a concurrent change overtakes it. The caller's pages  then get the portal header. A personal plugin keeps its state for the caller alone. The call returns  400 if the body has no `settings` or `settings` is too long. If no plugin has this name, the call returns 404. To install a plugin, use  `POST api/2.0/settings/webplugins`.  With `personal`, the call returns 409 while another change of the caller's personal plugins is still running.
   *
   * REST API Reference for updateWebPlugin Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-web-plugin/
   *
   * @param name The plugin to change, by the manifest name `GET api/2.0/settings/webplugins` publishes as `name`, matched  without regard to case. It is neither the localized display name nor the JavaScript object name in  `pluginName`, so it cannot be read off the interface. (required)
   * @param webPluginRequest The whole state the plugin is to have afterwards. It replaces what was stored instead of merging into it, so  both the enabled flag and the settings have to be sent every time. (required)
   * @param personal Whether the plugin to change is the calling user's personal plugin rather than a plugin of the portal. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void updateWebPlugin(@javax.annotation.Nonnull String name, @javax.annotation.Nonnull WebPluginRequest webPluginRequest, @javax.annotation.Nullable Boolean personal, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = webPluginRequest;
    
    // verify the required parameter 'name' is set
    if (name == null) {
      throw new ApiException(400, "Missing the required parameter 'name' when calling updateWebPlugin");
    }
    
    // verify the required parameter 'webPluginRequest' is set
    if (webPluginRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'webPluginRequest' when calling updateWebPlugin");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/webplugins/{name}"
      .replaceAll("\\{" + "name" + "\\}", apiClient.escapeString(apiClient.parameterToString(name)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("personal", personal));
      
    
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
