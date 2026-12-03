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

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.SmtpOperationStatusWrapper;
import org.openapitools.client.model.SmtpSettingsDto;
import org.openapitools.client.model.SmtpSettingsWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SMTPSettingsApi extends BaseApi {

  public SMTPSettingsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SMTPSettingsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get SMTP test status
   * Returns the state of the SMTP test email that `GET api/2.0/smtpsettings/smtp/test` started for the portal.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. This is the call to  poll. Repeat it until `completed` is true. The call changes data only once. The first answer with `completed`  true deletes the finished job. So keep `error` from that answer. If `error` is empty, the mail server accepted the email. An empty answer  means that no test was started, or its result was already returned.
   *
   * REST API Reference for getSmtpOperationStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-operation-status/
   *
   * @return SmtpOperationStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpOperationStatusWrapper getSmtpOperationStatus() throws ApiException {
    return this.getSmtpOperationStatus(Collections.emptyMap());
  }


  /**
   * Get SMTP test status
   * Returns the state of the SMTP test email that `GET api/2.0/smtpsettings/smtp/test` started for the portal.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. This is the call to  poll. Repeat it until `completed` is true. The call changes data only once. The first answer with `completed`  true deletes the finished job. So keep `error` from that answer. If `error` is empty, the mail server accepted the email. An empty answer  means that no test was started, or its result was already returned.
   *
   * REST API Reference for getSmtpOperationStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-operation-status/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SmtpOperationStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpOperationStatusWrapper getSmtpOperationStatus(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/smtpsettings/smtp/test/status";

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

    TypeReference<SmtpOperationStatusWrapper> localVarReturnType = new TypeReference<SmtpOperationStatusWrapper>() {};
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
   * Get SMTP settings
   * Returns the SMTP settings that the portal sends its mail through. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned  off for the portal, the call returns 402. The call is read-only. If `isDefaultSettings` is true, the portal has  no settings of its own and uses those of the installation. A standalone installation then returns its values,  and a cloud portal returns empty fields. The password in `credentialsUserPassword` is always empty. So ask the  user for it before you save the settings again. To check that the mail server accepts mail, use  `GET api/2.0/smtpsettings/smtp/test`.
   *
   * REST API Reference for getSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-settings/
   *
   * @return SmtpSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpSettingsWrapper getSmtpSettings() throws ApiException {
    return this.getSmtpSettings(Collections.emptyMap());
  }


  /**
   * Get SMTP settings
   * Returns the SMTP settings that the portal sends its mail through. Requires the EditPortalSettings permission,  which the portal owner and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned  off for the portal, the call returns 402. The call is read-only. If `isDefaultSettings` is true, the portal has  no settings of its own and uses those of the installation. A standalone installation then returns its values,  and a cloud portal returns empty fields. The password in `credentialsUserPassword` is always empty. So ask the  user for it before you save the settings again. To check that the mail server accepts mail, use  `GET api/2.0/smtpsettings/smtp/test`.
   *
   * REST API Reference for getSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-smtp-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SmtpSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpSettingsWrapper getSmtpSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/smtpsettings/smtp";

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

    TypeReference<SmtpSettingsWrapper> localVarReturnType = new TypeReference<SmtpSettingsWrapper>() {};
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
   * Reset SMTP settings
   * Deletes the SMTP settings of the portal. After this call, the portal uses the mail settings of the  installation. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The  call cannot be undone. To use the deleted settings again, save them with `POST api/2.0/smtpsettings/smtp`.  You can repeat the call. If the portal has no settings of its own, it changes nothing. The call returns the  settings now in use, with `isDefaultSettings` true. A standalone installation returns its values, and a cloud  portal returns empty fields. The password is always empty.
   *
   * REST API Reference for resetSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-smtp-settings/
   *
   * @return SmtpSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpSettingsWrapper resetSmtpSettings() throws ApiException {
    return this.resetSmtpSettings(Collections.emptyMap());
  }


  /**
   * Reset SMTP settings
   * Deletes the SMTP settings of the portal. After this call, the portal uses the mail settings of the  installation. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The  call cannot be undone. To use the deleted settings again, save them with `POST api/2.0/smtpsettings/smtp`.  You can repeat the call. If the portal has no settings of its own, it changes nothing. The call returns the  settings now in use, with `isDefaultSettings` true. A standalone installation returns its values, and a cloud  portal returns empty fields. The password is always empty.
   *
   * REST API Reference for resetSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/reset-smtp-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SmtpSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpSettingsWrapper resetSmtpSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/smtpsettings/smtp";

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

    TypeReference<SmtpSettingsWrapper> localVarReturnType = new TypeReference<SmtpSettingsWrapper>() {};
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
   * Save SMTP settings
   * Saves the SMTP settings of the portal and replaces the saved ones or the settings of the installation.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The call changes  data. You can repeat it with the same body. The portal uses the new settings for its next email. The call does not  connect to `host` or check the settings. To check them, use `GET api/2.0/smtpsettings/smtp/test` after this  call. If `port` is omitted, the portal saves `25`. The call does not save `useNtlm`, so the portal never signs  in with NTLM. It returns the saved settings with an empty password. The call returns 400 if `host` or  `senderAddress` is empty, or `senderDisplayName` is missing. It also returns 400 if `enableAuth` is true and  `credentialsUserName` or `credentialsUserPassword` is empty. It also returns 400 if a text field is too long or  `port` is out of range. Nothing is saved after a 400. To return to the settings of the installation, use  `DELETE api/2.0/smtpsettings/smtp`.
   *
   * REST API Reference for saveSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-smtp-settings/
   *
   * @param smtpSettingsDto  (optional)
   * @return SmtpSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpSettingsWrapper saveSmtpSettings(@javax.annotation.Nullable SmtpSettingsDto smtpSettingsDto) throws ApiException {
    return this.saveSmtpSettings(smtpSettingsDto, Collections.emptyMap());
  }


  /**
   * Save SMTP settings
   * Saves the SMTP settings of the portal and replaces the saved ones or the settings of the installation.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. If the SMTP settings section is turned off for the portal, the call returns 402. The call changes  data. You can repeat it with the same body. The portal uses the new settings for its next email. The call does not  connect to `host` or check the settings. To check them, use `GET api/2.0/smtpsettings/smtp/test` after this  call. If `port` is omitted, the portal saves `25`. The call does not save `useNtlm`, so the portal never signs  in with NTLM. It returns the saved settings with an empty password. The call returns 400 if `host` or  `senderAddress` is empty, or `senderDisplayName` is missing. It also returns 400 if `enableAuth` is true and  `credentialsUserName` or `credentialsUserPassword` is empty. It also returns 400 if a text field is too long or  `port` is out of range. Nothing is saved after a 400. To return to the settings of the installation, use  `DELETE api/2.0/smtpsettings/smtp`.
   *
   * REST API Reference for saveSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/save-smtp-settings/
   *
   * @param smtpSettingsDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return SmtpSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpSettingsWrapper saveSmtpSettings(@javax.annotation.Nullable SmtpSettingsDto smtpSettingsDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = smtpSettingsDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/smtpsettings/smtp";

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

    TypeReference<SmtpSettingsWrapper> localVarReturnType = new TypeReference<SmtpSettingsWrapper>() {};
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
   * Test SMTP settings
   * Starts a job that sends a test email through the saved SMTP settings of the portal. The portal sends it to the  email address of the caller. First, save the settings with `POST api/2.0/smtpsettings/smtp`. Without them, the  job uses the settings of the installation. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned off for the portal, the  call returns 402. The call queues work and sends an email. While a test runs, a repeated call returns the same  job. After the test ends, each call sends another email. The call returns before the email is sent. Repeat  `GET api/2.0/smtpsettings/smtp/test/status` until `completed` is true. Then an empty `error` means that the  mail server accepted the email. Otherwise, `error` holds the reason. A failed test does not make the request  fail. By default, the limit is 5 calls in 15 minutes per user. More calls return 429.
   *
   * REST API Reference for testSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/test-smtp-settings/
   *
   * @return SmtpOperationStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpOperationStatusWrapper testSmtpSettings() throws ApiException {
    return this.testSmtpSettings(Collections.emptyMap());
  }


  /**
   * Test SMTP settings
   * Starts a job that sends a test email through the saved SMTP settings of the portal. The portal sends it to the  email address of the caller. First, save the settings with `POST api/2.0/smtpsettings/smtp`. Without them, the  job uses the settings of the installation. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. If the SMTP settings section is turned off for the portal, the  call returns 402. The call queues work and sends an email. While a test runs, a repeated call returns the same  job. After the test ends, each call sends another email. The call returns before the email is sent. Repeat  `GET api/2.0/smtpsettings/smtp/test/status` until `completed` is true. Then an empty `error` means that the  mail server accepted the email. Otherwise, `error` holds the reason. A failed test does not make the request  fail. By default, the limit is 5 calls in 15 minutes per user. More calls return 429.
   *
   * REST API Reference for testSmtpSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/test-smtp-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return SmtpOperationStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public SmtpOperationStatusWrapper testSmtpSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/smtpsettings/smtp/test";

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

    TypeReference<SmtpOperationStatusWrapper> localVarReturnType = new TypeReference<SmtpOperationStatusWrapper>() {};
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
