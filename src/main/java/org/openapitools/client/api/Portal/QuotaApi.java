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

package org.openapitools.client.api.Portal;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.DoubleWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.TariffWrapper;
import org.openapitools.client.model.TenantQuotaWrapper;
import org.openapitools.client.model.UpcomingPaymentArrayWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class QuotaApi extends BaseApi {

  public QuotaApi() {
    super(Configuration.getDefaultApiClient());
  }

  public QuotaApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Get the portal quota
   * Returns the quota of the portal, which is the allowance its tariff gives. It has the limits on users, paid  users, rooms, total size, and file size, and the features. Requires the EditPortalSettings permission, which  the portal owner and DocSpace admins have. Other callers get 403. The call is read-only and also works while  the portal is unpaid. Sizes are in bytes. A free or trial quota has no price. The quota shows what the portal  may use, not what it uses. The usage comes from `GET api/2.0/portal/usedspace` and  `GET api/2.0/portal/userscount`. To list the quotas the portal can switch to, use  `GET api/2.0/portal/payment/quotas`. To read the billing state, use `GET api/2.0/portal/tariff`.
   *
   * REST API Reference for getPortalQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-quota/
   *
   * @return TenantQuotaWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantQuotaWrapper getPortalQuota() throws ApiException {
    return this.getPortalQuota(Collections.emptyMap());
  }


  /**
   * Get the portal quota
   * Returns the quota of the portal, which is the allowance its tariff gives. It has the limits on users, paid  users, rooms, total size, and file size, and the features. Requires the EditPortalSettings permission, which  the portal owner and DocSpace admins have. Other callers get 403. The call is read-only and also works while  the portal is unpaid. Sizes are in bytes. A free or trial quota has no price. The quota shows what the portal  may use, not what it uses. The usage comes from `GET api/2.0/portal/usedspace` and  `GET api/2.0/portal/userscount`. To list the quotas the portal can switch to, use  `GET api/2.0/portal/payment/quotas`. To read the billing state, use `GET api/2.0/portal/tariff`.
   *
   * REST API Reference for getPortalQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-quota/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantQuotaWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantQuotaWrapper getPortalQuota(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/quota";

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

    TypeReference<TenantQuotaWrapper> localVarReturnType = new TypeReference<TenantQuotaWrapper>() {};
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
   * Get the portal tariff
   * Returns the tariff of the portal, with its state, the end of the current period, and its quotas. Any signed-in  user can call it, including a guest. Every caller gets `state` and `restricted`. A room admin or a DocSpace  admin also gets `dueDate` and `delayDueDate`. Only a caller with the EditPortalSettings permission gets the  other fields. The portal owner and DocSpace admins have this permission. The call is read-only and also works  while the portal is unpaid. With `refresh` set to `true`, the call reads the tariff from billing, not from the  cache. If the tariff is in the grace period, the call also reads the billing customer again. Without  `refresh`, `restricted` follows the billing customer as the portal last read it. The portal reads the customer  again after its 10-minute cache, when a call needs it. Until then, a change of the payment method does not  show. To see what the next period costs, use `GET api/2.0/portal/tariff/upcoming`.
   *
   * REST API Reference for getPortalTariff Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-tariff/
   *
   * @param refresh Whether the tariff is re-read from the billing system instead of the portal cache. The remote read is slower,  so ask for it right after a payment and leave it off for ordinary page loads. (optional)
   * @return TariffWrapper
   * @throws ApiException if fails to make API call
   */
  public TariffWrapper getPortalTariff(@javax.annotation.Nullable Boolean refresh) throws ApiException {
    return this.getPortalTariff(refresh, Collections.emptyMap());
  }


  /**
   * Get the portal tariff
   * Returns the tariff of the portal, with its state, the end of the current period, and its quotas. Any signed-in  user can call it, including a guest. Every caller gets `state` and `restricted`. A room admin or a DocSpace  admin also gets `dueDate` and `delayDueDate`. Only a caller with the EditPortalSettings permission gets the  other fields. The portal owner and DocSpace admins have this permission. The call is read-only and also works  while the portal is unpaid. With `refresh` set to `true`, the call reads the tariff from billing, not from the  cache. If the tariff is in the grace period, the call also reads the billing customer again. Without  `refresh`, `restricted` follows the billing customer as the portal last read it. The portal reads the customer  again after its 10-minute cache, when a call needs it. Until then, a change of the payment method does not  show. To see what the next period costs, use `GET api/2.0/portal/tariff/upcoming`.
   *
   * REST API Reference for getPortalTariff Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-tariff/
   *
   * @param refresh Whether the tariff is re-read from the billing system instead of the portal cache. The remote read is slower,  so ask for it right after a payment and leave it off for ordinary page loads. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TariffWrapper
   * @throws ApiException if fails to make API call
   */
  public TariffWrapper getPortalTariff(@javax.annotation.Nullable Boolean refresh, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/tariff";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("refresh", refresh));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<TariffWrapper> localVarReturnType = new TypeReference<TariffWrapper>() {};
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
   * Get the portal used space
   * Returns the space that the content of the portal uses, in gigabytes rounded to two decimals. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. The answer is a number, not an object. The portal adds up the storage counters of its  accounts. So system data that belongs to no account is not counted. To compare the result with the allowance,  use `maxTotalSize` of `GET api/2.0/portal/quota`, which is in bytes. The call does not split the space by room  or user.
   *
   * REST API Reference for getPortalUsedSpace Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-used-space/
   *
   * @return DoubleWrapper
   * @throws ApiException if fails to make API call
   */
  public DoubleWrapper getPortalUsedSpace() throws ApiException {
    return this.getPortalUsedSpace(Collections.emptyMap());
  }


  /**
   * Get the portal used space
   * Returns the space that the content of the portal uses, in gigabytes rounded to two decimals. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. The  call is read-only. The answer is a number, not an object. The portal adds up the storage counters of its  accounts. So system data that belongs to no account is not counted. To compare the result with the allowance,  use `maxTotalSize` of `GET api/2.0/portal/quota`, which is in bytes. The call does not split the space by room  or user.
   *
   * REST API Reference for getPortalUsedSpace Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-portal-used-space/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return DoubleWrapper
   * @throws ApiException if fails to make API call
   */
  public DoubleWrapper getPortalUsedSpace(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/usedspace";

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

    TypeReference<DoubleWrapper> localVarReturnType = new TypeReference<DoubleWrapper>() {};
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
   * Get the recommended quota
   * Returns the cheapest quota that is not yearly and allows more users than the portal has active accounts.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and buys nothing. The answer has the shape of `GET api/2.0/portal/quota`, with  sizes in bytes. If no quota fits, the call returns 200 with no quota. To list all quotas, use  `GET api/2.0/portal/payment/quotas`. To buy one, use `PUT api/2.0/portal/payment/url`.
   *
   * REST API Reference for getRightQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-right-quota/
   *
   * @return TenantQuotaWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantQuotaWrapper getRightQuota() throws ApiException {
    return this.getRightQuota(Collections.emptyMap());
  }


  /**
   * Get the recommended quota
   * Returns the cheapest quota that is not yearly and allows more users than the portal has active accounts.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and buys nothing. The answer has the shape of `GET api/2.0/portal/quota`, with  sizes in bytes. If no quota fits, the call returns 200 with no quota. To list all quotas, use  `GET api/2.0/portal/payment/quotas`. To buy one, use `PUT api/2.0/portal/payment/url`.
   *
   * REST API Reference for getRightQuota Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-right-quota/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantQuotaWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantQuotaWrapper getRightQuota(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/quota/right";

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

    TypeReference<TenantQuotaWrapper> localVarReturnType = new TypeReference<TenantQuotaWrapper>() {};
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
   * Get upcoming payments
   * Returns the next charges of the portal for the quotas of its tariff. The list has one entry per quota.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and also works while the portal is unpaid. The list skips overdue quotas. It  also skips quotas without a price, such as a trial or a free plan. So the list can be empty on a portal with a  tariff. If a switch to another quota is planned, the entry shows the next quota and its quantity. With  `refresh` set to `true`, the call reads the tariff from the billing system instead of the cache.
   *
   * REST API Reference for getUpcomingPayments Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-upcoming-payments/
   *
   * @param refresh Whether the tariff is re-read from the billing system instead of the portal cache. The remote read is slower,  so ask for it right after a payment and leave it off for ordinary page loads. (optional)
   * @return UpcomingPaymentArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public UpcomingPaymentArrayWrapper getUpcomingPayments(@javax.annotation.Nullable Boolean refresh) throws ApiException {
    return this.getUpcomingPayments(refresh, Collections.emptyMap());
  }


  /**
   * Get upcoming payments
   * Returns the next charges of the portal for the quotas of its tariff. The list has one entry per quota.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. The call is read-only and also works while the portal is unpaid. The list skips overdue quotas. It  also skips quotas without a price, such as a trial or a free plan. So the list can be empty on a portal with a  tariff. If a switch to another quota is planned, the entry shows the next quota and its quantity. With  `refresh` set to `true`, the call reads the tariff from the billing system instead of the cache.
   *
   * REST API Reference for getUpcomingPayments Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-upcoming-payments/
   *
   * @param refresh Whether the tariff is re-read from the billing system instead of the portal cache. The remote read is slower,  so ask for it right after a payment and leave it off for ordinary page loads. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return UpcomingPaymentArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public UpcomingPaymentArrayWrapper getUpcomingPayments(@javax.annotation.Nullable Boolean refresh, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/portal/tariff/upcoming";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("refresh", refresh));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<UpcomingPaymentArrayWrapper> localVarReturnType = new TypeReference<UpcomingPaymentArrayWrapper>() {};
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
