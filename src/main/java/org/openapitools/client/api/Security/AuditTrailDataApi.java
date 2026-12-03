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

import org.openapitools.client.model.ActionType;
import org.openapitools.client.model.AuditEventArrayWrapper;
import org.openapitools.client.model.AuditReportFormat;
import org.openapitools.client.model.AuditTrailProductArrayWrapper;
import org.openapitools.client.model.AuditTrailTypesWrapper;
import org.openapitools.client.model.DocumentBuilderTaskWrapper;
import org.openapitools.client.model.EntryType;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.LocationType;
import org.openapitools.client.model.MessageAction;
import java.time.OffsetDateTime;
import org.openapitools.client.model.ProductType;
import org.openapitools.client.model.TenantAuditSettingsRequestDto;
import org.openapitools.client.model.TenantAuditSettingsWrapper;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class AuditTrailDataApi extends BaseApi {

  public AuditTrailDataApi() {
    super(Configuration.getDefaultApiClient());
  }

  public AuditTrailDataApi(ApiClient apiClient) {
    super(apiClient);
  }

  private String fields;

  /**
   * Specifies which fields should be included in the API response.
   * @param fields A comma-separated list of field paths to include in the response
   * @return this (for method chaining)
   */
  public AuditTrailDataApi withFields(String fields) {
      this.fields = fields;
      return this;
  }

  /**
   * Start audit trail report
   * Starts a background job that builds an audit trail report of the portal, and returns the job state. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In  a cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. Without `from` and `to`, the report covers the audit trail  lifetime of `GET api/2.0/security/audit/settings/lifetime`, up to now. The  call moves an earlier `from` to the start of the lifetime and a future `to` to now. It ignores the other  filters of `GET api/2.0/security/audit/events/filter`. The call queues work. Repeat  `GET api/2.0/security/audit/events/report` until `isCompleted` is true. The portal saves the file in the  caller's My documents section. An XLSX report keeps at most 200,000 of the most recent events by default, and  fewer for long events. Its header says how many events it left out. A CSV report has every event of the  period. If a CSV file is too large for the editor, `resultFileUrl` downloads it instead of opening it. Each  caller has one job per report kind. While the job runs, a repeated call returns that job and starts no second  one. After the job ends, a repeated call builds a new file. To cancel the job, use  `DELETE api/2.0/security/audit/events/report`. The call returns 400 if the period ends before it starts or  lies entirely outside the lifetime.
   *
   * REST API Reference for createAuditTrailReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-audit-trail-report/
   *
   * @param format The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file. (optional)
   * @param from The earliest moment a reported event may have been recorded at, read as a UTC instant. (optional)
   * @param to The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
   * @return DocumentBuilderTaskWrapper
   * @throws ApiException if fails to make API call
   */
  public DocumentBuilderTaskWrapper createAuditTrailReport(@javax.annotation.Nullable AuditReportFormat format, @javax.annotation.Nullable OffsetDateTime from, @javax.annotation.Nullable OffsetDateTime to) throws ApiException {
    return this.createAuditTrailReport(format, from, to, Collections.emptyMap());
  }


  /**
   * Start audit trail report
   * Starts a background job that builds an audit trail report of the portal, and returns the job state. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In  a cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. Without `from` and `to`, the report covers the audit trail  lifetime of `GET api/2.0/security/audit/settings/lifetime`, up to now. The  call moves an earlier `from` to the start of the lifetime and a future `to` to now. It ignores the other  filters of `GET api/2.0/security/audit/events/filter`. The call queues work. Repeat  `GET api/2.0/security/audit/events/report` until `isCompleted` is true. The portal saves the file in the  caller's My documents section. An XLSX report keeps at most 200,000 of the most recent events by default, and  fewer for long events. Its header says how many events it left out. A CSV report has every event of the  period. If a CSV file is too large for the editor, `resultFileUrl` downloads it instead of opening it. Each  caller has one job per report kind. While the job runs, a repeated call returns that job and starts no second  one. After the job ends, a repeated call builds a new file. To cancel the job, use  `DELETE api/2.0/security/audit/events/report`. The call returns 400 if the period ends before it starts or  lies entirely outside the lifetime.
   *
   * REST API Reference for createAuditTrailReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-audit-trail-report/
   *
   * @param format The format the report file is written in: a spreadsheet workbook, which is the default, or a comma-separated  text file. (optional)
   * @param from The earliest moment a reported event may have been recorded at, read as a UTC instant. (optional)
   * @param to The latest moment a reported event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return DocumentBuilderTaskWrapper
   * @throws ApiException if fails to make API call
   */
  public DocumentBuilderTaskWrapper createAuditTrailReport(@javax.annotation.Nullable AuditReportFormat format, @javax.annotation.Nullable OffsetDateTime from, @javax.annotation.Nullable OffsetDateTime to, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/events/report";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("format", format));
    localVarQueryParams.addAll(apiClient.parameterToPair("from", from));
    localVarQueryParams.addAll(apiClient.parameterToPair("to", to));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<DocumentBuilderTaskWrapper> localVarReturnType = new TypeReference<DocumentBuilderTaskWrapper>() {};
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
   * Get filtered audit events
   * Returns the audit events of the portal that match the query filters, newest first. You can filter by user,  module, action, action type, entry type, target, and period. An omitted filter matches everything. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Without the audit option of the pricing plan, the call ignores the filters. It then returns the 20 most  recent events. In a cloud installation, the call returns 402 if the login history and audit trail section is turned  off. The call is read-only. To get the filter values, use `GET api/2.0/security/audit/types` and  `GET api/2.0/security/audit/mappers`. If `action` is set, the call matches only that action and ignores  `moduleType` and `actionType`. With `action`, the call matches `target` exactly. With `entryType`, it keeps  the events whose `target` contains the value. It ignores `entryType` without `target`, and `target` without  `action` or `entryType`. The call applies the filters first and the page  window after them. So a full page means more matching events may exist, and there is no total count. The audit  trail lifetime does not limit this call. Without `from`, it returns events back to the oldest one the portal  stores. The call returns 400 for a parameter of the wrong type, a `count` out of range, or an invalid date.
   *
   * REST API Reference for getAuditEventsByFilter Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-events-by-filter/
   *
   * @param userId The user who performed the action, given by portal user ID. Leave it at the empty GUID to keep the events of  every user. (optional)
   * @param moduleType The module the recorded action belongs to, spelled as `GET api/2.0/security/audit/types` lists it under  `moduleTypes`. `GET api/2.0/security/audit/mappers` shows which module records which action. The default  value keeps every module. (optional)
   * @param actionType The kind of change the action made, spelled as `GET api/2.0/security/audit/types` lists it under  `actionTypes`. The default value keeps every kind. (optional)
   * @param action The exact action recorded, spelled as the `messageAction` of `GET api/2.0/security/audit/mappers`. Naming  one narrows the answer to that single action and overrides `moduleType` and `actionType`, which stop  narrowing anything once it is set. (optional)
   * @param entryType The kind of object the action was performed on, spelled as `GET api/2.0/security/audit/types` lists it under  `entryTypes`. Pair it with `target` to filter by object without pinning a single action. (optional)
   * @param target The object the action was performed on, as the audit trail recorded it - a file name, a user account, a room  title. It is matched in full and exactly as stored, so it narrows the answer only when `action` or  `entryType` is set as well. (optional)
   * @param from The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC. (optional)
   * @param to The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
   * @param count How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; a full page means there may be further matches beyond it. (optional)
   * @param startIndex How many matching events to skip before the page begins, counting from the newest. Advance it by `count` to  walk backwards through the trail. (optional)
   * @return AuditEventArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditEventArrayWrapper getAuditEventsByFilter(@javax.annotation.Nullable UUID userId, @javax.annotation.Nullable LocationType moduleType, @javax.annotation.Nullable ActionType actionType, @javax.annotation.Nullable MessageAction action, @javax.annotation.Nullable EntryType entryType, @javax.annotation.Nullable String target, @javax.annotation.Nullable OffsetDateTime from, @javax.annotation.Nullable OffsetDateTime to, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex) throws ApiException {
    return this.getAuditEventsByFilter(userId, moduleType, actionType, action, entryType, target, from, to, count, startIndex, Collections.emptyMap());
  }


  /**
   * Get filtered audit events
   * Returns the audit events of the portal that match the query filters, newest first. You can filter by user,  module, action, action type, entry type, target, and period. An omitted filter matches everything. Requires  the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403.  Without the audit option of the pricing plan, the call ignores the filters. It then returns the 20 most  recent events. In a cloud installation, the call returns 402 if the login history and audit trail section is turned  off. The call is read-only. To get the filter values, use `GET api/2.0/security/audit/types` and  `GET api/2.0/security/audit/mappers`. If `action` is set, the call matches only that action and ignores  `moduleType` and `actionType`. With `action`, the call matches `target` exactly. With `entryType`, it keeps  the events whose `target` contains the value. It ignores `entryType` without `target`, and `target` without  `action` or `entryType`. The call applies the filters first and the page  window after them. So a full page means more matching events may exist, and there is no total count. The audit  trail lifetime does not limit this call. Without `from`, it returns events back to the oldest one the portal  stores. The call returns 400 for a parameter of the wrong type, a `count` out of range, or an invalid date.
   *
   * REST API Reference for getAuditEventsByFilter Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-events-by-filter/
   *
   * @param userId The user who performed the action, given by portal user ID. Leave it at the empty GUID to keep the events of  every user. (optional)
   * @param moduleType The module the recorded action belongs to, spelled as `GET api/2.0/security/audit/types` lists it under  `moduleTypes`. `GET api/2.0/security/audit/mappers` shows which module records which action. The default  value keeps every module. (optional)
   * @param actionType The kind of change the action made, spelled as `GET api/2.0/security/audit/types` lists it under  `actionTypes`. The default value keeps every kind. (optional)
   * @param action The exact action recorded, spelled as the `messageAction` of `GET api/2.0/security/audit/mappers`. Naming  one narrows the answer to that single action and overrides `moduleType` and `actionType`, which stop  narrowing anything once it is set. (optional)
   * @param entryType The kind of object the action was performed on, spelled as `GET api/2.0/security/audit/types` lists it under  `entryTypes`. Pair it with `target` to filter by object without pinning a single action. (optional)
   * @param target The object the action was performed on, as the audit trail recorded it - a file name, a user account, a room  title. It is matched in full and exactly as stored, so it narrows the answer only when `action` or  `entryType` is set as well. (optional)
   * @param from The earliest moment an event may have been recorded at, read as a UTC instant. The `date` of the events that  come back is in the portal time zone instead, so the two do not line up on a portal that is not on UTC. (optional)
   * @param to The latest moment an event may have been recorded at, read as a UTC instant in the same way as `from`. (optional)
   * @param count How many events one page may hold. The maximum is also the default, so a client that wants shorter pages has  to ask for them; a full page means there may be further matches beyond it. (optional)
   * @param startIndex How many matching events to skip before the page begins, counting from the newest. Advance it by `count` to  walk backwards through the trail. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AuditEventArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditEventArrayWrapper getAuditEventsByFilter(@javax.annotation.Nullable UUID userId, @javax.annotation.Nullable LocationType moduleType, @javax.annotation.Nullable ActionType actionType, @javax.annotation.Nullable MessageAction action, @javax.annotation.Nullable EntryType entryType, @javax.annotation.Nullable String target, @javax.annotation.Nullable OffsetDateTime from, @javax.annotation.Nullable OffsetDateTime to, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/events/filter";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("userId", userId));
    localVarQueryParams.addAll(apiClient.parameterToPair("moduleType", moduleType));
    localVarQueryParams.addAll(apiClient.parameterToPair("actionType", actionType));
    localVarQueryParams.addAll(apiClient.parameterToPair("action", action));
    localVarQueryParams.addAll(apiClient.parameterToPair("entryType", entryType));
    localVarQueryParams.addAll(apiClient.parameterToPair("target", target));
    localVarQueryParams.addAll(apiClient.parameterToPair("from", from));
    localVarQueryParams.addAll(apiClient.parameterToPair("to", to));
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

    TypeReference<AuditEventArrayWrapper> localVarReturnType = new TypeReference<AuditEventArrayWrapper>() {};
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
   * Get audit lifetime settings
   * Returns the lifetimes of the login history and the audit trail, in days. The portal deletes login events older  than the login history lifetime. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login history  and audit trail section is turned off. The call does not need the audit option of the pricing plan. The call  is read-only. The audit trail lifetime sets how far `GET api/2.0/security/audit/events/last` and the audit  trail report look back. The login history lifetime does the same for the login history report. The audit  trail lifetime deletes no events and does not limit `GET api/2.0/security/audit/events/filter`. The  installation decides how long it stores audit events. To change the lifetimes, use  `POST api/2.0/security/audit/settings/lifetime`.
   *
   * REST API Reference for getAuditSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-settings/
   *
   * @return TenantAuditSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAuditSettingsWrapper getAuditSettings() throws ApiException {
    return this.getAuditSettings(Collections.emptyMap());
  }


  /**
   * Get audit lifetime settings
   * Returns the lifetimes of the login history and the audit trail, in days. The portal deletes login events older  than the login history lifetime. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login history  and audit trail section is turned off. The call does not need the audit option of the pricing plan. The call  is read-only. The audit trail lifetime sets how far `GET api/2.0/security/audit/events/last` and the audit  trail report look back. The login history lifetime does the same for the login history report. The audit  trail lifetime deletes no events and does not limit `GET api/2.0/security/audit/events/filter`. The  installation decides how long it stores audit events. To change the lifetimes, use  `POST api/2.0/security/audit/settings/lifetime`.
   *
   * REST API Reference for getAuditSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-settings/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantAuditSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAuditSettingsWrapper getAuditSettings(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/settings/lifetime";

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

    TypeReference<TenantAuditSettingsWrapper> localVarReturnType = new TypeReference<TenantAuditSettingsWrapper>() {};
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
   * Get audit trail mappers
   * Returns the audit actions as a tree of products, their modules, and the actions each module records. Pass  `productType` to keep one product, and `moduleType` to keep one module in each product. Omit both to get the  whole tree. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call needs neither the audit option of the pricing plan nor the login history and audit  trail section. The call is read-only. Each action has `messageAction`, the value of the `action` filter of  `GET api/2.0/security/audit/events/filter`. Its `actionType` and `entity` are the values of the `actionType`  and `entryType` filters there. If no product matches `productType`, the call returns an empty list, not an  error. If no module matches `moduleType`, the call returns the products with empty module lists. For flat  lists of the same names, use `GET api/2.0/security/audit/types`.
   *
   * REST API Reference for getAuditTrailMappers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-mappers/
   *
   * @param productType The product to keep, spelled as `GET api/2.0/security/audit/types` lists it under `productTypes`. Omitting  it keeps every product; a value no product matches yields an empty list rather than an error. (optional)
   * @param moduleType The module to keep inside the products that survive `productType`, spelled as  `GET api/2.0/security/audit/types` lists it under `moduleTypes`. Omitting it keeps every module of those  products. (optional)
   * @return AuditTrailProductArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditTrailProductArrayWrapper getAuditTrailMappers(@javax.annotation.Nullable ProductType productType, @javax.annotation.Nullable LocationType moduleType) throws ApiException {
    return this.getAuditTrailMappers(productType, moduleType, Collections.emptyMap());
  }


  /**
   * Get audit trail mappers
   * Returns the audit actions as a tree of products, their modules, and the actions each module records. Pass  `productType` to keep one product, and `moduleType` to keep one module in each product. Omit both to get the  whole tree. Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other  callers get 403. The call needs neither the audit option of the pricing plan nor the login history and audit  trail section. The call is read-only. Each action has `messageAction`, the value of the `action` filter of  `GET api/2.0/security/audit/events/filter`. Its `actionType` and `entity` are the values of the `actionType`  and `entryType` filters there. If no product matches `productType`, the call returns an empty list, not an  error. If no module matches `moduleType`, the call returns the products with empty module lists. For flat  lists of the same names, use `GET api/2.0/security/audit/types`.
   *
   * REST API Reference for getAuditTrailMappers Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-mappers/
   *
   * @param productType The product to keep, spelled as `GET api/2.0/security/audit/types` lists it under `productTypes`. Omitting  it keeps every product; a value no product matches yields an empty list rather than an error. (optional)
   * @param moduleType The module to keep inside the products that survive `productType`, spelled as  `GET api/2.0/security/audit/types` lists it under `moduleTypes`. Omitting it keeps every module of those  products. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AuditTrailProductArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditTrailProductArrayWrapper getAuditTrailMappers(@javax.annotation.Nullable ProductType productType, @javax.annotation.Nullable LocationType moduleType, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/mappers";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("productType", productType));
    localVarQueryParams.addAll(apiClient.parameterToPair("moduleType", moduleType));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AuditTrailProductArrayWrapper> localVarReturnType = new TypeReference<AuditTrailProductArrayWrapper>() {};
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
   * Get audit trail report status
   * Returns the state of the caller's audit trail report job. This is the call to poll after  `POST api/2.0/security/audit/events/report`. Repeat it until `isCompleted` is true. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In a  cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. The call is read-only and shows only the caller's own  job, never the report of another admin. The login history report has its own status call,  `GET api/2.0/security/audit/login/report`. An empty answer means the caller has no audit trail report job.  After a failed build, `error` holds the failure message. After a successful build, `resultFileId`,  `resultFileName`, and `resultFileUrl` describe the file. The portal saves the file in the caller's My  documents section. After the next report of this kind starts, the call no longer shows the finished job.
   *
   * REST API Reference for getAuditTrailReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-report/
   *
   * @return DocumentBuilderTaskWrapper
   * @throws ApiException if fails to make API call
   */
  public DocumentBuilderTaskWrapper getAuditTrailReport() throws ApiException {
    return this.getAuditTrailReport(Collections.emptyMap());
  }


  /**
   * Get audit trail report status
   * Returns the state of the caller's audit trail report job. This is the call to poll after  `POST api/2.0/security/audit/events/report`. Repeat it until `isCompleted` is true. Requires the  EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers get 403. In a  cloud installation, the call returns 402 if the pricing plan has no audit option. It also returns 402 if the  login history and audit trail section is turned off. The call is read-only and shows only the caller's own  job, never the report of another admin. The login history report has its own status call,  `GET api/2.0/security/audit/login/report`. An empty answer means the caller has no audit trail report job.  After a failed build, `error` holds the failure message. After a successful build, `resultFileId`,  `resultFileName`, and `resultFileUrl` describe the file. The portal saves the file in the caller's My  documents section. After the next report of this kind starts, the call no longer shows the finished job.
   *
   * REST API Reference for getAuditTrailReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-report/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return DocumentBuilderTaskWrapper
   * @throws ApiException if fails to make API call
   */
  public DocumentBuilderTaskWrapper getAuditTrailReport(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/events/report";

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

    TypeReference<DocumentBuilderTaskWrapper> localVarReturnType = new TypeReference<DocumentBuilderTaskWrapper>() {};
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
   * Get audit trail types
   * Returns the names that the audit filters accept, as five flat lists. The lists are `actions`, `actionTypes`,  `productTypes`, `moduleTypes`, and `entryTypes`. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. The call needs neither the audit option of the pricing  plan nor the login history and audit trail section. The call is read-only and takes no parameters. The names  change only with the portal version, so you can read them once and reuse them. Send them as the filter values  of `GET api/2.0/security/audit/events/filter` and `GET api/2.0/security/audit/login/filter`. To see which  module records which action, use `GET api/2.0/security/audit/mappers`.
   *
   * REST API Reference for getAuditTrailTypes Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-types/
   *
   * @return AuditTrailTypesWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditTrailTypesWrapper getAuditTrailTypes() throws ApiException {
    return this.getAuditTrailTypes(Collections.emptyMap());
  }


  /**
   * Get audit trail types
   * Returns the names that the audit filters accept, as five flat lists. The lists are `actions`, `actionTypes`,  `productTypes`, `moduleTypes`, and `entryTypes`. Requires the EditPortalSettings permission, which the portal  owner and DocSpace admins have. Other callers get 403. The call needs neither the audit option of the pricing  plan nor the login history and audit trail section. The call is read-only and takes no parameters. The names  change only with the portal version, so you can read them once and reuse them. Send them as the filter values  of `GET api/2.0/security/audit/events/filter` and `GET api/2.0/security/audit/login/filter`. To see which  module records which action, use `GET api/2.0/security/audit/mappers`.
   *
   * REST API Reference for getAuditTrailTypes Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-audit-trail-types/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AuditTrailTypesWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditTrailTypesWrapper getAuditTrailTypes(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/types";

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

    TypeReference<AuditTrailTypesWrapper> localVarReturnType = new TypeReference<AuditTrailTypesWrapper>() {};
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
   * Get recent audit events
   * Returns the 20 most recent audit events of the portal, newest first. Audit events record what members created,  changed, deleted, shared, or set. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login  history and audit trail section is turned off. The call is read-only. It looks back  only as far as the audit trail lifetime of `GET api/2.0/security/audit/settings/lifetime`. In `actionText`,  the call cuts every inserted value to 50 characters. An empty list means the portal recorded no audit events  in that period. To filter by user, module, action, or period, use `GET api/2.0/security/audit/events/filter`.
   *
   * REST API Reference for getLastAuditEvents Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-last-audit-events/
   *
   * @return AuditEventArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditEventArrayWrapper getLastAuditEvents() throws ApiException {
    return this.getLastAuditEvents(Collections.emptyMap());
  }


  /**
   * Get recent audit events
   * Returns the 20 most recent audit events of the portal, newest first. Audit events record what members created,  changed, deleted, shared, or set. Requires the EditPortalSettings permission, which the portal owner and  DocSpace admins have. Other callers get 403. In a cloud installation, the call returns 402 if the login  history and audit trail section is turned off. The call is read-only. It looks back  only as far as the audit trail lifetime of `GET api/2.0/security/audit/settings/lifetime`. In `actionText`,  the call cuts every inserted value to 50 characters. An empty list means the portal recorded no audit events  in that period. To filter by user, module, action, or period, use `GET api/2.0/security/audit/events/filter`.
   *
   * REST API Reference for getLastAuditEvents Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-last-audit-events/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return AuditEventArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AuditEventArrayWrapper getLastAuditEvents(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/events/last";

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

    TypeReference<AuditEventArrayWrapper> localVarReturnType = new TypeReference<AuditEventArrayWrapper>() {};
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
   * Set audit lifetime settings
   * Sets the lifetimes of the login history and the audit trail, in days, and returns the stored values.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. In a cloud installation, the call returns 402 if the pricing plan has no audit option. It also  returns 402 if the login history and audit trail section is turned off. The call changes data and replaces  both values. So send both in `settings`, with the current value for the one that stays. To read the current  values, use `GET api/2.0/security/audit/settings/lifetime`. You can repeat the call with the same body. The  change takes effect immediately for `GET api/2.0/security/audit/events/last` and for both reports. A shorter  login history lifetime lets the daily cleanup permanently delete older login events. A shorter audit trail  lifetime deletes nothing. Older audit events stay in `GET api/2.0/security/audit/events/filter`. They return  to the recent events and the report when the lifetime grows. The call  returns 400 if the body has no `settings` or a lifetime is outside 1 to 180 days. It then saves neither value.
   *
   * REST API Reference for setAuditSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-audit-settings/
   *
   * @param tenantAuditSettingsRequestDto  (optional)
   * @return TenantAuditSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAuditSettingsWrapper setAuditSettings(@javax.annotation.Nullable TenantAuditSettingsRequestDto tenantAuditSettingsRequestDto) throws ApiException {
    return this.setAuditSettings(tenantAuditSettingsRequestDto, Collections.emptyMap());
  }


  /**
   * Set audit lifetime settings
   * Sets the lifetimes of the login history and the audit trail, in days, and returns the stored values.  Requires the EditPortalSettings permission, which the portal owner and DocSpace admins have. Other callers  get 403. In a cloud installation, the call returns 402 if the pricing plan has no audit option. It also  returns 402 if the login history and audit trail section is turned off. The call changes data and replaces  both values. So send both in `settings`, with the current value for the one that stays. To read the current  values, use `GET api/2.0/security/audit/settings/lifetime`. You can repeat the call with the same body. The  change takes effect immediately for `GET api/2.0/security/audit/events/last` and for both reports. A shorter  login history lifetime lets the daily cleanup permanently delete older login events. A shorter audit trail  lifetime deletes nothing. Older audit events stay in `GET api/2.0/security/audit/events/filter`. They return  to the recent events and the report when the lifetime grows. The call  returns 400 if the body has no `settings` or a lifetime is outside 1 to 180 days. It then saves neither value.
   *
   * REST API Reference for setAuditSettings Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-audit-settings/
   *
   * @param tenantAuditSettingsRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return TenantAuditSettingsWrapper
   * @throws ApiException if fails to make API call
   */
  public TenantAuditSettingsWrapper setAuditSettings(@javax.annotation.Nullable TenantAuditSettingsRequestDto tenantAuditSettingsRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = tenantAuditSettingsRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/settings/lifetime";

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

    TypeReference<TenantAuditSettingsWrapper> localVarReturnType = new TypeReference<TenantAuditSettingsWrapper>() {};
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
   * Terminate audit trail report
   * Cancels the caller's audit trail report job and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. In a cloud installation,  the call returns 402 if the pricing plan has no audit option. It also returns 402 if the login history and  audit trail section is turned off. The call queues the cancellation for the service that builds reports. So a  200 response means that the service got the request, not that the job has stopped. To check, repeat  `GET api/2.0/security/audit/events/report` until it returns an empty answer. The call affects only the  caller's own audit trail report. To cancel the login history report, use  `DELETE api/2.0/security/audit/login/report`. You can repeat the call, and a call with no running job is not  an error. A job cancelled before it saved the file leaves nothing in My documents. To build the report again,  use `POST api/2.0/security/audit/events/report`.
   *
   * REST API Reference for terminateAuditTrailReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-audit-trail-report/
   *
   * @throws ApiException if fails to make API call
   */
  public void terminateAuditTrailReport() throws ApiException {
    this.terminateAuditTrailReport(Collections.emptyMap());
  }


  /**
   * Terminate audit trail report
   * Cancels the caller's audit trail report job and removes it from the queue. Requires the EditPortalSettings  permission, which the portal owner and DocSpace admins have. Other callers get 403. In a cloud installation,  the call returns 402 if the pricing plan has no audit option. It also returns 402 if the login history and  audit trail section is turned off. The call queues the cancellation for the service that builds reports. So a  200 response means that the service got the request, not that the job has stopped. To check, repeat  `GET api/2.0/security/audit/events/report` until it returns an empty answer. The call affects only the  caller's own audit trail report. To cancel the login history report, use  `DELETE api/2.0/security/audit/login/report`. You can repeat the call, and a call with no running job is not  an error. A job cancelled before it saved the file leaves nothing in My documents. To build the report again,  use `POST api/2.0/security/audit/events/report`.
   *
   * REST API Reference for terminateAuditTrailReport Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/terminate-audit-trail-report/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void terminateAuditTrailReport(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/security/audit/events/report";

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
