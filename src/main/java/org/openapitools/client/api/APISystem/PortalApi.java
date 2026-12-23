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

package org.openapitools.client.api.APISystem;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.LicenseQuotaReportResponseDto;
import org.openapitools.client.model.LicenseQuotaResponseDto;
import org.openapitools.client.model.PortalListResponseDto;
import org.openapitools.client.model.PortalNameValidationResponseDto;
import org.openapitools.client.model.PortalRegistrationResponseDto;
import org.openapitools.client.model.PortalRemovalResponseDto;
import org.openapitools.client.model.PortalSignInResponseDto;
import org.openapitools.client.model.PortalStatusResponseDto;
import org.openapitools.client.model.ProvisionPortalRequestDto;
import org.openapitools.client.model.RecaptchaType;
import org.openapitools.client.model.TenantModel;
import org.openapitools.client.model.TenantStatus;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class PortalApi extends BaseApi {

  public PortalApi() {
    super(Configuration.getDefaultApiClient());
  }

  public PortalApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Change a portal status
   * Changes a portal activation status with a value specified in the request.
   *
   * REST API Reference for changeStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-status/
   *
   * @param tenantModel  (optional)
   * @return PortalStatusResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalStatusResponseDto changeStatus(@javax.annotation.Nullable TenantModel tenantModel) throws ApiException {
    return this.changeStatus(tenantModel, Collections.emptyMap());
  }


  /**
   * Change a portal status
   * Changes a portal activation status with a value specified in the request.
   *
   * REST API Reference for changeStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-status/
   *
   * @param tenantModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalStatusResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalStatusResponseDto changeStatus(@javax.annotation.Nullable TenantModel tenantModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/status";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalStatusResponseDto> localVarReturnType = new TypeReference<PortalStatusResponseDto>() {};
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
   * Validate the portal name
   * Checks if the specified name is available to create a portal.
   *
   * REST API Reference for checkExistingNamePortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-existing-name-portal/
   *
   * @param tenantModel  (optional)
   * @return PortalNameValidationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalNameValidationResponseDto checkExistingNamePortal(@javax.annotation.Nullable TenantModel tenantModel) throws ApiException {
    return this.checkExistingNamePortal(tenantModel, Collections.emptyMap());
  }


  /**
   * Validate the portal name
   * Checks if the specified name is available to create a portal.
   *
   * REST API Reference for checkExistingNamePortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/check-existing-name-portal/
   *
   * @param tenantModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalNameValidationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalNameValidationResponseDto checkExistingNamePortal(@javax.annotation.Nullable TenantModel tenantModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/validateportalname";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalNameValidationResponseDto> localVarReturnType = new TypeReference<PortalNameValidationResponseDto>() {};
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
   * Generate the Document Server license quota report
   * Generates the Document Server license quota report.  Raises the `file.created` webhook for the report file it saves into the caller's personal section, unless there is no license quota data to report.
   *
   * REST API Reference for createDocumentServerLicenseQuotaReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-document-server-license-quota-report/
   *
   * @param useCache  (optional, default to true)
   * @return LicenseQuotaReportResponseDto
   * @throws ApiException if fails to make API call
   */
  public LicenseQuotaReportResponseDto createDocumentServerLicenseQuotaReport(@javax.annotation.Nullable Boolean useCache) throws ApiException {
    return this.createDocumentServerLicenseQuotaReport(useCache, Collections.emptyMap());
  }


  /**
   * Generate the Document Server license quota report
   * Generates the Document Server license quota report.  Raises the `file.created` webhook for the report file it saves into the caller's personal section, unless there is no license quota data to report.
   *
   * REST API Reference for createDocumentServerLicenseQuotaReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-document-server-license-quota-report/
   *
   * @param useCache  (optional, default to true)
   * @param additionalHeaders additionalHeaders for this call
   * @return LicenseQuotaReportResponseDto
   * @throws ApiException if fails to make API call
   */
  public LicenseQuotaReportResponseDto createDocumentServerLicenseQuotaReport(@javax.annotation.Nullable Boolean useCache, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/licensequota/report";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("useCache", useCache));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<LicenseQuotaReportResponseDto> localVarReturnType = new TypeReference<LicenseQuotaReportResponseDto>() {};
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
   * Get an Document Server license quota
   * Returns an Document Server license quota.
   *
   * REST API Reference for getDocumentServerLicenseQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-document-server-license-quota/
   *
   * @param useCache  (optional, default to true)
   * @return LicenseQuotaResponseDto
   * @throws ApiException if fails to make API call
   */
  public LicenseQuotaResponseDto getDocumentServerLicenseQuota(@javax.annotation.Nullable Boolean useCache) throws ApiException {
    return this.getDocumentServerLicenseQuota(useCache, Collections.emptyMap());
  }


  /**
   * Get an Document Server license quota
   * Returns an Document Server license quota.
   *
   * REST API Reference for getDocumentServerLicenseQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-document-server-license-quota/
   *
   * @param useCache  (optional, default to true)
   * @param additionalHeaders additionalHeaders for this call
   * @return LicenseQuotaResponseDto
   * @throws ApiException if fails to make API call
   */
  public LicenseQuotaResponseDto getDocumentServerLicenseQuota(@javax.annotation.Nullable Boolean useCache, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/licensequota";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("useCache", useCache));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<LicenseQuotaResponseDto> localVarReturnType = new TypeReference<LicenseQuotaResponseDto>() {};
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
   * Get portals
   * Returns a list of all the portals registered for the user with the email address specified in the request.
   *
   * REST API Reference for getPortals Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portals/
   *
   * @param portalName The portal name. (optional)
   * @param tenantId The tenant ID. (optional)
   * @param affiliateId The affiliate ID. (optional)
   * @param partnerId The partner ID. (optional)
   * @param campaign The portal campaign. (optional)
   * @param firstName The first name of the portal owner. (optional)
   * @param email The email address of the portal owner. (optional)
   * @param industry The tenant industry. (optional)
   * @param language The portal language. (optional)
   * @param lastName The last name of the portal owner. (optional)
   * @param module The name for the storage module to be configured. (optional)
   * @param password The password of the portal owner. (optional)
   * @param passwordHash The password hash. (optional)
   * @param phone The phone numberr of the portal owner. (optional)
   * @param recaptchaResponse The user's response to the CAPTCHA challenge. (optional)
   * @param recaptchaType The type of CAPTCHA validation used. (optional)
   * @param region The portal region. (optional)
   * @param awsRegion The portal AWS region. (optional)
   * @param status The tenant status. (optional)
   * @param skipWelcome Specifies whether to send the welcome email to the user or not. (optional)
   * @param timeZoneName The portal time zone name. (optional)
   * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not. (optional)
   * @param calls Specifies if the calls are available for the current tenant or not. (optional)
   * @param appKey The application key. (optional)
   * @param limitedAccessSpace Specifies whether the access to the space management is limited or not. (optional)
   * @param thirdPartyProfile The serialized third party profile. (optional)
   * @param provider The type of authentication provider (e.g., internal, Google, Azure). (optional)
   * @param accessToken The access token used for authentication with external providers. (optional)
   * @param codeOAuth The authorization code used for obtaining OAuth tokens. (optional)
   * @param statistics  (optional)
   * @return PortalListResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalListResponseDto getPortals(@javax.annotation.Nullable String portalName, @javax.annotation.Nullable Integer tenantId, @javax.annotation.Nullable String affiliateId, @javax.annotation.Nullable String partnerId, @javax.annotation.Nullable String campaign, @javax.annotation.Nullable String firstName, @javax.annotation.Nullable String email, @javax.annotation.Nullable Integer industry, @javax.annotation.Nullable String language, @javax.annotation.Nullable String lastName, @javax.annotation.Nullable String module, @javax.annotation.Nullable String password, @javax.annotation.Nullable String passwordHash, @javax.annotation.Nullable String phone, @javax.annotation.Nullable String recaptchaResponse, @javax.annotation.Nullable RecaptchaType recaptchaType, @javax.annotation.Nullable String region, @javax.annotation.Nullable String awsRegion, @javax.annotation.Nullable TenantStatus status, @javax.annotation.Nullable Boolean skipWelcome, @javax.annotation.Nullable String timeZoneName, @javax.annotation.Nullable Boolean spam, @javax.annotation.Nullable Boolean calls, @javax.annotation.Nullable String appKey, @javax.annotation.Nullable Boolean limitedAccessSpace, @javax.annotation.Nullable String thirdPartyProfile, @javax.annotation.Nullable String provider, @javax.annotation.Nullable String accessToken, @javax.annotation.Nullable String codeOAuth, @javax.annotation.Nullable Boolean statistics) throws ApiException {
    return this.getPortals(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth, statistics, Collections.emptyMap());
  }


  /**
   * Get portals
   * Returns a list of all the portals registered for the user with the email address specified in the request.
   *
   * REST API Reference for getPortals Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portals/
   *
   * @param portalName The portal name. (optional)
   * @param tenantId The tenant ID. (optional)
   * @param affiliateId The affiliate ID. (optional)
   * @param partnerId The partner ID. (optional)
   * @param campaign The portal campaign. (optional)
   * @param firstName The first name of the portal owner. (optional)
   * @param email The email address of the portal owner. (optional)
   * @param industry The tenant industry. (optional)
   * @param language The portal language. (optional)
   * @param lastName The last name of the portal owner. (optional)
   * @param module The name for the storage module to be configured. (optional)
   * @param password The password of the portal owner. (optional)
   * @param passwordHash The password hash. (optional)
   * @param phone The phone numberr of the portal owner. (optional)
   * @param recaptchaResponse The user's response to the CAPTCHA challenge. (optional)
   * @param recaptchaType The type of CAPTCHA validation used. (optional)
   * @param region The portal region. (optional)
   * @param awsRegion The portal AWS region. (optional)
   * @param status The tenant status. (optional)
   * @param skipWelcome Specifies whether to send the welcome email to the user or not. (optional)
   * @param timeZoneName The portal time zone name. (optional)
   * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not. (optional)
   * @param calls Specifies if the calls are available for the current tenant or not. (optional)
   * @param appKey The application key. (optional)
   * @param limitedAccessSpace Specifies whether the access to the space management is limited or not. (optional)
   * @param thirdPartyProfile The serialized third party profile. (optional)
   * @param provider The type of authentication provider (e.g., internal, Google, Azure). (optional)
   * @param accessToken The access token used for authentication with external providers. (optional)
   * @param codeOAuth The authorization code used for obtaining OAuth tokens. (optional)
   * @param statistics  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalListResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalListResponseDto getPortals(@javax.annotation.Nullable String portalName, @javax.annotation.Nullable Integer tenantId, @javax.annotation.Nullable String affiliateId, @javax.annotation.Nullable String partnerId, @javax.annotation.Nullable String campaign, @javax.annotation.Nullable String firstName, @javax.annotation.Nullable String email, @javax.annotation.Nullable Integer industry, @javax.annotation.Nullable String language, @javax.annotation.Nullable String lastName, @javax.annotation.Nullable String module, @javax.annotation.Nullable String password, @javax.annotation.Nullable String passwordHash, @javax.annotation.Nullable String phone, @javax.annotation.Nullable String recaptchaResponse, @javax.annotation.Nullable RecaptchaType recaptchaType, @javax.annotation.Nullable String region, @javax.annotation.Nullable String awsRegion, @javax.annotation.Nullable TenantStatus status, @javax.annotation.Nullable Boolean skipWelcome, @javax.annotation.Nullable String timeZoneName, @javax.annotation.Nullable Boolean spam, @javax.annotation.Nullable Boolean calls, @javax.annotation.Nullable String appKey, @javax.annotation.Nullable Boolean limitedAccessSpace, @javax.annotation.Nullable String thirdPartyProfile, @javax.annotation.Nullable String provider, @javax.annotation.Nullable String accessToken, @javax.annotation.Nullable String codeOAuth, @javax.annotation.Nullable Boolean statistics, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/get";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("portalName", portalName));
    localVarQueryParams.addAll(apiClient.parameterToPair("tenantId", tenantId));
    localVarQueryParams.addAll(apiClient.parameterToPair("affiliateId", affiliateId));
    localVarQueryParams.addAll(apiClient.parameterToPair("partnerId", partnerId));
    localVarQueryParams.addAll(apiClient.parameterToPair("campaign", campaign));
    localVarQueryParams.addAll(apiClient.parameterToPair("firstName", firstName));
    localVarQueryParams.addAll(apiClient.parameterToPair("email", email));
    localVarQueryParams.addAll(apiClient.parameterToPair("industry", industry));
    localVarQueryParams.addAll(apiClient.parameterToPair("language", language));
    localVarQueryParams.addAll(apiClient.parameterToPair("lastName", lastName));
    localVarQueryParams.addAll(apiClient.parameterToPair("module", module));
    localVarQueryParams.addAll(apiClient.parameterToPair("password", password));
    localVarQueryParams.addAll(apiClient.parameterToPair("passwordHash", passwordHash));
    localVarQueryParams.addAll(apiClient.parameterToPair("phone", phone));
    localVarQueryParams.addAll(apiClient.parameterToPair("recaptchaResponse", recaptchaResponse));
    localVarQueryParams.addAll(apiClient.parameterToPair("recaptchaType", recaptchaType));
    localVarQueryParams.addAll(apiClient.parameterToPair("region", region));
    localVarQueryParams.addAll(apiClient.parameterToPair("awsRegion", awsRegion));
    localVarQueryParams.addAll(apiClient.parameterToPair("status", status));
    localVarQueryParams.addAll(apiClient.parameterToPair("skipWelcome", skipWelcome));
    localVarQueryParams.addAll(apiClient.parameterToPair("timeZoneName", timeZoneName));
    localVarQueryParams.addAll(apiClient.parameterToPair("spam", spam));
    localVarQueryParams.addAll(apiClient.parameterToPair("calls", calls));
    localVarQueryParams.addAll(apiClient.parameterToPair("appKey", appKey));
    localVarQueryParams.addAll(apiClient.parameterToPair("limitedAccessSpace", limitedAccessSpace));
    localVarQueryParams.addAll(apiClient.parameterToPair("thirdPartyProfile", thirdPartyProfile));
    localVarQueryParams.addAll(apiClient.parameterToPair("provider", provider));
    localVarQueryParams.addAll(apiClient.parameterToPair("accessToken", accessToken));
    localVarQueryParams.addAll(apiClient.parameterToPair("codeOAuth", codeOAuth));
    localVarQueryParams.addAll(apiClient.parameterToPair("statistics", statistics));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalListResponseDto> localVarReturnType = new TypeReference<PortalListResponseDto>() {};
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
   * Provision a portal with an OAuth provider
   * Registers a new portal and immediately configures the specified OAuth provider, so the owner can sign in  without a password. Supports any provider registered in the system.  Provider keys are matched to the consumer's managed keys by conventional suffix (clientId, clientSecret,  baseUrl, redirectUrl/redirectUri).
   *
   * REST API Reference for provision Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/provision/
   *
   * @param provisionPortalRequestDto  (optional)
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public PortalRegistrationResponseDto provision(@javax.annotation.Nullable ProvisionPortalRequestDto provisionPortalRequestDto) throws ApiException {
    return this.provision(provisionPortalRequestDto, Collections.emptyMap());
  }


  /**
   * Provision a portal with an OAuth provider
   * Registers a new portal and immediately configures the specified OAuth provider, so the owner can sign in  without a password. Supports any provider registered in the system.  Provider keys are matched to the consumer's managed keys by conventional suffix (clientId, clientSecret,  baseUrl, redirectUrl/redirectUri).
   *
   * REST API Reference for provision Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/provision/
   *
   * @param provisionPortalRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   * @deprecated
   */
  @Deprecated
  public PortalRegistrationResponseDto provision(@javax.annotation.Nullable ProvisionPortalRequestDto provisionPortalRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = provisionPortalRequestDto;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/provision";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalRegistrationResponseDto> localVarReturnType = new TypeReference<PortalRegistrationResponseDto>() {};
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
   * Register a portal
   * Creates a portal with its owner account from the request body. The answer has a sign-in link for the owner in  `reference` and the new portal in `tenant`. The call changes data. Do not repeat it. A repeated call with the  same `portalName` returns 400. The call returns 400 if a field is invalid or too long. A password that breaks  the password policy also returns 400. It also returns 400 for a taken portal name or a wrong reCAPTCHA  response. Too many registrations from one network address also return 400. If the server fails while saving  the portal or after it, the call returns 500. A portal saved before that failure stays registered.
   *
   * REST API Reference for register Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register/
   *
   * @param tenantModel  (optional)
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRegistrationResponseDto register(@javax.annotation.Nullable TenantModel tenantModel) throws ApiException {
    return this.register(tenantModel, Collections.emptyMap());
  }


  /**
   * Register a portal
   * Creates a portal with its owner account from the request body. The answer has a sign-in link for the owner in  `reference` and the new portal in `tenant`. The call changes data. Do not repeat it. A repeated call with the  same `portalName` returns 400. The call returns 400 if a field is invalid or too long. A password that breaks  the password policy also returns 400. It also returns 400 for a taken portal name or a wrong reCAPTCHA  response. Too many registrations from one network address also return 400. If the server fails while saving  the portal or after it, the call returns 500. A portal saved before that failure stays registered.
   *
   * REST API Reference for register Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register/
   *
   * @param tenantModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRegistrationResponseDto register(@javax.annotation.Nullable TenantModel tenantModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/register";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalRegistrationResponseDto> localVarReturnType = new TypeReference<PortalRegistrationResponseDto>() {};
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
   * Register a portal by email
   * Registers a new portal by email with the parameters specified in the request.
   *
   * REST API Reference for registerByEmail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-email/
   *
   * @param tenantModel  (optional)
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRegistrationResponseDto registerByEmail(@javax.annotation.Nullable TenantModel tenantModel) throws ApiException {
    return this.registerByEmail(tenantModel, Collections.emptyMap());
  }


  /**
   * Register a portal by email
   * Registers a new portal by email with the parameters specified in the request.
   *
   * REST API Reference for registerByEmail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-email/
   *
   * @param tenantModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRegistrationResponseDto registerByEmail(@javax.annotation.Nullable TenantModel tenantModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/registerbyemail";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalRegistrationResponseDto> localVarReturnType = new TypeReference<PortalRegistrationResponseDto>() {};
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
   * Register a portal by OAuth
   * Registers a new portal by OAuth with the parameters specified in the request.
   *
   * REST API Reference for registerByOAuth Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-oauth/
   *
   * @param tenantModel  (optional)
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRegistrationResponseDto registerByOAuth(@javax.annotation.Nullable TenantModel tenantModel) throws ApiException {
    return this.registerByOAuth(tenantModel, Collections.emptyMap());
  }


  /**
   * Register a portal by OAuth
   * Registers a new portal by OAuth with the parameters specified in the request.
   *
   * REST API Reference for registerByOAuth Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/register-by-oauth/
   *
   * @param tenantModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalRegistrationResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRegistrationResponseDto registerByOAuth(@javax.annotation.Nullable TenantModel tenantModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/registerbyoauth";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalRegistrationResponseDto> localVarReturnType = new TypeReference<PortalRegistrationResponseDto>() {};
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
   * Remove a portal
   * Deletes a portal with a name specified in the request.
   *
   * REST API Reference for remove Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove/
   *
   * @param portalName The portal name. (optional)
   * @param tenantId The tenant ID. (optional)
   * @param affiliateId The affiliate ID. (optional)
   * @param partnerId The partner ID. (optional)
   * @param campaign The portal campaign. (optional)
   * @param firstName The first name of the portal owner. (optional)
   * @param email The email address of the portal owner. (optional)
   * @param industry The tenant industry. (optional)
   * @param language The portal language. (optional)
   * @param lastName The last name of the portal owner. (optional)
   * @param module The name for the storage module to be configured. (optional)
   * @param password The password of the portal owner. (optional)
   * @param passwordHash The password hash. (optional)
   * @param phone The phone numberr of the portal owner. (optional)
   * @param recaptchaResponse The user's response to the CAPTCHA challenge. (optional)
   * @param recaptchaType The type of CAPTCHA validation used. (optional)
   * @param region The portal region. (optional)
   * @param awsRegion The portal AWS region. (optional)
   * @param status The tenant status. (optional)
   * @param skipWelcome Specifies whether to send the welcome email to the user or not. (optional)
   * @param timeZoneName The portal time zone name. (optional)
   * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not. (optional)
   * @param calls Specifies if the calls are available for the current tenant or not. (optional)
   * @param appKey The application key. (optional)
   * @param limitedAccessSpace Specifies whether the access to the space management is limited or not. (optional)
   * @param thirdPartyProfile The serialized third party profile. (optional)
   * @param provider The type of authentication provider (e.g., internal, Google, Azure). (optional)
   * @param accessToken The access token used for authentication with external providers. (optional)
   * @param codeOAuth The authorization code used for obtaining OAuth tokens. (optional)
   * @return PortalRemovalResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRemovalResponseDto remove(@javax.annotation.Nullable String portalName, @javax.annotation.Nullable Integer tenantId, @javax.annotation.Nullable String affiliateId, @javax.annotation.Nullable String partnerId, @javax.annotation.Nullable String campaign, @javax.annotation.Nullable String firstName, @javax.annotation.Nullable String email, @javax.annotation.Nullable Integer industry, @javax.annotation.Nullable String language, @javax.annotation.Nullable String lastName, @javax.annotation.Nullable String module, @javax.annotation.Nullable String password, @javax.annotation.Nullable String passwordHash, @javax.annotation.Nullable String phone, @javax.annotation.Nullable String recaptchaResponse, @javax.annotation.Nullable RecaptchaType recaptchaType, @javax.annotation.Nullable String region, @javax.annotation.Nullable String awsRegion, @javax.annotation.Nullable TenantStatus status, @javax.annotation.Nullable Boolean skipWelcome, @javax.annotation.Nullable String timeZoneName, @javax.annotation.Nullable Boolean spam, @javax.annotation.Nullable Boolean calls, @javax.annotation.Nullable String appKey, @javax.annotation.Nullable Boolean limitedAccessSpace, @javax.annotation.Nullable String thirdPartyProfile, @javax.annotation.Nullable String provider, @javax.annotation.Nullable String accessToken, @javax.annotation.Nullable String codeOAuth) throws ApiException {
    return this.remove(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth, Collections.emptyMap());
  }


  /**
   * Remove a portal
   * Deletes a portal with a name specified in the request.
   *
   * REST API Reference for remove Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/remove/
   *
   * @param portalName The portal name. (optional)
   * @param tenantId The tenant ID. (optional)
   * @param affiliateId The affiliate ID. (optional)
   * @param partnerId The partner ID. (optional)
   * @param campaign The portal campaign. (optional)
   * @param firstName The first name of the portal owner. (optional)
   * @param email The email address of the portal owner. (optional)
   * @param industry The tenant industry. (optional)
   * @param language The portal language. (optional)
   * @param lastName The last name of the portal owner. (optional)
   * @param module The name for the storage module to be configured. (optional)
   * @param password The password of the portal owner. (optional)
   * @param passwordHash The password hash. (optional)
   * @param phone The phone numberr of the portal owner. (optional)
   * @param recaptchaResponse The user's response to the CAPTCHA challenge. (optional)
   * @param recaptchaType The type of CAPTCHA validation used. (optional)
   * @param region The portal region. (optional)
   * @param awsRegion The portal AWS region. (optional)
   * @param status The tenant status. (optional)
   * @param skipWelcome Specifies whether to send the welcome email to the user or not. (optional)
   * @param timeZoneName The portal time zone name. (optional)
   * @param spam Specifies if the ONLYOFFICE newsletter is allowed or not. (optional)
   * @param calls Specifies if the calls are available for the current tenant or not. (optional)
   * @param appKey The application key. (optional)
   * @param limitedAccessSpace Specifies whether the access to the space management is limited or not. (optional)
   * @param thirdPartyProfile The serialized third party profile. (optional)
   * @param provider The type of authentication provider (e.g., internal, Google, Azure). (optional)
   * @param accessToken The access token used for authentication with external providers. (optional)
   * @param codeOAuth The authorization code used for obtaining OAuth tokens. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalRemovalResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalRemovalResponseDto remove(@javax.annotation.Nullable String portalName, @javax.annotation.Nullable Integer tenantId, @javax.annotation.Nullable String affiliateId, @javax.annotation.Nullable String partnerId, @javax.annotation.Nullable String campaign, @javax.annotation.Nullable String firstName, @javax.annotation.Nullable String email, @javax.annotation.Nullable Integer industry, @javax.annotation.Nullable String language, @javax.annotation.Nullable String lastName, @javax.annotation.Nullable String module, @javax.annotation.Nullable String password, @javax.annotation.Nullable String passwordHash, @javax.annotation.Nullable String phone, @javax.annotation.Nullable String recaptchaResponse, @javax.annotation.Nullable RecaptchaType recaptchaType, @javax.annotation.Nullable String region, @javax.annotation.Nullable String awsRegion, @javax.annotation.Nullable TenantStatus status, @javax.annotation.Nullable Boolean skipWelcome, @javax.annotation.Nullable String timeZoneName, @javax.annotation.Nullable Boolean spam, @javax.annotation.Nullable Boolean calls, @javax.annotation.Nullable String appKey, @javax.annotation.Nullable Boolean limitedAccessSpace, @javax.annotation.Nullable String thirdPartyProfile, @javax.annotation.Nullable String provider, @javax.annotation.Nullable String accessToken, @javax.annotation.Nullable String codeOAuth, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/remove";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("portalName", portalName));
    localVarQueryParams.addAll(apiClient.parameterToPair("tenantId", tenantId));
    localVarQueryParams.addAll(apiClient.parameterToPair("affiliateId", affiliateId));
    localVarQueryParams.addAll(apiClient.parameterToPair("partnerId", partnerId));
    localVarQueryParams.addAll(apiClient.parameterToPair("campaign", campaign));
    localVarQueryParams.addAll(apiClient.parameterToPair("firstName", firstName));
    localVarQueryParams.addAll(apiClient.parameterToPair("email", email));
    localVarQueryParams.addAll(apiClient.parameterToPair("industry", industry));
    localVarQueryParams.addAll(apiClient.parameterToPair("language", language));
    localVarQueryParams.addAll(apiClient.parameterToPair("lastName", lastName));
    localVarQueryParams.addAll(apiClient.parameterToPair("module", module));
    localVarQueryParams.addAll(apiClient.parameterToPair("password", password));
    localVarQueryParams.addAll(apiClient.parameterToPair("passwordHash", passwordHash));
    localVarQueryParams.addAll(apiClient.parameterToPair("phone", phone));
    localVarQueryParams.addAll(apiClient.parameterToPair("recaptchaResponse", recaptchaResponse));
    localVarQueryParams.addAll(apiClient.parameterToPair("recaptchaType", recaptchaType));
    localVarQueryParams.addAll(apiClient.parameterToPair("region", region));
    localVarQueryParams.addAll(apiClient.parameterToPair("awsRegion", awsRegion));
    localVarQueryParams.addAll(apiClient.parameterToPair("status", status));
    localVarQueryParams.addAll(apiClient.parameterToPair("skipWelcome", skipWelcome));
    localVarQueryParams.addAll(apiClient.parameterToPair("timeZoneName", timeZoneName));
    localVarQueryParams.addAll(apiClient.parameterToPair("spam", spam));
    localVarQueryParams.addAll(apiClient.parameterToPair("calls", calls));
    localVarQueryParams.addAll(apiClient.parameterToPair("appKey", appKey));
    localVarQueryParams.addAll(apiClient.parameterToPair("limitedAccessSpace", limitedAccessSpace));
    localVarQueryParams.addAll(apiClient.parameterToPair("thirdPartyProfile", thirdPartyProfile));
    localVarQueryParams.addAll(apiClient.parameterToPair("provider", provider));
    localVarQueryParams.addAll(apiClient.parameterToPair("accessToken", accessToken));
    localVarQueryParams.addAll(apiClient.parameterToPair("codeOAuth", codeOAuth));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalRemovalResponseDto> localVarReturnType = new TypeReference<PortalRemovalResponseDto>() {};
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
   * Sign in to the portal
   * Returns the portals of the installation where an account has the email address and password hash of the body.  Each item has a sign-in link for that portal. With a third-party profile in the body, the call lists the portals  of that profile instead. Anyone can call it without signing in. The call changes no data and does not sign the  caller in. It counts each call as an attempt of the network address. After too many attempts, the call needs a  reCAPTCHA response. Without  one, the call returns 403. With a wrong one, it returns 401. If no portal has an account with these  credentials, the call returns 401. If `email` or `passwordHash` is empty, the call returns 400.
   *
   * REST API Reference for signInToPortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/sign-in-to-portal/
   *
   * @param tenantModel  (optional)
   * @return PortalSignInResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalSignInResponseDto signInToPortal(@javax.annotation.Nullable TenantModel tenantModel) throws ApiException {
    return this.signInToPortal(tenantModel, Collections.emptyMap());
  }


  /**
   * Sign in to the portal
   * Returns the portals of the installation where an account has the email address and password hash of the body.  Each item has a sign-in link for that portal. With a third-party profile in the body, the call lists the portals  of that profile instead. Anyone can call it without signing in. The call changes no data and does not sign the  caller in. It counts each call as an attempt of the network address. After too many attempts, the call needs a  reCAPTCHA response. Without  one, the call returns 403. With a wrong one, it returns 401. If no portal has an account with these  credentials, the call returns 401. If `email` or `passwordHash` is empty, the call returns 400.
   *
   * REST API Reference for signInToPortal Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/sign-in-to-portal/
   *
   * @param tenantModel  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return PortalSignInResponseDto
   * @throws ApiException if fails to make API call
   */
  public PortalSignInResponseDto signInToPortal(@javax.annotation.Nullable TenantModel tenantModel, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantModel;
    
    // create path and map variables
    String localVarPath = "/apisystem/portal/signin";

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
      "application/json", "application/xml", "text/xml", "application/*+xml"
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<PortalSignInResponseDto> localVarReturnType = new TypeReference<PortalSignInResponseDto>() {};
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
      "application/json", "application/xml", "text/xml", "application/*+xml"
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
