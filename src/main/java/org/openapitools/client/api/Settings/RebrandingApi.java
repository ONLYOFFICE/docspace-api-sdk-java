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

import org.openapitools.client.model.AdditionalResourcesWrapper;
import org.openapitools.client.model.AdditionalWhiteLabelSettingsRequestDto;
import org.openapitools.client.model.AdditionalWhiteLabelSettingsWrapper;
import org.openapitools.client.model.BooleanWrapper;
import org.openapitools.client.model.CompanyWhiteLabelSettingsRequestDto;
import org.openapitools.client.model.CompanyWhiteLabelSettingsWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.IsDefaultWhiteLabelLogosArrayWrapper;
import org.openapitools.client.model.IsDefaultWhiteLabelLogosWrapper;
import org.openapitools.client.model.LicensorDetailsArrayWrapper;
import org.openapitools.client.model.LicensorDetailsWrapper;
import org.openapitools.client.model.StringWrapper;
import org.openapitools.client.model.WhiteLabelItemArrayWrapper;
import org.openapitools.client.model.WhiteLabelRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class RebrandingApi extends BaseApi {

  public RebrandingApi() {
    super(Configuration.getDefaultApiClient());
  }

  public RebrandingApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Delete the additional white label settings
   * Deletes the stored resource flags of the installation and brings back the built-in set. The interface then  shows the help and community resources as it does by default. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation  without limited space access allows the call. Elsewhere, including a SaaS portal, it returns 403. Unlike the  save call, it works without a plan that includes customization. The call cannot be undone. To get the old  flags back, save them again. You can repeat it. The call returns the built-in flags that are now in effect.  The reset reaches every portal of the installation. To reset the company details, use  `DELETE api/2.0/settings/rebranding/company`.
   *
   * REST API Reference for deleteAdditionalWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-additional-white-label-settings/
   *
   * @return AdditionalResourcesWrapper
   * @throws ApiException if fails to make API call
   */
  public AdditionalResourcesWrapper deleteAdditionalWhiteLabelSettings() throws ApiException {
    return this.deleteAdditionalWhiteLabelSettings(Collections.emptyMap());
  }


  /**
   * Delete the additional white label settings
   * Deletes the stored resource flags of the installation and brings back the built-in set. The interface then  shows the help and community resources as it does by default. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation  without limited space access allows the call. Elsewhere, including a SaaS portal, it returns 403. Unlike the  save call, it works without a plan that includes customization. The call cannot be undone. To get the old  flags back, save them again. You can repeat it. The call returns the built-in flags that are now in effect.  The reset reaches every portal of the installation. To reset the company details, use  `DELETE api/2.0/settings/rebranding/company`.
   *
   * REST API Reference for deleteAdditionalWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-additional-white-label-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AdditionalResourcesWrapper
   * @throws ApiException if fails to make API call
   */
  public AdditionalResourcesWrapper deleteAdditionalWhiteLabelSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/rebranding/additional";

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

    TypeReference<AdditionalResourcesWrapper> localVarReturnType = new TypeReference<AdditionalResourcesWrapper>() {};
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
   * Delete the company white label settings
   * Deletes the stored company details of the installation and brings back the built-in ONLYOFFICE ones. The About  page and letters then show the original vendor. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation without limited space  access allows the call. Elsewhere, including a SaaS portal, it returns 403. Unlike the save call, it works  without a plan that includes customization. The call cannot be undone. To get the old details back, save them  again. You can repeat it. The call returns the built-in details that are now in effect. The reset reaches  every portal of the installation. To reset the help links, use  `DELETE api/2.0/settings/rebranding/additional`.
   *
   * REST API Reference for deleteCompanyWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-company-white-label-settings/
   *
   * @return LicensorDetailsWrapper
   * @throws ApiException if fails to make API call
   */
  public LicensorDetailsWrapper deleteCompanyWhiteLabelSettings() throws ApiException {
    return this.deleteCompanyWhiteLabelSettings(Collections.emptyMap());
  }


  /**
   * Delete the company white label settings
   * Deletes the stored company details of the installation and brings back the built-in ONLYOFFICE ones. The About  page and letters then show the original vendor. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation without limited space  access allows the call. Elsewhere, including a SaaS portal, it returns 403. Unlike the save call, it works  without a plan that includes customization. The call cannot be undone. To get the old details back, save them  again. You can repeat it. The call returns the built-in details that are now in effect. The reset reaches  every portal of the installation. To reset the help links, use  `DELETE api/2.0/settings/rebranding/additional`.
   *
   * REST API Reference for deleteCompanyWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-company-white-label-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return LicensorDetailsWrapper
   * @throws ApiException if fails to make API call
   */
  public LicensorDetailsWrapper deleteCompanyWhiteLabelSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/rebranding/company";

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

    TypeReference<LicensorDetailsWrapper> localVarReturnType = new TypeReference<LicensorDetailsWrapper>() {};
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
   * Get the additional white label settings
   * Returns which help and community resources the interface may show. An app hides the entries whose flags are  `false`. Any signed-in user can call it, even when the portal payment has lapsed. The call is read-only. The  flags apply to the whole installation, so all its portals return the same values. They do not depend on the  permissions of the caller. The answer does not include the addresses of the entries. To change the flags, use  `POST api/2.0/settings/rebranding/additional`.
   *
   * REST API Reference for getAdditionalWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-additional-white-label-settings/
   *
   * @return AdditionalWhiteLabelSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AdditionalWhiteLabelSettingsWrapper getAdditionalWhiteLabelSettings() throws ApiException {
    return this.getAdditionalWhiteLabelSettings(Collections.emptyMap());
  }


  /**
   * Get the additional white label settings
   * Returns which help and community resources the interface may show. An app hides the entries whose flags are  `false`. Any signed-in user can call it, even when the portal payment has lapsed. The call is read-only. The  flags apply to the whole installation, so all its portals return the same values. They do not depend on the  permissions of the caller. The answer does not include the addresses of the entries. To change the flags, use  `POST api/2.0/settings/rebranding/additional`.
   *
   * REST API Reference for getAdditionalWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-additional-white-label-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AdditionalWhiteLabelSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public AdditionalWhiteLabelSettingsWrapper getAdditionalWhiteLabelSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/rebranding/additional";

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

    TypeReference<AdditionalWhiteLabelSettingsWrapper> localVarReturnType = new TypeReference<AdditionalWhiteLabelSettingsWrapper>() {};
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
   * Get the company white label settings
   * Returns the company details that the About page and letters show as the vendor. This is the form the settings  page edits. Any signed-in user can call it, even when the portal payment has lapsed. The call is read-only.  The details apply to the whole installation, so all its portals return the same values. The answer has a  `Last-Modified` header. Send that value in `If-Modified-Since` to check for changes. If nothing changed, the  call returns 304 with an empty body. To show both a reseller and the original vendor, use  `GET api/2.0/settings/companywhitelabel`. To change the details, use  `POST api/2.0/settings/rebranding/company`.
   *
   * REST API Reference for getCompanyWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-company-white-label-settings/
   *
   * @return CompanyWhiteLabelSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CompanyWhiteLabelSettingsWrapper getCompanyWhiteLabelSettings() throws ApiException {
    return this.getCompanyWhiteLabelSettings(Collections.emptyMap());
  }


  /**
   * Get the company white label settings
   * Returns the company details that the About page and letters show as the vendor. This is the form the settings  page edits. Any signed-in user can call it, even when the portal payment has lapsed. The call is read-only.  The details apply to the whole installation, so all its portals return the same values. The answer has a  `Last-Modified` header. Send that value in `If-Modified-Since` to check for changes. If nothing changed, the  call returns 304 with an empty body. To show both a reseller and the original vendor, use  `GET api/2.0/settings/companywhitelabel`. To change the details, use  `POST api/2.0/settings/rebranding/company`.
   *
   * REST API Reference for getCompanyWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-company-white-label-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return CompanyWhiteLabelSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public CompanyWhiteLabelSettingsWrapper getCompanyWhiteLabelSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/rebranding/company";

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

    TypeReference<CompanyWhiteLabelSettingsWrapper> localVarReturnType = new TypeReference<CompanyWhiteLabelSettingsWrapper>() {};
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
   * Check the white label availability
   * Returns whether the current portal can change its branding. Requires the EditPortalSettings permission, which  the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The answer is `true`  only if the installation does not hide branding and the portal plan includes customization. If it is `false`,  every branding save call returns 402. This includes the logo and logo text saves under  `api/2.0/settings/whitelabel`. It also includes the company and help link saves under  `api/2.0/settings/rebranding`. The restore and delete calls work in both cases. The installation-wide branding  also needs a self-hosted installation, which this answer does not check.
   *
   * REST API Reference for getEnableWhitelabel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-enable-whitelabel/
   *
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getEnableWhitelabel() throws ApiException {
    return this.getEnableWhitelabel(Collections.emptyMap());
  }


  /**
   * Check the white label availability
   * Returns whether the current portal can change its branding. Requires the EditPortalSettings permission, which  the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The answer is `true`  only if the installation does not hide branding and the portal plan includes customization. If it is `false`,  every branding save call returns 402. This includes the logo and logo text saves under  `api/2.0/settings/whitelabel`. It also includes the company and help link saves under  `api/2.0/settings/rebranding`. The restore and delete calls work in both cases. The installation-wide branding  also needs a self-hosted installation, which this answer does not check.
   *
   * REST API Reference for getEnableWhitelabel Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-enable-whitelabel/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getEnableWhitelabel(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/enablewhitelabel";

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
   * Check the default logo text
   * Returns whether the current portal has no logo text of its own. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The answer has  `name` set to `logotext`. Its `default` is `true` while the portal has no stored text. Saving `ONLYOFFICE`  itself clears the setting, so `default` stays `true`. After `POST api/2.0/settings/whitelabel/logotext/save`  with another text, `default` becomes `false`. After `PUT api/2.0/settings/whitelabel/logotext/restore`, it  becomes `true` again. With `isDefault=true`, the call checks the installation-wide default text instead. To  check the logos, use `GET api/2.0/settings/whitelabel/logos/isdefault`.
   *
   * REST API Reference for getIsDefaultWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return IsDefaultWhiteLabelLogosWrapper
   * @throws ApiException if fails to make API call
   */
  public IsDefaultWhiteLabelLogosWrapper getIsDefaultWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.getIsDefaultWhiteLabelLogoText(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Check the default logo text
   * Returns whether the current portal has no logo text of its own. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. The call is read-only. The answer has  `name` set to `logotext`. Its `default` is `true` while the portal has no stored text. Saving `ONLYOFFICE`  itself clears the setting, so `default` stays `true`. After `POST api/2.0/settings/whitelabel/logotext/save`  with another text, `default` becomes `false`. After `PUT api/2.0/settings/whitelabel/logotext/restore`, it  becomes `true` again. With `isDefault=true`, the call checks the installation-wide default text instead. To  check the logos, use `GET api/2.0/settings/whitelabel/logos/isdefault`.
   *
   * REST API Reference for getIsDefaultWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return IsDefaultWhiteLabelLogosWrapper
   * @throws ApiException if fails to make API call
   */
  public IsDefaultWhiteLabelLogosWrapper getIsDefaultWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logotext/isdefault";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<IsDefaultWhiteLabelLogosWrapper> localVarReturnType = new TypeReference<IsDefaultWhiteLabelLogosWrapper>() {};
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
   * Check the default white label logos
   * Returns whether each logo slot of the current portal has no image of its own and shows the installation default.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call is read-only. The list includes the notification slot 8. So it has one entry more than `GET  api/2.0/settings/whitelabel/logos`. Each entry has the slot name in `name`. Its `default` is `true` until the  portal stores an image for the slot in either theme. Slot 8 always has the same `default` as the login-page slot  2. With `isDefault=true`, the call checks the installation-wide default logos instead. To get the logo URLs, use  `GET api/2.0/settings/whitelabel/logos`. To check the logo text, use `GET  api/2.0/settings/whitelabel/logotext/isdefault`.
   *
   * REST API Reference for getIsDefaultWhiteLabelLogos Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-white-label-logos/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return IsDefaultWhiteLabelLogosArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public IsDefaultWhiteLabelLogosArrayWrapper getIsDefaultWhiteLabelLogos(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.getIsDefaultWhiteLabelLogos(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Check the default white label logos
   * Returns whether each logo slot of the current portal has no image of its own and shows the installation default.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get  403. The call is read-only. The list includes the notification slot 8. So it has one entry more than `GET  api/2.0/settings/whitelabel/logos`. Each entry has the slot name in `name`. Its `default` is `true` until the  portal stores an image for the slot in either theme. Slot 8 always has the same `default` as the login-page slot  2. With `isDefault=true`, the call checks the installation-wide default logos instead. To get the logo URLs, use  `GET api/2.0/settings/whitelabel/logos`. To check the logo text, use `GET  api/2.0/settings/whitelabel/logotext/isdefault`.
   *
   * REST API Reference for getIsDefaultWhiteLabelLogos Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-default-white-label-logos/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return IsDefaultWhiteLabelLogosArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public IsDefaultWhiteLabelLogosArrayWrapper getIsDefaultWhiteLabelLogos(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logos/isdefault";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<IsDefaultWhiteLabelLogosArrayWrapper> localVarReturnType = new TypeReference<IsDefaultWhiteLabelLogosArrayWrapper>() {};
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
   * Get the licensor data
   * Returns the licensor details that the About page and letters show as the vendor. Any signed-in user can call  it. The call is read-only. The first item holds the details in effect. A reseller can replace them without  marking its details as the licensor. Then a second item holds the built-in ONLYOFFICE details, so the page can  show both. A single item means there is nothing else to show. The details apply to the whole installation, so  all its portals return the same list. To read the details in the form the settings page edits, use  `GET api/2.0/settings/rebranding/company`. To change them, use `POST api/2.0/settings/rebranding/company`.
   *
   * REST API Reference for getLicensorData Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-licensor-data/
   *
   * @return LicensorDetailsArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public LicensorDetailsArrayWrapper getLicensorData() throws ApiException {
    return this.getLicensorData(Collections.emptyMap());
  }


  /**
   * Get the licensor data
   * Returns the licensor details that the About page and letters show as the vendor. Any signed-in user can call  it. The call is read-only. The first item holds the details in effect. A reseller can replace them without  marking its details as the licensor. Then a second item holds the built-in ONLYOFFICE details, so the page can  show both. A single item means there is nothing else to show. The details apply to the whole installation, so  all its portals return the same list. To read the details in the form the settings page edits, use  `GET api/2.0/settings/rebranding/company`. To change them, use `POST api/2.0/settings/rebranding/company`.
   *
   * REST API Reference for getLicensorData Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-licensor-data/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return LicensorDetailsArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public LicensorDetailsArrayWrapper getLicensorData(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/companywhitelabel";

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

    TypeReference<LicensorDetailsArrayWrapper> localVarReturnType = new TypeReference<LicensorDetailsArrayWrapper>() {};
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
   * Get the white label logo text
   * Returns the logo text of the current portal. The answer is a string, not an object. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. If the portal has no stored text, the call returns `ONLYOFFICE`, even if the installation  default differs. To learn whether a text is stored, use `GET api/2.0/settings/whitelabel/logotext/isdefault`.  With `isDefault=true`, the call returns the installation-wide default text instead. The text is the same for  every user and is not translated. To get public branding without signing in, use  `GET api/2.0/settings/whitelabel/logos`.
   *
   * REST API Reference for getWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.getWhiteLabelLogoText(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Get the white label logo text
   * Returns the logo text of the current portal. The answer is a string, not an object. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. If the portal has no stored text, the call returns `ONLYOFFICE`, even if the installation  default differs. To learn whether a text is stored, use `GET api/2.0/settings/whitelabel/logotext/isdefault`.  With `isDefault=true`, the call returns the installation-wide default text instead. The text is the same for  every user and is not translated. To get public branding without signing in, use  `GET api/2.0/settings/whitelabel/logos`.
   *
   * REST API Reference for getWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper getWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logotext";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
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
   * Get the white label logos
   * Returns the logo slots of the current portal with the image URLs to show. Anyone can call it without signing in.  The call takes the portal from the request address. The call is read-only. Each item has the slot number in  `type`, its name, its image size, and the URLs in `path`. If `isDark` is `true`, the call fills only `dark`. If  `isDark` is `false`, it fills only `light`. Without `isDark`, the call fills both URLs. Then `dark` is empty for  a slot without a separate dark image. The list leaves out the notification slot 8, which only letters use. With  `isDefault=true`, the call returns the installation-wide default logos instead. To learn which slots have no  image of the portal's own, use `GET api/2.0/settings/whitelabel/logos/isdefault`.
   *
   * REST API Reference for getWhiteLabelLogos Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-white-label-logos/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return WhiteLabelItemArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public WhiteLabelItemArrayWrapper getWhiteLabelLogos(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.getWhiteLabelLogos(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Get the white label logos
   * Returns the logo slots of the current portal with the image URLs to show. Anyone can call it without signing in.  The call takes the portal from the request address. The call is read-only. Each item has the slot number in  `type`, its name, its image size, and the URLs in `path`. If `isDark` is `true`, the call fills only `dark`. If  `isDark` is `false`, it fills only `light`. Without `isDark`, the call fills both URLs. Then `dark` is empty for  a slot without a separate dark image. The list leaves out the notification slot 8, which only letters use. With  `isDefault=true`, the call returns the installation-wide default logos instead. To learn which slots have no  image of the portal's own, use `GET api/2.0/settings/whitelabel/logos/isdefault`.
   *
   * REST API Reference for getWhiteLabelLogos Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-white-label-logos/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return WhiteLabelItemArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public WhiteLabelItemArrayWrapper getWhiteLabelLogos(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logos";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<WhiteLabelItemArrayWrapper> localVarReturnType = new TypeReference<WhiteLabelItemArrayWrapper>() {};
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
   * Restore the white label logo text
   * Clears the logo text of the current portal. The portal then shows the built-in `ONLYOFFICE` again. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Unlike the save call, it works without a plan that includes customization. The call cannot be undone. To get  the old text back, save it again. You can repeat the call, and it returns `true` each time. It does not change  logo images. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the  call clears the installation-wide default text instead. Only a self-hosted installation without limited space  access allows this. Elsewhere the call returns 403.
   *
   * REST API Reference for restoreWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper restoreWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.restoreWhiteLabelLogoText(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Restore the white label logo text
   * Clears the logo text of the current portal. The portal then shows the built-in `ONLYOFFICE` again. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Unlike the save call, it works without a plan that includes customization. The call cannot be undone. To get  the old text back, save it again. You can repeat the call, and it returns `true` each time. It does not change  logo images. To reset them, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the  call clears the installation-wide default text instead. Only a self-hosted installation without limited space  access allows this. Elsewhere the call returns 403.
   *
   * REST API Reference for restoreWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper restoreWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logotext/restore";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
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
   * Restore the white label logos
   * Deletes all logo images of the current portal and brings back the built-in ones. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. Unlike  the save calls, it works without a plan that includes customization. The call deletes the stored image files,  so it cannot be undone. To get the images back, upload them again with  `POST api/2.0/settings/whitelabel/logos/save`. You can repeat the call, and it returns `true` each time. It  resets all slots together, not one by one. For a portal, it also resets the logo of older letter templates. It  does not change the logo text. To reset the text, use `PUT api/2.0/settings/whitelabel/logotext/restore`. With  `isDefault=true`, the call resets the installation-wide default logos instead. Only a self-hosted installation  without limited space access allows this. Elsewhere the call returns 403.
   *
   * REST API Reference for restoreWhiteLabelLogos Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-white-label-logos/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper restoreWhiteLabelLogos(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.restoreWhiteLabelLogos(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Restore the white label logos
   * Deletes all logo images of the current portal and brings back the built-in ones. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. Unlike  the save calls, it works without a plan that includes customization. The call deletes the stored image files,  so it cannot be undone. To get the images back, upload them again with  `POST api/2.0/settings/whitelabel/logos/save`. You can repeat the call, and it returns `true` each time. It  resets all slots together, not one by one. For a portal, it also resets the logo of older letter templates. It  does not change the logo text. To reset the text, use `PUT api/2.0/settings/whitelabel/logotext/restore`. With  `isDefault=true`, the call resets the installation-wide default logos instead. Only a self-hosted installation  without limited space access allows this. Elsewhere the call returns 403.
   *
   * REST API Reference for restoreWhiteLabelLogos Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/restore-white-label-logos/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper restoreWhiteLabelLogos(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logos/restore";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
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
   * Save the additional white label settings
   * Changes which help and community resources the interface shows. The `settings` object replaces the whole set,  so send every flag. The call stores a missing flag as `false`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation  without limited space access allows the call. Elsewhere, including a SaaS portal, it returns 403. If the plan  has no customization or the installation hides branding, the call returns 402. The flags apply to the whole  installation and reach all its portals. They control only whether entries show, not their addresses. The call  changes data and returns `true`. You can repeat it with the same body. To undo the call, use  `DELETE api/2.0/settings/rebranding/additional`. If `settings` is missing, the call returns 400.
   *
   * REST API Reference for saveAdditionalWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-additional-white-label-settings/
   *
   * @param additionalWhiteLabelSettingsRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveAdditionalWhiteLabelSettings(@javax.annotation.Nullable AdditionalWhiteLabelSettingsRequestDto additionalWhiteLabelSettingsRequestDto) throws ApiException {
    return this.saveAdditionalWhiteLabelSettings(additionalWhiteLabelSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the additional white label settings
   * Changes which help and community resources the interface shows. The `settings` object replaces the whole set,  so send every flag. The call stores a missing flag as `false`. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. Only a self-hosted installation  without limited space access allows the call. Elsewhere, including a SaaS portal, it returns 403. If the plan  has no customization or the installation hides branding, the call returns 402. The flags apply to the whole  installation and reach all its portals. They control only whether entries show, not their addresses. The call  changes data and returns `true`. You can repeat it with the same body. To undo the call, use  `DELETE api/2.0/settings/rebranding/additional`. If `settings` is missing, the call returns 400.
   *
   * REST API Reference for saveAdditionalWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-additional-white-label-settings/
   *
   * @param additionalWhiteLabelSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveAdditionalWhiteLabelSettings(@javax.annotation.Nullable AdditionalWhiteLabelSettingsRequestDto additionalWhiteLabelSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = additionalWhiteLabelSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/rebranding/additional";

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

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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
   * Save the company white label settings
   * Changes the company details that the About page and letters show as the vendor. The `settings` object replaces  the whole set, so send every field. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. Only a self-hosted installation without limited space access  allows the call. Elsewhere, including a SaaS portal, it returns 403. If the plan has no customization or the  installation hides branding, the call returns 402. The details apply to the whole installation and reach all  its portals. The call always stores `isLicensor` as `false`. It stores `hideAbout` only if the plan includes  branding. The call changes data and returns `true`. You can repeat it with the same body. To undo the call,  use `DELETE api/2.0/settings/rebranding/company`. The call returns 400 if `settings`, `email`, or `site` is  missing or not valid.
   *
   * REST API Reference for saveCompanyWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-company-white-label-settings/
   *
   * @param companyWhiteLabelSettingsRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveCompanyWhiteLabelSettings(@javax.annotation.Nullable CompanyWhiteLabelSettingsRequestDto companyWhiteLabelSettingsRequestDto) throws ApiException {
    return this.saveCompanyWhiteLabelSettings(companyWhiteLabelSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Save the company white label settings
   * Changes the company details that the About page and letters show as the vendor. The `settings` object replaces  the whole set, so send every field. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. Only a self-hosted installation without limited space access  allows the call. Elsewhere, including a SaaS portal, it returns 403. If the plan has no customization or the  installation hides branding, the call returns 402. The details apply to the whole installation and reach all  its portals. The call always stores `isLicensor` as `false`. It stores `hideAbout` only if the plan includes  branding. The call changes data and returns `true`. You can repeat it with the same body. To undo the call,  use `DELETE api/2.0/settings/rebranding/company`. The call returns 400 if `settings`, `email`, or `site` is  missing or not valid.
   *
   * REST API Reference for saveCompanyWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-company-white-label-settings/
   *
   * @param companyWhiteLabelSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveCompanyWhiteLabelSettings(@javax.annotation.Nullable CompanyWhiteLabelSettingsRequestDto companyWhiteLabelSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = companyWhiteLabelSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/rebranding/company";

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

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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
   * Save the white label logo text
   * Changes the logo text of the current portal. The portal shows it next to or instead of a logo, on the login  page, in editors, and in letters. The call reads only `logoText` from the body. An empty or blank text, or  `ONLYOFFICE` itself, clears the setting. This has the same effect as  `PUT api/2.0/settings/whitelabel/logotext/restore`. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. If the plan has no customization or the  installation hides branding, the call returns 402. The call changes data and returns `true`. You can repeat it  with the same body. It does not change logo images and does not draw the text into them. With  `isDefault=true`, the call changes the installation-wide default text instead. Only a self-hosted installation  without limited space access allows this. Elsewhere the call returns 403. If the text is too long, the call  returns 400. To read the text, use `GET api/2.0/settings/whitelabel/logotext`.
   *
   * REST API Reference for saveWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param whiteLabelRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, @javax.annotation.Nullable WhiteLabelRequestDto whiteLabelRequestDto) throws ApiException {
    return this.saveWhiteLabelLogoText(isDark, isDefault, whiteLabelRequestDto, Collections.emptyMap());
  }


  /**
   * Save the white label logo text
   * Changes the logo text of the current portal. The portal shows it next to or instead of a logo, on the login  page, in editors, and in letters. The call reads only `logoText` from the body. An empty or blank text, or  `ONLYOFFICE` itself, clears the setting. This has the same effect as  `PUT api/2.0/settings/whitelabel/logotext/restore`. Requires the EditPortalSettings permission, which the  portal owner and DocSpace admins have. Other callers get 403. If the plan has no customization or the  installation hides branding, the call returns 402. The call changes data and returns `true`. You can repeat it  with the same body. It does not change logo images and does not draw the text into them. With  `isDefault=true`, the call changes the installation-wide default text instead. Only a self-hosted installation  without limited space access allows this. Elsewhere the call returns 403. If the text is too long, the call  returns 400. To read the text, use `GET api/2.0/settings/whitelabel/logotext`.
   *
   * REST API Reference for saveWhiteLabelLogoText Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-logo-text/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param whiteLabelRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveWhiteLabelLogoText(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, @javax.annotation.Nullable WhiteLabelRequestDto whiteLabelRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = whiteLabelRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logotext/save";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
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

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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
   * Save the white label logos
   * Replaces logo images of the current portal. The portal shows them on the login page, in the menu, in editors,  and in letters. Each `logo` entry names a slot by its `type` number from  `GET api/2.0/settings/whitelabel/logos`. A slot left out of the request keeps its image. Only slots 1, 2, 6,  7, and 8 have a dark image. For other slots, the call ignores `dark`. Saving slot 2 also rebuilds the  notification logo, slot 8, from the light image. The call reads only `logo` from the body. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. If the  plan has no customization or the installation hides branding, the call returns 402. To check this first, use  `GET api/2.0/settings/enablewhitelabel`. The call changes data and returns `true`. You can repeat it with  base64 images. The call deletes a used temporary file, so a repeat must send that image again. To undo the  call, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the call changes the  installation-wide default logos instead. Only a self-hosted installation without limited space access allows  this. Elsewhere the call returns 403. The call also returns 400 if `logoText` is too long, although it does  not store the text. To upload image files, use `POST api/2.0/settings/whitelabel/logos/savefromfiles`.
   *
   * REST API Reference for saveWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-settings/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param whiteLabelRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveWhiteLabelSettings(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, @javax.annotation.Nullable WhiteLabelRequestDto whiteLabelRequestDto) throws ApiException {
    return this.saveWhiteLabelSettings(isDark, isDefault, whiteLabelRequestDto, Collections.emptyMap());
  }


  /**
   * Save the white label logos
   * Replaces logo images of the current portal. The portal shows them on the login page, in the menu, in editors,  and in letters. Each `logo` entry names a slot by its `type` number from  `GET api/2.0/settings/whitelabel/logos`. A slot left out of the request keeps its image. Only slots 1, 2, 6,  7, and 8 have a dark image. For other slots, the call ignores `dark`. Saving slot 2 also rebuilds the  notification logo, slot 8, from the light image. The call reads only `logo` from the body. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. If the  plan has no customization or the installation hides branding, the call returns 402. To check this first, use  `GET api/2.0/settings/enablewhitelabel`. The call changes data and returns `true`. You can repeat it with  base64 images. The call deletes a used temporary file, so a repeat must send that image again. To undo the  call, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the call changes the  installation-wide default logos instead. Only a self-hosted installation without limited space access allows  this. Elsewhere the call returns 403. The call also returns 400 if `logoText` is too long, although it does  not store the text. To upload image files, use `POST api/2.0/settings/whitelabel/logos/savefromfiles`.
   *
   * REST API Reference for saveWhiteLabelSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-settings/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param whiteLabelRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveWhiteLabelSettings(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, @javax.annotation.Nullable WhiteLabelRequestDto whiteLabelRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = whiteLabelRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logos/save";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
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

    TypeReference<BooleanWrapper> localVarReturnType = new TypeReference<BooleanWrapper>() {};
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
   * Save the logos from files
   * Replaces logo images of the current portal with files from a `multipart/form-data` request. The call ignores  form field names and reads each file name instead. A file name starts with the slot `type` number from  `GET api/2.0/settings/whitelabel/logos`. It ends with the image extension, as in `2.png`. A name that contains  `dark`, as in `2.dark.png`, sets the dark image of the slot. Only slots 1, 2, 6, 7, and 8 have a dark image.  For other slots, the call skips dark files. Slots without a file keep their image. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A  request without files also returns 403. If the plan has no customization or the installation hides branding,  the call returns 402. The call changes data and returns `true`. You can repeat it with the same files. To undo  the call, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the call changes the  installation-wide default logos instead. Only a self-hosted installation without limited space access allows  this. Elsewhere the call returns 403. To send images as base64, use  `POST api/2.0/settings/whitelabel/logos/save`.
   *
   * REST API Reference for saveWhiteLabelSettingsFromFiles Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-settings-from-files/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveWhiteLabelSettingsFromFiles(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault) throws ApiException {
    return this.saveWhiteLabelSettingsFromFiles(isDark, isDefault, Collections.emptyMap());
  }


  /**
   * Save the logos from files
   * Replaces logo images of the current portal with files from a `multipart/form-data` request. The call ignores  form field names and reads each file name instead. A file name starts with the slot `type` number from  `GET api/2.0/settings/whitelabel/logos`. It ends with the image extension, as in `2.png`. A name that contains  `dark`, as in `2.dark.png`, sets the dark image of the slot. Only slots 1, 2, 6, 7, and 8 have a dark image.  For other slots, the call skips dark files. Slots without a file keep their image. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. A  request without files also returns 403. If the plan has no customization or the installation hides branding,  the call returns 402. The call changes data and returns `true`. You can repeat it with the same files. To undo  the call, use `PUT api/2.0/settings/whitelabel/logos/restore`. With `isDefault=true`, the call changes the  installation-wide default logos instead. Only a self-hosted installation without limited space access allows  this. Elsewhere the call returns 403. To send images as base64, use  `POST api/2.0/settings/whitelabel/logos/save`.
   *
   * REST API Reference for saveWhiteLabelSettingsFromFiles Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-white-label-settings-from-files/
   *
   * @param isDark Which theme the answer is filled in for: `true` fills the dark image only, `false` the light one only.  Omitting it fills both, leaving the dark one empty for the slots that have no separate dark image. (optional)
   * @param isDefault Whether the installation-wide default branding is addressed instead of this portal own. Writing the default  branding is only allowed on a self-hosted installation; elsewhere it is refused with 403. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper saveWhiteLabelSettingsFromFiles(@javax.annotation.Nullable Boolean isDark, @javax.annotation.Nullable Boolean isDefault, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/whitelabel/logos/savefromfiles";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("isDark", isDark));
    localVarQueryParams.addAll(apiClient.parameterToPair("isDefault", isDefault));
      
    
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
