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

import org.openapitools.client.model.AdminMessageBaseSettingsRequestDto;
import org.openapitools.client.model.AdminMessageSettingsRequestDto;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.StringWrapper;
import org.openapitools.client.model.TurnOnAdminMessageSettingsRequestDto;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class MessagesApi extends BaseApi {

  public MessagesApi() {
    super(Configuration.getDefaultApiClient());
  }

  public MessagesApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Enable or disable administrator messages
   * Turns on or off the contact form of the sign-in page for visitors who cannot get into the portal. The form  sends their message to the DocSpace admins. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. Send `turnOn` as `true` to show the form, or `false` to hide  it. The change covers the whole portal and applies to the next sign-in page. The call changes data, and you  can repeat it with the same body. It returns a localized confirmation message, not the stored flag. To read  the flag without signing in, use `GET api/2.0/settings` and its `enableAdmMess` field. That field is also  `true` while the portal's payment has lapsed, even if the form is turned off here. The form sends messages  with `POST api/2.0/settings/sendadmmail`. This setting does not change the notifications that admins get as  portal members. To subscribe to those, use `POST api/2.0/settings/notification`.
   *
   * REST API Reference for enableAdminMessageSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/enable-admin-message-settings/
   *
   * @param turnOnAdminMessageSettingsRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper enableAdminMessageSettings(@javax.annotation.Nullable TurnOnAdminMessageSettingsRequestDto turnOnAdminMessageSettingsRequestDto) throws ApiException {
    return this.enableAdminMessageSettings(turnOnAdminMessageSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Enable or disable administrator messages
   * Turns on or off the contact form of the sign-in page for visitors who cannot get into the portal. The form  sends their message to the DocSpace admins. Requires the EditPortalSettings permission, which the portal owner  and DocSpace admins have. Other callers get 403. Send `turnOn` as `true` to show the form, or `false` to hide  it. The change covers the whole portal and applies to the next sign-in page. The call changes data, and you  can repeat it with the same body. It returns a localized confirmation message, not the stored flag. To read  the flag without signing in, use `GET api/2.0/settings` and its `enableAdmMess` field. That field is also  `true` while the portal's payment has lapsed, even if the form is turned off here. The form sends messages  with `POST api/2.0/settings/sendadmmail`. This setting does not change the notifications that admins get as  portal members. To subscribe to those, use `POST api/2.0/settings/notification`.
   *
   * REST API Reference for enableAdminMessageSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/enable-admin-message-settings/
   *
   * @param turnOnAdminMessageSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper enableAdminMessageSettings(@javax.annotation.Nullable TurnOnAdminMessageSettingsRequestDto turnOnAdminMessageSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = turnOnAdminMessageSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/messagesettings";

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
   * Send a message to the administrator
   * Sends a message to the DocSpace admins from someone who cannot get into the portal. This is the contact form  of the sign-in page. First, turn the form on with `POST api/2.0/settings/messagesettings`. While the portal's  payment has lapsed, the form works without that. The `enableAdmMess` field of `GET api/2.0/settings` shows  whether the form works. If the form is off, the call returns 405. Anyone can call it without signing in. The  call returns 400 if `email` is not a valid address or `message` is empty without its markup.  If the caller is not signed in and the installation has a CAPTCHA, `recaptchaResponse` must carry a solved  challenge. If it is missing or not accepted, the call returns 403. The call queues the letter to the admins  subscribed to admin notifications. So a success means that the portal accepted the message, not that anyone  read it. It returns a localized confirmation message. Do not repeat it, since each call sends another letter.  The portal limits attempts per network address. More attempts return 429.
   *
   * REST API Reference for sendAdminMail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-admin-mail/
   *
   * @param adminMessageSettingsRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper sendAdminMail(@javax.annotation.Nullable AdminMessageSettingsRequestDto adminMessageSettingsRequestDto) throws ApiException {
    return this.sendAdminMail(adminMessageSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Send a message to the administrator
   * Sends a message to the DocSpace admins from someone who cannot get into the portal. This is the contact form  of the sign-in page. First, turn the form on with `POST api/2.0/settings/messagesettings`. While the portal's  payment has lapsed, the form works without that. The `enableAdmMess` field of `GET api/2.0/settings` shows  whether the form works. If the form is off, the call returns 405. Anyone can call it without signing in. The  call returns 400 if `email` is not a valid address or `message` is empty without its markup.  If the caller is not signed in and the installation has a CAPTCHA, `recaptchaResponse` must carry a solved  challenge. If it is missing or not accepted, the call returns 403. The call queues the letter to the admins  subscribed to admin notifications. So a success means that the portal accepted the message, not that anyone  read it. It returns a localized confirmation message. Do not repeat it, since each call sends another letter.  The portal limits attempts per network address. More attempts return 429.
   *
   * REST API Reference for sendAdminMail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-admin-mail/
   *
   * @param adminMessageSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper sendAdminMail(@javax.annotation.Nullable AdminMessageSettingsRequestDto adminMessageSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = adminMessageSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/sendadmmail";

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
   * Send an invitation email
   * Sends an email with a join link to the address in the request. This is the self-registration behind the  register link of the sign-in page. First, the portal needs a trusted-domain policy, which  `POST api/2.0/settings/maildomainsettings` saves. Without one, the call returns 405 to every caller. The  `enabledJoin` field of `GET api/2.0/settings` shows whether the portal has such a policy. Anyone can call it  without signing in. The call returns 400 if `email` is not a valid ASCII address or already belongs to a  member. It also returns 400 if the address is outside the trusted domains of the policy. The invitee becomes a  member only after following the link. The trusted-domain settings make the new member a user or a room admin.  When the portal's paid places are taken, the new member is always a user. If the installation limits  invitations, each sent email spends one of `invitationLimit`. A success returns a localized confirmation  message. Do not repeat the call. Each call sends another email. After 11 calls from one network address, each  less than 2 minutes after the one before, the call returns 429.
   *
   * REST API Reference for sendJoinInviteMail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-join-invite-mail/
   *
   * @param adminMessageBaseSettingsRequestDto  (optional)
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper sendJoinInviteMail(@javax.annotation.Nullable AdminMessageBaseSettingsRequestDto adminMessageBaseSettingsRequestDto) throws ApiException {
    return this.sendJoinInviteMail(adminMessageBaseSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Send an invitation email
   * Sends an email with a join link to the address in the request. This is the self-registration behind the  register link of the sign-in page. First, the portal needs a trusted-domain policy, which  `POST api/2.0/settings/maildomainsettings` saves. Without one, the call returns 405 to every caller. The  `enabledJoin` field of `GET api/2.0/settings` shows whether the portal has such a policy. Anyone can call it  without signing in. The call returns 400 if `email` is not a valid ASCII address or already belongs to a  member. It also returns 400 if the address is outside the trusted domains of the policy. The invitee becomes a  member only after following the link. The trusted-domain settings make the new member a user or a room admin.  When the portal's paid places are taken, the new member is always a user. If the installation limits  invitations, each sent email spends one of `invitationLimit`. A success returns a localized confirmation  message. Do not repeat the call. Each call sends another email. After 11 calls from one network address, each  less than 2 minutes after the one before, the call returns 429.
   *
   * REST API Reference for sendJoinInviteMail Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/send-join-invite-mail/
   *
   * @param adminMessageBaseSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return StringWrapper
   * @throws ApiException if fails to make API call
   */
  public StringWrapper sendJoinInviteMail(@javax.annotation.Nullable AdminMessageBaseSettingsRequestDto adminMessageBaseSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = adminMessageBaseSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/settings/sendjoininvite";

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
