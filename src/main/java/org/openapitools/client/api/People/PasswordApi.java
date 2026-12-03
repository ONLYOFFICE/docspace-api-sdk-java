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

package org.openapitools.client.api.People;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ChangePasswordRequest;
import org.openapitools.client.model.EmailMemberRequestDto;
import org.openapitools.client.model.EmployeeFullWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StringWrapper;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class PasswordApi extends BaseApi {

  public PasswordApi() {
    super(Configuration.getDefaultApiClient());
  }

  public PasswordApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Change a user password
   * Sets a new password for an account. This is the last step of a password change or a password recovery. Sign the  request with the confirmation token from the emailed link. An expired or used token returns 401. The account  must be `Active`. Otherwise the call returns 403. Only the portal owner can set the password of the portal  owner. If no account has the ID, the call returns 404. Send `passwordHash`, or a plain `password` that the call  checks against the password policy. The call returns 400 if both are missing or the policy rejects the password.  The call changes data. A repeated call with the token of a password change link returns 401. With the token of  an activation link, a repeat with the same password returns 400. It ends the other sessions of the account and  emails it a notice about the change. To get the recovery link, use `POST api/2.0/people/password`.
   *
   * REST API Reference for changeUserPassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-user-password/
   *
   * @param userId The ID of the account whose password is set, taken from the route. It has to match the account the  confirmation token was issued for, and the account has to be active. (required)
   * @param changePasswordRequest The new password, sent either in plain text or already hashed. Exactly one of the two fields is needed. (required)
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper changeUserPassword(@javax.annotation.Nonnull UUID userId, @javax.annotation.Nonnull ChangePasswordRequest changePasswordRequest) throws ApiException {
    return this.changeUserPassword(userId, changePasswordRequest, Collections.emptyMap());
  }


  /**
   * Change a user password
   * Sets a new password for an account. This is the last step of a password change or a password recovery. Sign the  request with the confirmation token from the emailed link. An expired or used token returns 401. The account  must be `Active`. Otherwise the call returns 403. Only the portal owner can set the password of the portal  owner. If no account has the ID, the call returns 404. Send `passwordHash`, or a plain `password` that the call  checks against the password policy. The call returns 400 if both are missing or the policy rejects the password.  The call changes data. A repeated call with the token of a password change link returns 401. With the token of  an activation link, a repeat with the same password returns 400. It ends the other sessions of the account and  emails it a notice about the change. To get the recovery link, use `POST api/2.0/people/password`.
   *
   * REST API Reference for changeUserPassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/change-user-password/
   *
   * @param userId The ID of the account whose password is set, taken from the route. It has to match the account the  confirmation token was issued for, and the account has to be active. (required)
   * @param changePasswordRequest The new password, sent either in plain text or already hashed. Exactly one of the two fields is needed. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullWrapper changeUserPassword(@javax.annotation.Nonnull UUID userId, @javax.annotation.Nonnull ChangePasswordRequest changePasswordRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = changePasswordRequest;
    
    // verify the required parameter 'userId' is set
    if (userId == null) {
      throw new ApiException(400, "Missing the required parameter 'userId' when calling changeUserPassword");
    }
    
    // verify the required parameter 'changePasswordRequest' is set
    if (changePasswordRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'changePasswordRequest' when calling changeUserPassword");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/{userId}/password"
      .replaceAll("\\{" + "userId" + "\\}", apiClient.escapeString(apiClient.parameterToString(userId)));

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

    TypeReference<EmployeeFullWrapper> localVarReturnType = new TypeReference<EmployeeFullWrapper>() {};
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
   * Remind a user password
   * Emails a password recovery link for an account. Anyone can call it without signing in. If the portal has a  CAPTCHA, a request without sign-in must pass it. Otherwise the call returns 403. Without sign-in, the call  returns the same message whether or not the address has an account. A signed-in caller can ask for their own  account. A DocSpace admin can also ask for other accounts, except the portal owner. Only the portal owner can  ask for another DocSpace admin. Other signed-in callers get 403. A signed-in caller also gets 403 if the account  is missing or disabled. The same applies to an LDAP or SSO account, or one with a generated email. If `email` is  missing, malformed, or too long, the call returns 400. The call changes data, but not the password. Do not  repeat it. Each call sends the email again, and the earlier recovery link stops working. The portal limits the  rate of these calls. The link leads to `PUT api/2.0/people/{userId}/password`, which sets the new password. The  email never contains a password.
   *
   * REST API Reference for sendUserPassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-user-password/
   *
   * @param emailMemberRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper sendUserPassword(@javax.annotation.Nullable EmailMemberRequestDto emailMemberRequestDto) throws ApiException {
    return this.sendUserPassword(emailMemberRequestDto, Collections.emptyMap());
  }


  /**
   * Remind a user password
   * Emails a password recovery link for an account. Anyone can call it without signing in. If the portal has a  CAPTCHA, a request without sign-in must pass it. Otherwise the call returns 403. Without sign-in, the call  returns the same message whether or not the address has an account. A signed-in caller can ask for their own  account. A DocSpace admin can also ask for other accounts, except the portal owner. Only the portal owner can  ask for another DocSpace admin. Other signed-in callers get 403. A signed-in caller also gets 403 if the account  is missing or disabled. The same applies to an LDAP or SSO account, or one with a generated email. If `email` is  missing, malformed, or too long, the call returns 400. The call changes data, but not the password. Do not  repeat it. Each call sends the email again, and the earlier recovery link stops working. The portal limits the  rate of these calls. The link leads to `PUT api/2.0/people/{userId}/password`, which sets the new password. The  email never contains a password.
   *
   * REST API Reference for sendUserPassword Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-user-password/
   *
   * @param emailMemberRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper sendUserPassword(@javax.annotation.Nullable EmailMemberRequestDto emailMemberRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = emailMemberRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/password";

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
