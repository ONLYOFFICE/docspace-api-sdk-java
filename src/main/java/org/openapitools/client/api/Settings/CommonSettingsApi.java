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

import org.openapitools.client.model.CustomColorThemesSettingsRequestDto;
import org.openapitools.client.model.CustomColorThemesSettingsWrapper;
import org.openapitools.client.model.DeepLinkConfigurationRequestDto;
import org.openapitools.client.model.DefaultProductRequestDto;
import org.openapitools.client.model.DnsSettingsRequestDto;
import org.openapitools.client.model.EmailActivationSettingsRequestDto;
import org.openapitools.client.model.EmailActivationSettingsWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.MailDomainSettingsRequestDto;
import org.openapitools.client.model.PaymentSettingsWrapper;
import org.openapitools.client.model.SettingsWrapper;
import org.openapitools.client.model.SocketSettingsWrapper;
import org.openapitools.client.model.StringArrayWrapper;
import org.openapitools.client.model.StringWrapper;
import org.openapitools.client.model.StudioDefaultPageSettingsWrapper;
import org.openapitools.client.model.TenantAiAccessSettingsRequestDto;
import org.openapitools.client.model.TenantAiAccessSettingsWrapper;
import org.openapitools.client.model.TenantDeepLinkSettingsWrapper;
import org.openapitools.client.model.TenantUserInvitationSettingsRequestDto;
import org.openapitools.client.model.TenantUserInvitationSettingsWrapper;
import org.openapitools.client.model.TimezoneArrayWrapper;
import org.openapitools.client.model.WizardRequestDto;
import org.openapitools.client.model.WizardSettingsWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class CommonSettingsApi extends BaseApi {

  public CommonSettingsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public CommonSettingsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Close the admin helper
   * Hides the admin helper tip for the calling account. It does not hide the tip for other admins. Requires a  DocSpace admin on a Standalone installation outside custom mode. In other cases, the call returns 415. The  call changes data, and you can repeat it. It returns no data.
   *
   * REST API Reference for closeAdminHelper Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/close-admin-helper/
   *
   * @throws ApiException if fails to make API call
   */
  public void closeAdminHelper() throws ApiException {
    this.closeAdminHelper(Collections.emptyMap());
  }


  /**
   * Close the admin helper
   * Hides the admin helper tip for the calling account. It does not hide the tip for other admins. Requires a  DocSpace admin on a Standalone installation outside custom mode. In other cases, the call returns 415. The  call changes data, and you can repeat it. It returns no data.
   *
   * REST API Reference for closeAdminHelper Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/close-admin-helper/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void closeAdminHelper(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/closeadminhelper";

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
   * Complete the Wizard settings
   * Completes the first setup of the portal. It sets the email and password of the portal owner, the language, and  the time zone. It also applies the license if the installation needs one. An Enterprise installation may have no  license file while its editing service runs a trial. Then the call puts the portal's trial in force instead.  That trial ends by the day the editing service's trial ends. The license then counts as accepted. If the  portal's own trial already ended, a license file is still required. A license file activated later replaces the  trial.  If the editing service does not answer at that moment, the portal keeps its own trial and its end. Then a  license file is still required if that trial is not in force or already ended. It is also required if the  editing service last said it has no trial, or that its trial ended. Without a required file, the call returns 400  and does not complete the wizard. Sign the request with the confirmation token of the setup wizard, whose account  also needs the EditPortalSettings permission. Other callers get 403. Take the token from `wizardToken` of  `GET api/2.0/settings` before setup is complete. The call changes data. A repeated call returns 409. If the  email changes, the owner must confirm the new address. It returns the wizard settings with `completed` set. The  call returns 400 if `email` or `passwordHash` is missing, or the email is malformed. It also returns 400 if the  new password is the owner's current password. A license that is invalid or starts later also returns 400.
   *
   * REST API Reference for completeWizard Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/complete-wizard/
   *
   * @param wizardRequestDto  (optional)
   * @return WizardSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public WizardSettingsWrapper completeWizard(@javax.annotation.Nullable WizardRequestDto wizardRequestDto) throws ApiException {
    return this.completeWizard(wizardRequestDto, Collections.emptyMap());
  }


  /**
   * Complete the Wizard settings
   * Completes the first setup of the portal. It sets the email and password of the portal owner, the language, and  the time zone. It also applies the license if the installation needs one. An Enterprise installation may have no  license file while its editing service runs a trial. Then the call puts the portal's trial in force instead.  That trial ends by the day the editing service's trial ends. The license then counts as accepted. If the  portal's own trial already ended, a license file is still required. A license file activated later replaces the  trial.  If the editing service does not answer at that moment, the portal keeps its own trial and its end. Then a  license file is still required if that trial is not in force or already ended. It is also required if the  editing service last said it has no trial, or that its trial ended. Without a required file, the call returns 400  and does not complete the wizard. Sign the request with the confirmation token of the setup wizard, whose account  also needs the EditPortalSettings permission. Other callers get 403. Take the token from `wizardToken` of  `GET api/2.0/settings` before setup is complete. The call changes data. A repeated call returns 409. If the  email changes, the owner must confirm the new address. It returns the wizard settings with `completed` set. The  call returns 400 if `email` or `passwordHash` is missing, or the email is malformed. It also returns 400 if the  new password is the owner's current password. A license that is invalid or starts later also returns 400.
   *
   * REST API Reference for completeWizard Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/complete-wizard/
   *
   * @param wizardRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return WizardSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public WizardSettingsWrapper completeWizard(@javax.annotation.Nullable WizardRequestDto wizardRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = wizardRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/wizard/complete";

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

    TypeReference<WizardSettingsWrapper> localVarReturnType = new TypeReference<WizardSettingsWrapper>() {};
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
   * Configure the deep link settings
   * Sets how mobile devices open portal links: in the browser, in the app, or by asking the user. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. It returns the saved settings. To read them without  signing in, use `GET api/2.0/settings/deeplink`. Without `deepLinkSettings` or with an undefined mode, the  call returns 400 and saves nothing.
   *
   * REST API Reference for configureDeepLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-deep-link/
   *
   * @param deepLinkConfigurationRequestDto  (optional)
   * @return TenantDeepLinkSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantDeepLinkSettingsWrapper configureDeepLink(@javax.annotation.Nullable DeepLinkConfigurationRequestDto deepLinkConfigurationRequestDto) throws ApiException {
    return this.configureDeepLink(deepLinkConfigurationRequestDto, Collections.emptyMap());
  }


  /**
   * Configure the deep link settings
   * Sets how mobile devices open portal links: in the browser, in the app, or by asking the user. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. It returns the saved settings. To read them without  signing in, use `GET api/2.0/settings/deeplink`. Without `deepLinkSettings` or with an undefined mode, the  call returns 400 and saves nothing.
   *
   * REST API Reference for configureDeepLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/configure-deep-link/
   *
   * @param deepLinkConfigurationRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantDeepLinkSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantDeepLinkSettingsWrapper configureDeepLink(@javax.annotation.Nullable DeepLinkConfigurationRequestDto deepLinkConfigurationRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = deepLinkConfigurationRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/deeplink";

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

    TypeReference<TenantDeepLinkSettingsWrapper> localVarReturnType = new TypeReference<TenantDeepLinkSettingsWrapper>() {};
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
   * Delete a color theme
   * Deletes a custom color theme of the portal by its ID. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it.  For the ID of a built-in or a deleted theme, it changes nothing and returns no error. If the deleted theme was  selected, the portal selects the theme with the lowest remaining ID. It returns all remaining themes and the  selected one.
   *
   * REST API Reference for deletePortalColorTheme Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal-color-theme/
   *
   * @param id The theme to remove, by theme ID. An ID belonging to a built-in theme leaves the list untouched, and so does  one that is already gone - neither is reported as an error. Removing the theme currently in use moves the  portal to the remaining theme with the lowest ID. (required)
   * @return CustomColorThemesSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomColorThemesSettingsWrapper deletePortalColorTheme(@javax.annotation.Nonnull Integer id) throws ApiException {
    return this.deletePortalColorTheme(id, Collections.emptyMap());
  }


  /**
   * Delete a color theme
   * Deletes a custom color theme of the portal by its ID. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. The call changes data, and you can repeat it.  For the ID of a built-in or a deleted theme, it changes nothing and returns no error. If the deleted theme was  selected, the portal selects the theme with the lowest remaining ID. It returns all remaining themes and the  selected one.
   *
   * REST API Reference for deletePortalColorTheme Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-portal-color-theme/
   *
   * @param id The theme to remove, by theme ID. An ID belonging to a built-in theme leaves the list untouched, and so does  one that is already gone - neither is reported as an error. Removing the theme currently in use moves the  portal to the remaining theme with the lowest ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return CustomColorThemesSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomColorThemesSettingsWrapper deletePortalColorTheme(@javax.annotation.Nonnull Integer id, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling deletePortalColorTheme");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/colortheme";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("id", id));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<CustomColorThemesSettingsWrapper> localVarReturnType = new TypeReference<CustomColorThemesSettingsWrapper>() {};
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
   * Get the deep link settings
   * Returns how mobile devices open portal links: in the browser, in the app, or by asking the user. Anyone can  call it without signing in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified`  value of the last answer. If nothing changed, it returns 304 with an empty body. To change the mode, use  `POST api/2.0/settings/deeplink`.
   *
   * REST API Reference for getDeepLinkSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-deep-link-settings/
   *
   * @return TenantDeepLinkSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantDeepLinkSettingsWrapper getDeepLinkSettings() throws ApiException {
    return this.getDeepLinkSettings(Collections.emptyMap());
  }


  /**
   * Get the deep link settings
   * Returns how mobile devices open portal links: in the browser, in the app, or by asking the user. Anyone can  call it without signing in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified`  value of the last answer. If nothing changed, it returns 304 with an empty body. To change the mode, use  `POST api/2.0/settings/deeplink`.
   *
   * REST API Reference for getDeepLinkSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-deep-link-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantDeepLinkSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantDeepLinkSettingsWrapper getDeepLinkSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/deeplink";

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

    TypeReference<TenantDeepLinkSettingsWrapper> localVarReturnType = new TypeReference<TenantDeepLinkSettingsWrapper>() {};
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
   * Get the payment settings
   * Returns the payment settings of the portal: sales email, purchase URL, license state, and purchase limit.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. It works even when the portal is unpaid, so the caller can find the link to pay.
   *
   * REST API Reference for getPaymentSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-settings/
   *
   * @return PaymentSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public PaymentSettingsWrapper getPaymentSettings() throws ApiException {
    return this.getPaymentSettings(Collections.emptyMap());
  }


  /**
   * Get the payment settings
   * Returns the payment settings of the portal: sales email, purchase URL, license state, and purchase limit.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only. It works even when the portal is unpaid, so the caller can find the link to pay.
   *
   * REST API Reference for getPaymentSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-payment-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return PaymentSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public PaymentSettingsWrapper getPaymentSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/payment";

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

    TypeReference<PaymentSettingsWrapper> localVarReturnType = new TypeReference<PaymentSettingsWrapper>() {};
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
   * Get a color theme
   * Returns the color themes of the portal, the selected theme, and the limit on their number. Anyone can call it  without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.
   *
   * REST API Reference for getPortalColorTheme Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-color-theme/
   *
   * @return CustomColorThemesSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomColorThemesSettingsWrapper getPortalColorTheme() throws ApiException {
    return this.getPortalColorTheme(Collections.emptyMap());
  }


  /**
   * Get a color theme
   * Returns the color themes of the portal, the selected theme, and the limit on their number. Anyone can call it  without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. It supports  `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns 304 with  an empty body.
   *
   * REST API Reference for getPortalColorTheme Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-color-theme/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return CustomColorThemesSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomColorThemesSettingsWrapper getPortalColorTheme(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/colortheme";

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

    TypeReference<CustomColorThemesSettingsWrapper> localVarReturnType = new TypeReference<CustomColorThemesSettingsWrapper>() {};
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
   * Get the portal hostname
   * Returns the host name of the current request, as its `Host` header states it. Sign the request with the  confirmation token of the setup wizard. A signed-in user without the token gets 403, even a DocSpace admin. An  invalid or expired token returns 401. Take the token from `wizardToken` of `GET api/2.0/settings` before setup  is complete. The call is read-only. The value is the name that the caller connected to, such as the public  name of a proxy. It can differ from the alias or the custom domain of the portal.
   *
   * REST API Reference for getPortalHostname Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-hostname/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getPortalHostname() throws ApiException {
    return this.getPortalHostname(Collections.emptyMap());
  }


  /**
   * Get the portal hostname
   * Returns the host name of the current request, as its `Host` header states it. Sign the request with the  confirmation token of the setup wizard. A signed-in user without the token gets 403, even a DocSpace admin. An  invalid or expired token returns 401. Take the token from `wizardToken` of `GET api/2.0/settings` before setup  is complete. The call is read-only. The value is the name that the caller connected to, such as the public  name of a proxy. It can differ from the alias or the custom domain of the portal.
   *
   * REST API Reference for getPortalHostname Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-hostname/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getPortalHostname(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/machine";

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
   * Get a portal logo
   * Returns the absolute URL of the current logo of the portal. If the portal has no custom logo, the URL points  to the default DocSpace logo. Any signed-in user can call it, including a guest. The call is read-only. It  supports `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns  304 with an empty body.
   *
   * REST API Reference for getPortalLogo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-logo/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getPortalLogo() throws ApiException {
    return this.getPortalLogo(Collections.emptyMap());
  }


  /**
   * Get a portal logo
   * Returns the absolute URL of the current logo of the portal. If the portal has no custom logo, the URL points  to the default DocSpace logo. Any signed-in user can call it, including a guest. The call is read-only. It  supports `If-Modified-Since` with the `Last-Modified` value of the last answer. If nothing changed, it returns  304 with an empty body.
   *
   * REST API Reference for getPortalLogo Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-logo/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getPortalLogo(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/logo";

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
   * Get the portal settings
   * Returns the general portal settings: culture, branding, feature flags, and installation type. Anyone can call  it without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. The  fields depend on the caller. An anonymous caller gets only public fields, such as culture, branding, and setup  and join hints. A signed-in caller also gets the owner ID, time zone, invitation limit, and feature flags. A  DocSpace admin also gets the low wallet balance flag. Password hashing parameters come back to an anonymous  caller, or if `withPassword` is true. Use them to hash a password for the sign-in operations.
   *
   * REST API Reference for getPortalSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-settings/
   *
   * @param withpassword Whether the answer also carries the salt, iteration count and hash size a client needs to hash a password  before sending it to the authentication operations. They are included for an anonymous caller anyway; for a  signed-in one they are left out unless this is set. (optional)
   * @return SettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SettingsWrapper getPortalSettings(@javax.annotation.Nullable Boolean withpassword) throws ApiException {
    return this.getPortalSettings(withpassword, Collections.emptyMap());
  }


  /**
   * Get the portal settings
   * Returns the general portal settings: culture, branding, feature flags, and installation type. Anyone can call  it without signing in, even when the portal is unpaid, suspended, or blocked. The call is read-only. The  fields depend on the caller. An anonymous caller gets only public fields, such as culture, branding, and setup  and join hints. A signed-in caller also gets the owner ID, time zone, invitation limit, and feature flags. A  DocSpace admin also gets the low wallet balance flag. Password hashing parameters come back to an anonymous  caller, or if `withPassword` is true. Use them to hash a password for the sign-in operations.
   *
   * REST API Reference for getPortalSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-settings/
   *
   * @param withpassword Whether the answer also carries the salt, iteration count and hash size a client needs to hash a password  before sending it to the authentication operations. They are included for an anonymous caller anyway; for a  signed-in one they are left out unless this is set. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return SettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SettingsWrapper getPortalSettings(@javax.annotation.Nullable Boolean withpassword, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("withpassword", withpassword));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<SettingsWrapper> localVarReturnType = new TypeReference<SettingsWrapper>() {};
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
   * Get the socket settings
   * Returns the base URL of the real-time notification hub of the portal. Apps connect to it to get live updates.  Any signed-in user can call it, including a guest. The call is read-only. The value comes from the server  configuration, and no API operation changes it. An empty `url` means that the portal has no hub, so do not  connect.
   *
   * REST API Reference for getSocketSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-socket-settings/
   *
   * @return SocketSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SocketSettingsWrapper getSocketSettings() throws ApiException {
    return this.getSocketSettings(Collections.emptyMap());
  }


  /**
   * Get the socket settings
   * Returns the base URL of the real-time notification hub of the portal. Apps connect to it to get live updates.  Any signed-in user can call it, including a guest. The call is read-only. The value comes from the server  configuration, and no API operation changes it. An empty `url` means that the portal has no hub, so do not  connect.
   *
   * REST API Reference for getSocketSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-socket-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SocketSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SocketSettingsWrapper getSocketSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/socket";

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

    TypeReference<SocketSettingsWrapper> localVarReturnType = new TypeReference<SocketSettingsWrapper>() {};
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
   * Get supported languages
   * Returns the codes of the languages that the installation supports, such as `en-US`. Anyone can call it without  signing in, even when the portal is unpaid. The call is read-only. It returns the whole list without paging.  It supports `If-None-Match` with the `ETag` of the last answer. If the list did not change, it returns 304  with an empty body.
   *
   * REST API Reference for getSupportedCultures Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-supported-cultures/
   *
   * @return StringArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public StringArrayWrapper getSupportedCultures() throws ApiException {
    return this.getSupportedCultures(Collections.emptyMap());
  }


  /**
   * Get supported languages
   * Returns the codes of the languages that the installation supports, such as `en-US`. Anyone can call it without  signing in, even when the portal is unpaid. The call is read-only. It returns the whole list without paging.  It supports `If-None-Match` with the `ETag` of the last answer. If the list did not change, it returns 304  with an empty body.
   *
   * REST API Reference for getSupportedCultures Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-supported-cultures/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public StringArrayWrapper getSupportedCultures(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/cultures";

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

    TypeReference<StringArrayWrapper> localVarReturnType = new TypeReference<StringArrayWrapper>() {};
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
   * Get the AI access settings
   * Returns whether AI features are turned on for the portal: chat, agents, and vectorization. They are on by  default. Any signed-in user can call it, including a guest. The call is read-only. If AI is turned off, all AI  operations and folders are unavailable to every user.
   *
   * REST API Reference for getTenantAiAccessSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-ai-access-settings/
   *
   * @return TenantAiAccessSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAiAccessSettingsWrapper getTenantAiAccessSettings() throws ApiException {
    return this.getTenantAiAccessSettings(Collections.emptyMap());
  }


  /**
   * Get the AI access settings
   * Returns whether AI features are turned on for the portal: chat, agents, and vectorization. They are on by  default. Any signed-in user can call it, including a guest. The call is read-only. If AI is turned off, all AI  operations and folders are unavailable to every user.
   *
   * REST API Reference for getTenantAiAccessSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-ai-access-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantAiAccessSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAiAccessSettingsWrapper getTenantAiAccessSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ai-access";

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

    TypeReference<TenantAiAccessSettingsWrapper> localVarReturnType = new TypeReference<TenantAiAccessSettingsWrapper>() {};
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
   * Get the user invitation settings
   * Returns whether the portal allows invitations of new members and of guests. Anyone can call it without signing  in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified` value of the last answer.  If nothing changed, it returns 304 with an empty body.
   *
   * REST API Reference for getTenantUserInvitationSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-user-invitation-settings/
   *
   * @return TenantUserInvitationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantUserInvitationSettingsWrapper getTenantUserInvitationSettings() throws ApiException {
    return this.getTenantUserInvitationSettings(Collections.emptyMap());
  }


  /**
   * Get the user invitation settings
   * Returns whether the portal allows invitations of new members and of guests. Anyone can call it without signing  in. The call is read-only. It supports `If-Modified-Since` with the `Last-Modified` value of the last answer.  If nothing changed, it returns 304 with an empty body.
   *
   * REST API Reference for getTenantUserInvitationSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tenant-user-invitation-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantUserInvitationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantUserInvitationSettingsWrapper getTenantUserInvitationSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/invitationsettings";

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

    TypeReference<TenantUserInvitationSettingsWrapper> localVarReturnType = new TypeReference<TenantUserInvitationSettingsWrapper>() {};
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
   * Get time zones
   * Returns the time zones of the server, with the IANA ID and the display name of each. The list always includes  UTC and is sorted by standard UTC offset, without daylight saving time. Requires a DocSpace admin, or the  confirmation token of the setup wizard. Other signed-in users get 403. An invalid or expired token returns 401.  The call is read-only. It returns the whole list without paging. Use the returned `id` values where the portal  asks for a time zone.
   *
   * REST API Reference for getTimeZones Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-time-zones/
   *
   * @return TimezoneArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TimezoneArrayWrapper getTimeZones() throws ApiException {
    return this.getTimeZones(Collections.emptyMap());
  }


  /**
   * Get time zones
   * Returns the time zones of the server, with the IANA ID and the display name of each. The list always includes  UTC and is sorted by standard UTC offset, without daylight saving time. Requires a DocSpace admin, or the  confirmation token of the setup wizard. Other signed-in users get 403. An invalid or expired token returns 401.  The call is read-only. It returns the whole list without paging. Use the returned `id` values where the portal  asks for a time zone.
   *
   * REST API Reference for getTimeZones Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-time-zones/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TimezoneArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TimezoneArrayWrapper getTimeZones(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/timezones";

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

    TypeReference<TimezoneArrayWrapper> localVarReturnType = new TypeReference<TimezoneArrayWrapper>() {};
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
   * Set the default folder
   * Sets the section that opens first for the calling user, such as My documents, rooms, or favorites. Any  signed-in user can call it, including a guest. It does not change the setting of other users. The call changes  data. You can repeat it with the same body. It returns the saved setting. The call returns 400 for a missing  or unsupported type, or for My documents chosen by a guest.
   *
   * REST API Reference for saveDefaultFolder Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-default-folder/
   *
   * @param defaultProductRequestDto  (optional)
   * @return StudioDefaultPageSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public StudioDefaultPageSettingsWrapper saveDefaultFolder(@javax.annotation.Nullable DefaultProductRequestDto defaultProductRequestDto) throws ApiException {
    return this.saveDefaultFolder(defaultProductRequestDto, Collections.emptyMap());
  }


  /**
   * Set the default folder
   * Sets the section that opens first for the calling user, such as My documents, rooms, or favorites. Any  signed-in user can call it, including a guest. It does not change the setting of other users. The call changes  data. You can repeat it with the same body. It returns the saved setting. The call returns 400 for a missing  or unsupported type, or for My documents chosen by a guest.
   *
   * REST API Reference for saveDefaultFolder Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-default-folder/
   *
   * @param defaultProductRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StudioDefaultPageSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public StudioDefaultPageSettingsWrapper saveDefaultFolder(@javax.annotation.Nullable DefaultProductRequestDto defaultProductRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = defaultProductRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/defaultfolder";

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

    TypeReference<StudioDefaultPageSettingsWrapper> localVarReturnType = new TypeReference<StudioDefaultPageSettingsWrapper>() {};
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
   * Save the DNS settings
   * Sets a custom domain for the portal on a Standalone installation, or removes it. The portal address then  changes to that domain. If `enable` is false or the name is empty, the call removes the custom domain. On  SaaS, the call returns 415. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call changes data. Do not repeat it with the same domain. You can repeat  a removal. After the change, CSP settings that named the old domain name the new one. The call returns 400 if  `dnsName` is not a valid domain name, or is too short or too long. A reserved name or the name of another  portal also returns 400. If the installation hides this section, the call returns 402.
   *
   * REST API Reference for saveDnsSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-dns-settings/
   *
   * @param dnsSettingsRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper saveDnsSettings(@javax.annotation.Nullable DnsSettingsRequestDto dnsSettingsRequestDto) throws ApiException {
    return this.saveDnsSettings(dnsSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the DNS settings
   * Sets a custom domain for the portal on a Standalone installation, or removes it. The portal address then  changes to that domain. If `enable` is false or the name is empty, the call removes the custom domain. On  SaaS, the call returns 415. Requires the EditPortalSettings permission, which the portal owner and DocSpace  admins have. Other callers get 403. The call changes data. Do not repeat it with the same domain. You can repeat  a removal. After the change, CSP settings that named the old domain name the new one. The call returns 400 if  `dnsName` is not a valid domain name, or is too short or too long. A reserved name or the name of another  portal also returns 400. If the installation hides this section, the call returns 402.
   *
   * REST API Reference for saveDnsSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-dns-settings/
   *
   * @param dnsSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper saveDnsSettings(@javax.annotation.Nullable DnsSettingsRequestDto dnsSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = dnsSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/dns";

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

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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
   * Save the mail domain settings
   * Changes the trusted mail domains of the portal. People with an email address in these domains can join the  portal without an invitation. The `type` value picks the mode: no trusted domains, the domains of `domains`,  or any domain. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. You can repeat it with the same body. For the `Custom` mode, the  call trims and lowercases each domain. For other modes, it ignores `domains`. It returns a confirmation text,  not the saved settings. To read them, use `GET api/2.0/settings`. The call returns 400 for a missing field, an  empty `Custom` list, or an empty or malformed domain. In that case, it saves nothing.
   *
   * REST API Reference for saveMailDomainSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-mail-domain-settings/
   *
   * @param mailDomainSettingsRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper saveMailDomainSettings(@javax.annotation.Nullable MailDomainSettingsRequestDto mailDomainSettingsRequestDto) throws ApiException {
    return this.saveMailDomainSettings(mailDomainSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the mail domain settings
   * Changes the trusted mail domains of the portal. People with an email address in these domains can join the  portal without an invitation. The `type` value picks the mode: no trusted domains, the domains of `domains`,  or any domain. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. The call changes data. You can repeat it with the same body. For the `Custom` mode, the  call trims and lowercases each domain. For other modes, it ignores `domains`. It returns a confirmation text,  not the saved settings. To read them, use `GET api/2.0/settings`. The call returns 400 for a missing field, an  empty `Custom` list, or an empty or malformed domain. In that case, it saves nothing.
   *
   * REST API Reference for saveMailDomainSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-mail-domain-settings/
   *
   * @param mailDomainSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper saveMailDomainSettings(@javax.annotation.Nullable MailDomainSettingsRequestDto mailDomainSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = mailDomainSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/maildomainsettings";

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

    TypeReference<StringWrapper> localVarReturnType = new TypeReference<StringWrapper>() {};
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
   * Save a color theme
   * Adds or changes a custom color theme of the portal, or selects the theme that the portal uses. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. With `theme`, the call changes the theme with the same ID or adds a new one. A repeated  call with a theme ID of 0 adds another theme. A built-in theme ID also adds a new theme and keeps the built-in  one. If the portal already has `limit` themes, the call skips a new theme and returns no error. So compare the  returned `themes` with what you sent. With `selected`, the call applies the theme with that ID. It ignores an  ID that no theme has. It returns all themes and the selected one.
   *
   * REST API Reference for savePortalColorTheme Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-portal-color-theme/
   *
   * @param customColorThemesSettingsRequestDto  (optional)
   * @return CustomColorThemesSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomColorThemesSettingsWrapper savePortalColorTheme(@javax.annotation.Nullable CustomColorThemesSettingsRequestDto customColorThemesSettingsRequestDto) throws ApiException {
    return this.savePortalColorTheme(customColorThemesSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save a color theme
   * Adds or changes a custom color theme of the portal, or selects the theme that the portal uses. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. With `theme`, the call changes the theme with the same ID or adds a new one. A repeated  call with a theme ID of 0 adds another theme. A built-in theme ID also adds a new theme and keeps the built-in  one. If the portal already has `limit` themes, the call skips a new theme and returns no error. So compare the  returned `themes` with what you sent. With `selected`, the call applies the theme with that ID. It ignores an  ID that no theme has. It returns all themes and the selected one.
   *
   * REST API Reference for savePortalColorTheme Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-portal-color-theme/
   *
   * @param customColorThemesSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return CustomColorThemesSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomColorThemesSettingsWrapper savePortalColorTheme(@javax.annotation.Nullable CustomColorThemesSettingsRequestDto customColorThemesSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = customColorThemesSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/colortheme";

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

    TypeReference<CustomColorThemesSettingsWrapper> localVarReturnType = new TypeReference<CustomColorThemesSettingsWrapper>() {};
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
   * Set the AI access settings
   * Turns AI features on or off for the whole portal: chat, agents, and vectorization. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. Turning AI off hides the AI agents and AI rooms  folders from all users. AI rooms and their files then return 403, and AI chat operations stop working. The  call deletes nothing, so turning AI on again restores access. It returns the saved setting.
   *
   * REST API Reference for setTenantAiAccessSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-ai-access-settings/
   *
   * @param tenantAiAccessSettingsRequestDto  (optional)
   * @return TenantAiAccessSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAiAccessSettingsWrapper setTenantAiAccessSettings(@javax.annotation.Nullable TenantAiAccessSettingsRequestDto tenantAiAccessSettingsRequestDto) throws ApiException {
    return this.setTenantAiAccessSettings(tenantAiAccessSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Set the AI access settings
   * Turns AI features on or off for the whole portal: chat, agents, and vectorization. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call changes data. You can repeat it with the same body. Turning AI off hides the AI agents and AI rooms  folders from all users. AI rooms and their files then return 403, and AI chat operations stop working. The  call deletes nothing, so turning AI on again restores access. It returns the saved setting.
   *
   * REST API Reference for setTenantAiAccessSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-tenant-ai-access-settings/
   *
   * @param tenantAiAccessSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantAiAccessSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAiAccessSettingsWrapper setTenantAiAccessSettings(@javax.annotation.Nullable TenantAiAccessSettingsRequestDto tenantAiAccessSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantAiAccessSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/ai-access";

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

    TypeReference<TenantAiAccessSettingsWrapper> localVarReturnType = new TypeReference<TenantAiAccessSettingsWrapper>() {};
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
   * Update the email activation settings
   * Sets whether the calling user sees the reminder to confirm their email address. Any signed-in user can call  it. It does not change the setting of other users. The call changes data. You can repeat it with the same  body. The call does not check whether the address is already confirmed. It returns the saved setting.
   *
   * REST API Reference for updateEmailActivationSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-email-activation-settings/
   *
   * @param emailActivationSettingsRequestDto  (optional)
   * @return EmailActivationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EmailActivationSettingsWrapper updateEmailActivationSettings(@javax.annotation.Nullable EmailActivationSettingsRequestDto emailActivationSettingsRequestDto) throws ApiException {
    return this.updateEmailActivationSettings(emailActivationSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Update the email activation settings
   * Sets whether the calling user sees the reminder to confirm their email address. Any signed-in user can call  it. It does not change the setting of other users. The call changes data. You can repeat it with the same  body. The call does not check whether the address is already confirmed. It returns the saved setting.
   *
   * REST API Reference for updateEmailActivationSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-email-activation-settings/
   *
   * @param emailActivationSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmailActivationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public EmailActivationSettingsWrapper updateEmailActivationSettings(@javax.annotation.Nullable EmailActivationSettingsRequestDto emailActivationSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = emailActivationSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/emailactivation";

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

    TypeReference<EmailActivationSettingsWrapper> localVarReturnType = new TypeReference<EmailActivationSettingsWrapper>() {};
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
   * Update the user invitation settings
   * Sets whether the portal allows invitations of new members and of guests. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. You  can repeat it with the same body. Turning invitations off blocks only new ones. Links already sent keep  working, and invited people stay. It returns the saved setting.
   *
   * REST API Reference for updateInvitationSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-settings/
   *
   * @param tenantUserInvitationSettingsRequestDto  (optional)
   * @return TenantUserInvitationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantUserInvitationSettingsWrapper updateInvitationSettings(@javax.annotation.Nullable TenantUserInvitationSettingsRequestDto tenantUserInvitationSettingsRequestDto) throws ApiException {
    return this.updateInvitationSettings(tenantUserInvitationSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Update the user invitation settings
   * Sets whether the portal allows invitations of new members and of guests. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. The call changes data. You  can repeat it with the same body. Turning invitations off blocks only new ones. Links already sent keep  working, and invited people stay. It returns the saved setting.
   *
   * REST API Reference for updateInvitationSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-invitation-settings/
   *
   * @param tenantUserInvitationSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantUserInvitationSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantUserInvitationSettingsWrapper updateInvitationSettings(@javax.annotation.Nullable TenantUserInvitationSettingsRequestDto tenantUserInvitationSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantUserInvitationSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/invitationsettings";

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

    TypeReference<TenantUserInvitationSettingsWrapper> localVarReturnType = new TypeReference<TenantUserInvitationSettingsWrapper>() {};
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
