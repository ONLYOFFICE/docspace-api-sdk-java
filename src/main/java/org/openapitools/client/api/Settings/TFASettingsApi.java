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
import org.openapitools.client.model.StringWrapper;
import org.openapitools.client.model.TfaAppCodeArrayWrapper;
import org.openapitools.client.model.TfaConfirmDataWrapper;
import org.openapitools.client.model.TfaRequestDto;
import org.openapitools.client.model.TfaSettingsArrayWrapper;
import org.openapitools.client.model.TfaSetupCodeWrapper;
import org.openapitools.client.model.TfaValidateRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class TFASettingsApi extends BaseApi {

  public TFASettingsApi() {
    super(Configuration.getDefaultApiClient());
  }

  public TFASettingsApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get the TFA backup codes
   * Returns the backup codes of the current user's authenticator app, including the spent ones. At sign-in, each  backup code can replace a code from the app once. Any signed-in user can call it, always for their own account.  There is no way to read the codes of another account. If the authenticator method is unavailable or off on the  portal, or no app is linked, the call returns 405. To link an app, use `GET api/2.0/settings/tfaapp/confirm` and  then `POST api/2.0/settings/tfaapp/validate`. The call is read-only. The portal generates the codes when the app  is first linked. To replace the whole set, use `PUT api/2.0/settings/tfaappnewcodes`. By default, there are five  codes of six characters. The installation can set another number and length.
   *
   * REST API Reference for getTfaAppCodes Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-app-codes/
   *
   * @return TfaAppCodeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaAppCodeArrayWrapper getTfaAppCodes() throws ApiException {
    return this.getTfaAppCodes(Collections.emptyMap());
  }


  /**
   * Get the TFA backup codes
   * Returns the backup codes of the current user's authenticator app, including the spent ones. At sign-in, each  backup code can replace a code from the app once. Any signed-in user can call it, always for their own account.  There is no way to read the codes of another account. If the authenticator method is unavailable or off on the  portal, or no app is linked, the call returns 405. To link an app, use `GET api/2.0/settings/tfaapp/confirm` and  then `POST api/2.0/settings/tfaapp/validate`. The call is read-only. The portal generates the codes when the app  is first linked. To replace the whole set, use `PUT api/2.0/settings/tfaappnewcodes`. By default, there are five  codes of six characters. The installation can set another number and length.
   *
   * REST API Reference for getTfaAppCodes Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-app-codes/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TfaAppCodeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaAppCodeArrayWrapper getTfaAppCodes(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaappcodes";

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

    TypeReference<TfaAppCodeArrayWrapper> localVarReturnType = new TypeReference<TfaAppCodeArrayWrapper>() {};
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
   * Get TFA confirmation data
   * Returns the confirmation link that the current user follows to pass the portal two-factor step. Any signed-in  user can call it, always for their own account. If the portal policy does not require TFA from the caller, the  response body is empty. With the SMS method, the call is read-only and fills only `url`. The link activates a  phone while the account has no activated number. After that, it authorizes the phone. With the authenticator  method, the call changes data. It issues a new confirmation key and sets it as a cookie. Earlier keys stay valid  for one hour by default. The link activates an app while none is linked. Once one is linked, it verifies a code.  If the portal last turned TFA off and the app was linked over a day ago, the call unlinks it. To send the code  from that flow, use `POST api/2.0/settings/tfaapp/validate`. To read the portal policy, use  `GET api/2.0/settings/tfaapp`.
   *
   * REST API Reference for getTfaConfirmData Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-confirm-data/
   *
   * @return TfaConfirmDataWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaConfirmDataWrapper getTfaConfirmData() throws ApiException {
    return this.getTfaConfirmData(Collections.emptyMap());
  }


  /**
   * Get TFA confirmation data
   * Returns the confirmation link that the current user follows to pass the portal two-factor step. Any signed-in  user can call it, always for their own account. If the portal policy does not require TFA from the caller, the  response body is empty. With the SMS method, the call is read-only and fills only `url`. The link activates a  phone while the account has no activated number. After that, it authorizes the phone. With the authenticator  method, the call changes data. It issues a new confirmation key and sets it as a cookie. Earlier keys stay valid  for one hour by default. The link activates an app while none is linked. Once one is linked, it verifies a code.  If the portal last turned TFA off and the app was linked over a day ago, the call unlinks it. To send the code  from that flow, use `POST api/2.0/settings/tfaapp/validate`. To read the portal policy, use  `GET api/2.0/settings/tfaapp`.
   *
   * REST API Reference for getTfaConfirmData Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-confirm-data/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TfaConfirmDataWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaConfirmDataWrapper getTfaConfirmData(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaapp/confirm";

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

    TypeReference<TfaConfirmDataWrapper> localVarReturnType = new TypeReference<TfaConfirmDataWrapper>() {};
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
   * Get the TFA settings
   * Returns the two-factor authentication methods the portal offers, with the portal-wide state of each. The list  has at most two entries, `sms` and `app`. Each entry appears only if the installation offers its method. Its  `available` field says if the portal can turn it on. An empty list means the portal offers neither method. Any  signed-in user can call it. The call is read-only. It returns the portal policy, not the caller's own linked  app. To change the policy, use `PUT api/2.0/settings/tfaapp`. To read your own backup codes, use `GET  api/2.0/settings/tfaappcodes`.
   *
   * REST API Reference for getTfaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-settings/
   *
   * @return TfaSettingsArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaSettingsArrayWrapper getTfaSettings() throws ApiException {
    return this.getTfaSettings(Collections.emptyMap());
  }


  /**
   * Get the TFA settings
   * Returns the two-factor authentication methods the portal offers, with the portal-wide state of each. The list  has at most two entries, `sms` and `app`. Each entry appears only if the installation offers its method. Its  `available` field says if the portal can turn it on. An empty list means the portal offers neither method. Any  signed-in user can call it. The call is read-only. It returns the portal policy, not the caller's own linked  app. To change the policy, use `PUT api/2.0/settings/tfaapp`. To read your own backup codes, use `GET  api/2.0/settings/tfaappcodes`.
   *
   * REST API Reference for getTfaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-tfa-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TfaSettingsArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaSettingsArrayWrapper getTfaSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaapp";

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

    TypeReference<TfaSettingsArrayWrapper> localVarReturnType = new TypeReference<TfaSettingsArrayWrapper>() {};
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
   * Generate the TFA setup code
   * Returns the secret that the current user enters in an authenticator app, as a QR code and a key. Sign the  request with the confirmation token of a `TfaActivation` link. With an ordinary sign-in token, the call returns  403. The sign-in flow or `GET api/2.0/settings/tfaapp/confirm` issues that link. The  authenticator method must be the current portal policy, and the account must have no app linked. Otherwise, the  call returns 405. To replace a linked app, first unlink it with `PUT api/2.0/settings/tfaappnewapp`. The first  call changes data and creates the secret. Later calls return the same secret until the app is unlinked. To  finish the setup, send a code from the app to `POST api/2.0/settings/tfaapp/validate`. The call works even when  the portal payment is overdue.
   *
   * REST API Reference for tfaAppGenerateSetupCode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/tfa-app-generate-setup-code/
   *
   * @return TfaSetupCodeWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaSetupCodeWrapper tfaAppGenerateSetupCode() throws ApiException {
    return this.tfaAppGenerateSetupCode(Collections.emptyMap());
  }


  /**
   * Generate the TFA setup code
   * Returns the secret that the current user enters in an authenticator app, as a QR code and a key. Sign the  request with the confirmation token of a `TfaActivation` link. With an ordinary sign-in token, the call returns  403. The sign-in flow or `GET api/2.0/settings/tfaapp/confirm` issues that link. The  authenticator method must be the current portal policy, and the account must have no app linked. Otherwise, the  call returns 405. To replace a linked app, first unlink it with `PUT api/2.0/settings/tfaappnewapp`. The first  call changes data and creates the secret. Later calls return the same secret until the app is unlinked. To  finish the setup, send a code from the app to `POST api/2.0/settings/tfaapp/validate`. The call works even when  the portal payment is overdue.
   *
   * REST API Reference for tfaAppGenerateSetupCode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/tfa-app-generate-setup-code/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TfaSetupCodeWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaSetupCodeWrapper tfaAppGenerateSetupCode(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaapp/setup";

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

    TypeReference<TfaSetupCodeWrapper> localVarReturnType = new TypeReference<TfaSetupCodeWrapper>() {};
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
   * Validate the TFA code
   * Checks a two-factor code for the account of the confirmation link. Then it completes the pending TFA step. Sign  the request with the confirmation token of a `TfaActivation` or `TfaAuth` link. The sign-in flow or  `GET api/2.0/settings/tfaapp/confirm` issues that link. With an ordinary sign-in token, the call returns 403. It  accepts a code from the app or an unused backup code, which it spends. The call changes data and signs the  account in. It clears the confirmation cookie, but the key stays valid for one hour by default. A repeat with  that key accepts the same app code for 5 minutes. It signs in again and returns `false`. For a `TfaAuth` link,  send the repeat without the new session cookie. A repeat with a spent backup code returns 400. On the first  activation, it also generates the backup codes. It returns `true` for the first activation, and `false` if an  app was already linked. If the authenticator method is off on the portal, the call checks no code and returns  `false`. If the code is wrong, the call returns 400. If the account exceeds the portal login attempt limit  within a minute, the call returns 403. The call works even when the portal payment is overdue.
   *
   * REST API Reference for tfaValidateAuthCode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/tfa-validate-auth-code/
   *
   * @param tfaValidateRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper tfaValidateAuthCode(@javax.annotation.Nullable TfaValidateRequestDto tfaValidateRequestDto) throws ApiException {
    return this.tfaValidateAuthCode(tfaValidateRequestDto, Collections.emptyMap());
  }


  /**
   * Validate the TFA code
   * Checks a two-factor code for the account of the confirmation link. Then it completes the pending TFA step. Sign  the request with the confirmation token of a `TfaActivation` or `TfaAuth` link. The sign-in flow or  `GET api/2.0/settings/tfaapp/confirm` issues that link. With an ordinary sign-in token, the call returns 403. It  accepts a code from the app or an unused backup code, which it spends. The call changes data and signs the  account in. It clears the confirmation cookie, but the key stays valid for one hour by default. A repeat with  that key accepts the same app code for 5 minutes. It signs in again and returns `false`. For a `TfaAuth` link,  send the repeat without the new session cookie. A repeat with a spent backup code returns 400. On the first  activation, it also generates the backup codes. It returns `true` for the first activation, and `false` if an  app was already linked. If the authenticator method is off on the portal, the call checks no code and returns  `false`. If the code is wrong, the call returns 400. If the account exceeds the portal login attempt limit  within a minute, the call returns 403. The call works even when the portal payment is overdue.
   *
   * REST API Reference for tfaValidateAuthCode Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/tfa-validate-auth-code/
   *
   * @param tfaValidateRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper tfaValidateAuthCode(@javax.annotation.Nullable TfaValidateRequestDto tfaValidateRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tfaValidateRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaapp/validate";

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
   * Unlink the TFA application
   * Unlinks the authenticator app from an account. While the portal requires TFA, the account must link a new app at  its next sign-in. To reset your own app, pass your own ID in `id`. Only the portal owner can reset the app of  another account. Other callers get 403, including DocSpace admins. The call also returns 403 for a missing or  unknown `id`, the empty GUID, or a terminated account. If the authenticator method is unavailable on the portal  or the account has no app linked, the call returns 405. The call changes data and cannot be undone. It deletes  the app and the backup codes of the account. It also signs out all sessions of the account. For your own  account, it then sets a new session cookie. A repeated call returns 405. For your own account, the call returns  the activation link to follow next and sets its confirmation cookie. For another account, the call returns an  empty string and emails its user about the reset. The portal policy does not change. The account links a new app  through `GET api/2.0/settings/tfaapp/confirm`. To turn TFA off for everyone, use `PUT api/2.0/settings/tfaapp`.  The call returns 400 if a body field is unreadable, such as an `id` that is not a GUID.
   *
   * REST API Reference for unlinkTfaApp Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-tfa-app/
   *
   * @param tfaRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper unlinkTfaApp(@javax.annotation.Nullable TfaRequestDto tfaRequestDto) throws ApiException {
    return this.unlinkTfaApp(tfaRequestDto, Collections.emptyMap());
  }


  /**
   * Unlink the TFA application
   * Unlinks the authenticator app from an account. While the portal requires TFA, the account must link a new app at  its next sign-in. To reset your own app, pass your own ID in `id`. Only the portal owner can reset the app of  another account. Other callers get 403, including DocSpace admins. The call also returns 403 for a missing or  unknown `id`, the empty GUID, or a terminated account. If the authenticator method is unavailable on the portal  or the account has no app linked, the call returns 405. The call changes data and cannot be undone. It deletes  the app and the backup codes of the account. It also signs out all sessions of the account. For your own  account, it then sets a new session cookie. A repeated call returns 405. For your own account, the call returns  the activation link to follow next and sets its confirmation cookie. For another account, the call returns an  empty string and emails its user about the reset. The portal policy does not change. The account links a new app  through `GET api/2.0/settings/tfaapp/confirm`. To turn TFA off for everyone, use `PUT api/2.0/settings/tfaapp`.  The call returns 400 if a body field is unreadable, such as an `id` that is not a GUID.
   *
   * REST API Reference for unlinkTfaApp Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unlink-tfa-app/
   *
   * @param tfaRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper unlinkTfaApp(@javax.annotation.Nullable TfaRequestDto tfaRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tfaRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaappnewapp";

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
   * Regenerate the TFA backup codes
   * Replaces the current user's backup codes with a new set and returns it. Use it after the old codes are spent or  may have leaked. Any signed-in user can call it, always for their own account. If the authenticator method is  unavailable on the portal or no app is linked, the call returns 405. The call changes data, and the old codes  stop working immediately. Store the new codes before you leave the response. Do not repeat it. Each call creates  another set and discards the previous one, so a retry returns different codes. The new codes are unused. By  default, there are five codes of six characters. The installation can set another number and length. The secret  of the linked app does not change, so the app keeps working. To read the current set without a change, use  `GET api/2.0/settings/tfaappcodes`.
   *
   * REST API Reference for updateTfaAppCodes Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-app-codes/
   *
   * @return TfaAppCodeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaAppCodeArrayWrapper updateTfaAppCodes() throws ApiException {
    return this.updateTfaAppCodes(Collections.emptyMap());
  }


  /**
   * Regenerate the TFA backup codes
   * Replaces the current user's backup codes with a new set and returns it. Use it after the old codes are spent or  may have leaked. Any signed-in user can call it, always for their own account. If the authenticator method is  unavailable on the portal or no app is linked, the call returns 405. The call changes data, and the old codes  stop working immediately. Store the new codes before you leave the response. Do not repeat it. Each call creates  another set and discards the previous one, so a retry returns different codes. The new codes are unused. By  default, there are five codes of six characters. The installation can set another number and length. The secret  of the linked app does not change, so the app keeps working. To read the current set without a change, use  `GET api/2.0/settings/tfaappcodes`.
   *
   * REST API Reference for updateTfaAppCodes Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-app-codes/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TfaAppCodeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public TfaAppCodeArrayWrapper updateTfaAppCodes(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaappnewcodes";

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

    TypeReference<TfaAppCodeArrayWrapper> localVarReturnType = new TypeReference<TfaAppCodeArrayWrapper>() {};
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
   * Update the TFA settings
   * Sets the portal-wide two-factor authentication policy. With `type` `1`, it switches on the SMS method, and with  `2`, the authenticator app. With `0`, it turns TFA off. Switching one method on switches the  other off. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. If `id` or `mandatoryUsers` names the portal owner while `id` is not the caller, the call  returns 403. The call changes data and replaces the trusted and mandatory lists. Switching a method on signs out  every session on the portal, including the caller's. With `type` `1` or `2`, a repeated call saves the same  policy and signs everyone out again. You can repeat a call that turns TFA off. It returns `true` if it switched  a method on. It returns `false` if it turned TFA off. To also get the caller's own confirmation link, use  `PUT api/2.0/settings/tfaappwithlink`. If the method is unavailable on the portal or SMS has no provider, the  call returns 405. The call returns 400 for a missing, unreadable or unknown `type`, or a malformed ID. It also  returns 400 if a `trustedIps` entry is not an address, range, or CIDR block. Then the policy stays as it was. It  works even when the portal payment is overdue.
   *
   * REST API Reference for updateTfaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-settings/
   *
   * @param tfaRequestDto  (optional)
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper updateTfaSettings(@javax.annotation.Nullable TfaRequestDto tfaRequestDto) throws ApiException {
    return this.updateTfaSettings(tfaRequestDto, Collections.emptyMap());
  }


  /**
   * Update the TFA settings
   * Sets the portal-wide two-factor authentication policy. With `type` `1`, it switches on the SMS method, and with  `2`, the authenticator app. With `0`, it turns TFA off. Switching one method on switches the  other off. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. If `id` or `mandatoryUsers` names the portal owner while `id` is not the caller, the call  returns 403. The call changes data and replaces the trusted and mandatory lists. Switching a method on signs out  every session on the portal, including the caller's. With `type` `1` or `2`, a repeated call saves the same  policy and signs everyone out again. You can repeat a call that turns TFA off. It returns `true` if it switched  a method on. It returns `false` if it turned TFA off. To also get the caller's own confirmation link, use  `PUT api/2.0/settings/tfaappwithlink`. If the method is unavailable on the portal or SMS has no provider, the  call returns 405. The call returns 400 for a missing, unreadable or unknown `type`, or a malformed ID. It also  returns 400 if a `trustedIps` entry is not an address, range, or CIDR block. Then the policy stays as it was. It  works even when the portal payment is overdue.
   *
   * REST API Reference for updateTfaSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-settings/
   *
   * @param tfaRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return BooleanWrapper
   * @throws ApiException if fails to make API call
   */
  public BooleanWrapper updateTfaSettings(@javax.annotation.Nullable TfaRequestDto tfaRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tfaRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaapp";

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
   * Update TFA settings with a link
   * Sets the portal-wide two-factor policy as `PUT api/2.0/settings/tfaapp` does. It also returns the caller's own  confirmation link. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If `id` or `mandatoryUsers` names the portal owner while `id` is not the caller, the call  returns 403. With `type` `0`, the call turns TFA off. The call changes data. Switching a method on signs  out every session on the portal. With `type` `1` or `2`, a repeated call signs everyone out again and returns a  new link. You can repeat a call that turns TFA off. The call returns an empty string if it turned TFA off or the  caller is exempt. Usually, the caller is exempt through their own address in `trustedIps`. For the authenticator  method, the call sets the link's cookie but does not return its value. To get the value, use  `GET api/2.0/settings/tfaapp/confirm`, which issues a new link. If the method is unavailable on the portal or  SMS has no provider, the call returns 405. A missing, unreadable or unknown `type` returns 400. A malformed  ID returns 400 too. A `trustedIps` entry that is not an address, range, or CIDR block returns 400 as well.
   *
   * REST API Reference for updateTfaSettingsLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-settings-link/
   *
   * @param tfaRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper updateTfaSettingsLink(@javax.annotation.Nullable TfaRequestDto tfaRequestDto) throws ApiException {
    return this.updateTfaSettingsLink(tfaRequestDto, Collections.emptyMap());
  }


  /**
   * Update TFA settings with a link
   * Sets the portal-wide two-factor policy as `PUT api/2.0/settings/tfaapp` does. It also returns the caller's own  confirmation link. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have.  Other callers get 403. If `id` or `mandatoryUsers` names the portal owner while `id` is not the caller, the call  returns 403. With `type` `0`, the call turns TFA off. The call changes data. Switching a method on signs  out every session on the portal. With `type` `1` or `2`, a repeated call signs everyone out again and returns a  new link. You can repeat a call that turns TFA off. The call returns an empty string if it turned TFA off or the  caller is exempt. Usually, the caller is exempt through their own address in `trustedIps`. For the authenticator  method, the call sets the link's cookie but does not return its value. To get the value, use  `GET api/2.0/settings/tfaapp/confirm`, which issues a new link. If the method is unavailable on the portal or  SMS has no provider, the call returns 405. A missing, unreadable or unknown `type` returns 400. A malformed  ID returns 400 too. A `trustedIps` entry that is not an address, range, or CIDR block returns 400 as well.
   *
   * REST API Reference for updateTfaSettingsLink Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-tfa-settings-link/
   *
   * @param tfaRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper updateTfaSettingsLink(@javax.annotation.Nullable TfaRequestDto tfaRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tfaRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/tfaappwithlink";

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
