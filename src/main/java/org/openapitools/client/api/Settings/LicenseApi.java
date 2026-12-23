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
import org.openapitools.client.model.ErrorApiResponse;
import java.io.File;
import org.openapitools.client.model.StringWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class LicenseApi extends BaseApi {

  public LicenseApi() {
    super(Configuration.getDefaultApiClient());
  }

  public LicenseApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Activate a license
   * Activates the license file staged by `POST api/2.0/settings/license` on this Enterprise installation. The call  makes the staged file the active one and applies its quota and tariff to the portal. This replaces any trial in  force. Without a staged file, it applies the active license file again. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it. Read the result from the body, not from the status  code. An empty string means the license is now active. Any other string is a message that explains why the activation failed. The call  returns such a message for a missing or incorrect file, or a license the editing service rejects. It also  returns a message if the license starts later. The call records the acceptance of the license even if the  activation fails. On a SaaS or open-source installation, the call changes nothing. It returns a message that the  pricing plan does not support the option. The call works while the portal is unpaid.
   *
   * REST API Reference for acceptLicense Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/accept-license/
   *
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper acceptLicense() throws ApiException {
    return this.acceptLicense(Collections.emptyMap());
  }


  /**
   * Activate a license
   * Activates the license file staged by `POST api/2.0/settings/license` on this Enterprise installation. The call  makes the staged file the active one and applies its quota and tariff to the portal. This replaces any trial in  force. Without a staged file, it applies the active license file again. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it. Read the result from the body, not from the status  code. An empty string means the license is now active. Any other string is a message that explains why the activation failed. The call  returns such a message for a missing or incorrect file, or a license the editing service rejects. It also  returns a message if the license starts later. The call records the acceptance of the license even if the  activation fails. On a SaaS or open-source installation, the call changes nothing. It returns a message that the  pricing plan does not support the option. The call works while the portal is unpaid.
   *
   * REST API Reference for acceptLicense Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/accept-license/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper acceptLicense(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/license/accept";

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
   * Check if a license is required
   * Returns whether this installation still needs a license file. The setup wizard asks this before it offers a  license upload. Anyone can call it without signing in. The call is read-only, except that its tariff read may  start the 30-day trial. It returns `true` only for an Enterprise installation whose license file is not on disk  yet. The editing service must also run no trial of its own. While that trial runs, the call returns `false`. The  wizard then completes without a file. After that, the portal's trial ends by the day the editing service's trial  ends. If the portal's own trial already ended, the call still returns `true`. It asks the editing service only  about its trial, not the active license. It reuses the editing service's answer for up to 15 minutes. While the  service does not answer, the call uses its last answer for up to 3 days. With no answer known yet, a silent  service counts as no trial. It returns `false` on a SaaS or open-source installation, which needs no license. It  also returns `false` if the portal lets anyone in without an account, or hides the pricing section. The same  applies to an installation set up from cloud image metadata. So `false` does not mean the portal has a license.  An uploaded file makes the answer `false` only once it is activated, not on upload. To activate it, use `POST  api/2.0/settings/license/accept`. The call works while the portal is unpaid.
   *
   * REST API Reference for getIsLicenseRequired Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-license-required/
   *
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getIsLicenseRequired() throws ApiException {
    return this.getIsLicenseRequired(Collections.emptyMap());
  }


  /**
   * Check if a license is required
   * Returns whether this installation still needs a license file. The setup wizard asks this before it offers a  license upload. Anyone can call it without signing in. The call is read-only, except that its tariff read may  start the 30-day trial. It returns `true` only for an Enterprise installation whose license file is not on disk  yet. The editing service must also run no trial of its own. While that trial runs, the call returns `false`. The  wizard then completes without a file. After that, the portal's trial ends by the day the editing service's trial  ends. If the portal's own trial already ended, the call still returns `true`. It asks the editing service only  about its trial, not the active license. It reuses the editing service's answer for up to 15 minutes. While the  service does not answer, the call uses its last answer for up to 3 days. With no answer known yet, a silent  service counts as no trial. It returns `false` on a SaaS or open-source installation, which needs no license. It  also returns `false` if the portal lets anyone in without an account, or hides the pricing section. The same  applies to an installation set up from cloud image metadata. So `false` does not mean the portal has a license.  An uploaded file makes the answer `false` only once it is activated, not on upload. To activate it, use `POST  api/2.0/settings/license/accept`. The call works while the portal is unpaid.
   *
   * REST API Reference for getIsLicenseRequired Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-is-license-required/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper getIsLicenseRequired(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/license/required";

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
   * Refresh the license
   * Re-reads the license file of this Enterprise installation and applies its quota and tariff to the portal. So a  replaced file or a renewed license takes effect without a restart. If a file was staged by  `POST api/2.0/settings/license`, the call activates it. For the first activation, use  `POST api/2.0/settings/license/accept` instead. Requires a DocSpace admin. Other callers get 403. Despite the  `GET`, the call changes data. You can repeat it, and each call applies the same license again. The call returns  `true` when it applied the license. It returns `false` and changes nothing on a SaaS or open-source installation, which  has no license path. The call returns 402 if the file is missing, cannot be read, or has no customer id or  signature. It also returns 402 if the editing service does not confirm the license or reports another one. If  the license starts later, the call returns 400. The call works while the portal is unpaid.
   *
   * REST API Reference for refreshLicense Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/refresh-license/
   *
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper refreshLicense() throws ApiException {
    return this.refreshLicense(Collections.emptyMap());
  }


  /**
   * Refresh the license
   * Re-reads the license file of this Enterprise installation and applies its quota and tariff to the portal. So a  replaced file or a renewed license takes effect without a restart. If a file was staged by  `POST api/2.0/settings/license`, the call activates it. For the first activation, use  `POST api/2.0/settings/license/accept` instead. Requires a DocSpace admin. Other callers get 403. Despite the  `GET`, the call changes data. You can repeat it, and each call applies the same license again. The call returns  `true` when it applied the license. It returns `false` and changes nothing on a SaaS or open-source installation, which  has no license path. The call returns 402 if the file is missing, cannot be read, or has no customer id or  signature. It also returns 402 if the editing service does not confirm the license or reports another one. If  the license starts later, the call returns 400. The call works while the portal is unpaid.
   *
   * REST API Reference for refreshLicense Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/refresh-license/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper refreshLicense(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/license/refresh";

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
   * Upload a license
   * Uploads a license file for this Enterprise installation as `multipart/form-data` and stages it. The call reads  only the first entry of `Files` and ignores the rest. It checks the file but does not activate it. To activate  it, use `POST api/2.0/settings/license/accept`. Until then, the portal keeps its current license. Requires a  DocSpace admin, or a wizard or admin link token before the setup wizard is complete. Other callers get 403,  including such a token after the wizard is complete. The call changes data. A  new upload replaces the staged file, so you can repeat it. The call returns a localized text that you can show  to the user. For a license past its due date, the text adds the date when support and updates ended. The call  still accepts such a license. The call returns 400 if the request has no file or the license starts later. It  also returns 400 for a file that is empty, cannot be read, or has no customer ID or signature. It returns 415  on a SaaS or open-source installation, which takes no license file. An installation without a license path also  returns 415. The editing service checks the license  only at activation.
   *
   * REST API Reference for uploadLicense Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-license/
   *
   * @param files The license file, sent as `multipart/form-data`. Only the first entry is read and the rest are ignored, and a  request carrying none is refused with 400. A file that cannot be read as a license, that carries no customer  id or signature, or that was issued for the other edition fails the call; one whose start date has not  arrived yet is refused, while one already past its due date is still accepted. Staging only stores the file -  `POST api/2.0/settings/license/accept` puts it in force - and a file staged earlier is overwritten. (required)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper uploadLicense(@javax.annotation.Nonnull List<File> files) throws ApiException {
    return this.uploadLicense(files, Collections.emptyMap());
  }


  /**
   * Upload a license
   * Uploads a license file for this Enterprise installation as `multipart/form-data` and stages it. The call reads  only the first entry of `Files` and ignores the rest. It checks the file but does not activate it. To activate  it, use `POST api/2.0/settings/license/accept`. Until then, the portal keeps its current license. Requires a  DocSpace admin, or a wizard or admin link token before the setup wizard is complete. Other callers get 403,  including such a token after the wizard is complete. The call changes data. A  new upload replaces the staged file, so you can repeat it. The call returns a localized text that you can show  to the user. For a license past its due date, the text adds the date when support and updates ended. The call  still accepts such a license. The call returns 400 if the request has no file or the license starts later. It  also returns 400 for a file that is empty, cannot be read, or has no customer ID or signature. It returns 415  on a SaaS or open-source installation, which takes no license file. An installation without a license path also  returns 415. The editing service checks the license  only at activation.
   *
   * REST API Reference for uploadLicense Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-license/
   *
   * @param files The license file, sent as `multipart/form-data`. Only the first entry is read and the rest are ignored, and a  request carrying none is refused with 400. A file that cannot be read as a license, that carries no customer  id or signature, or that was issued for the other edition fails the call; one whose start date has not  arrived yet is refused, while one already past its due date is still accepted. Staging only stores the file -  `POST api/2.0/settings/license/accept` puts it in force - and a file staged earlier is overwritten. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper uploadLicense(@javax.annotation.Nonnull List<File> files, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'files' is set
    if (files == null) {
      throw new ApiException(400, "Missing the required parameter 'files' when calling uploadLicense");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/license";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    if (files != null)
      localVarFormParams.put("files", files);

    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      "multipart/form-data"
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
      "multipart/form-data"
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
