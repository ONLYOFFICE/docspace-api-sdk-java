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

import org.openapitools.client.model.AccountEntryArrayWrapper;
import org.openapitools.client.model.AccountLoginType;
import org.openapitools.client.model.AccountSearchArea;
import org.openapitools.client.model.EmployeeActivationStatus;
import org.openapitools.client.model.EmployeeArrayWrapper;
import org.openapitools.client.model.EmployeeFullArrayWrapper;
import org.openapitools.client.model.EmployeeStatus;
import org.openapitools.client.model.EmployeeType;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.Payments;
import org.openapitools.client.model.QuotaFilter;
import org.openapitools.client.model.SortOrder;
import java.util.UUID;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class SearchApi extends BaseApi {

  public SearchApi() {
    super(Configuration.getDefaultApiClient());
  }

  public SearchApi(ApiClient apiClient) {
    super(apiClient);
  }

  private String fields;

  /**
   * Specifies which fields should be included in the API response.
   * @param fields A comma-separated list of field paths to include in the response
   * @return this (for method chaining)
   */
  public SearchApi withFields(String fields) {
      this.fields = fields;
      return this;
  }

  /**
   * Search accounts for a file
   * Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFilesShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAccountsEntriesWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search accounts for a file
   * Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFilesShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getAccountsEntriesWithFilesShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/accounts/file/{id}/search"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AccountEntryArrayWrapper> localVarReturnType = new TypeReference<AccountEntryArrayWrapper>() {};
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
   * Search accounts for a file (third-party storage)
   * Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFilesShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAccountsEntriesWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search accounts for a file (third-party storage)
   * Returns the users and groups that match a search, with whether each one has access to the file. Requires the right  to change the access of the file. Other callers get 403. If no file has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. A user or a guest can call it for their own file. They find only the group Everyone and  the accounts they work with. These are the owners and members of their rooms, directly or through a group.  Accounts with their own record that gives access also count. A record on a parent folder counts too. For another  account, they get only the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can  filter by the `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count`  is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-files-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFilesShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getAccountsEntriesWithFilesShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/accounts/file/{id}/search"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AccountEntryArrayWrapper> localVarReturnType = new TypeReference<AccountEntryArrayWrapper>() {};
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
   * Search accounts for a folder
   * Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFoldersShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAccountsEntriesWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search accounts for a folder
   * Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFoldersShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getAccountsEntriesWithFoldersShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/accounts/folder/{id}/search"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AccountEntryArrayWrapper> localVarReturnType = new TypeReference<AccountEntryArrayWrapper>() {};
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
   * Search accounts for a folder (third-party storage)
   * Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFoldersShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAccountsEntriesWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search accounts for a folder (third-party storage)
   * Returns the users and groups that match a search, with whether each one has access to the folder. Requires the  right to change the access of the folder. Other callers get 403. If no folder has the ID, the call returns 404.  The call is read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches  users by first name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user  must match every term between spaces. With `filterSeparator`, a user may match any one term. Groups always match  the whole text, and they include the system group Everyone. The call returns groups first, sorted by name, and  then users. The `count` and `startIndex` parameters page over both together, and the total counts both. The  `excludeShared` flag keeps only accounts without access and wins over `includeShared`. The `includeShared` flag  filters only users, so groups without access still appear. Groups ignore the user filters, such as  `employeeStatus`, `area`, and `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related  to them. With `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner  and for an account with a record that denies access. A user or a guest can call it for their own folder. They find  only the group Everyone and the accounts they work with. These are the owners and members of their rooms, directly  or through a group. Accounts with their own record that gives access also count. A record on a parent folder  counts too. For another account, they get only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-folders-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithFoldersShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getAccountsEntriesWithFoldersShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/accounts/folder/{id}/search"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AccountEntryArrayWrapper> localVarReturnType = new TypeReference<AccountEntryArrayWrapper>() {};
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
   * Search accounts for a room
   * Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithRoomsShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithRoomsShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAccountsEntriesWithRoomsShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search accounts for a room
   * Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithRoomsShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithRoomsShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getAccountsEntriesWithRoomsShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/accounts/room/{id}/search"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AccountEntryArrayWrapper> localVarReturnType = new TypeReference<AccountEntryArrayWrapper>() {};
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
   * Search accounts for a room (third-party storage)
   * Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithRoomsShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithRoomsShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getAccountsEntriesWithRoomsShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search accounts for a room (third-party storage)
   * Returns the users and groups that match a search, with whether each one has access to the room. Requires the right  to change the access of the room. Other callers get 403. If no room has the ID, the call returns 404. The call is  read-only. If `filterValue` is empty, it returns an empty list and a total of 0. The call matches users by first  name, last name, or email, and groups by name, ignoring case. Without `filterSeparator`, a user must match every  term between spaces. With `filterSeparator`, a user may match any one term. Groups always match the whole text,  and they include the system group Everyone. The call returns groups first, sorted by name, and then users. The  `count` and `startIndex` parameters page over both together, and the total counts both. The `excludeShared` flag  keeps only accounts without access and wins over `includeShared`. The `includeShared` flag filters only users, so  groups without access still appear. Groups ignore the user filters, such as `employeeStatus`, `area`, and  `employeeTypes`. A caller who is not a DocSpace admin sees only the guests related to them. With `area` set to  `All`, they also see guests with access. The `shared` field is also true for the owner and for an account with a  record that denies access. Only a DocSpace admin can filter by the `inviterId` of another account. For other  callers, the call ignores such an `inviterId`. If `count` is out of range, the call returns 400.
   *
   * REST API Reference for getAccountsEntriesWithRoomsShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-accounts-entries-with-rooms-shared/
   *
   * @param id The ID of the room, folder or file whose access the search is run against, taken from the route. It is an  integer for an entry stored in DocSpace and a provider-specific string for an entry in a connected  third-party storage. (required)
   * @param employeeStatus Keeps only the users in the given account state: `Active` for a working account, `Terminated` for a disabled  one and `Pending` for one that has not accepted its invitation yet. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the users whose activation is in the given state: `NotActivated` for an account that has never  been activated, `Activated` for one that completed the activation, `Pending` for one whose invitation is  still open, and `AutoGenerated` for an account created by the portal itself. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when adding new  members. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when  `excludeShared` is also set. (optional)
   * @param invitedByMe Keeps only the users invited by the caller when true, and only the users invited by somebody else when false.  Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the users invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the users of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page, counting groups and users together. It defaults to 100, which is also the largest value  the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts, counted over the groups and users together. It defaults  to 0, and the total number of matches is reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to search for, matched case-insensitively against the first name, the last name and the email. It is  required in practice: while it is empty the search returns nothing at all rather than every account. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return AccountEntryArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public AccountEntryArrayWrapper getAccountsEntriesWithRoomsShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getAccountsEntriesWithRoomsShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/accounts/room/{id}/search"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<AccountEntryArrayWrapper> localVarReturnType = new TypeReference<AccountEntryArrayWrapper>() {};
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
   * Search users
   * Searches the active accounts of the portal by the term in the path. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. With `filterBy` set to `group`, `filterValue` is a group  ID. The call then keeps only the members of that group. If it is not a group ID, the call returns 400. To  search in all states, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for getSearch Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-search/
   *
   * @param query The term to look for, taken from the route. Only accounts with the `Active` status are searched. (required)
   * @param filterBy The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. (optional)
   * @param filterValue The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getSearch(@javax.annotation.Nonnull String query, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getSearch(query, filterBy, filterValue, Collections.emptyMap());
  }


  /**
   * Search users
   * Searches the active accounts of the portal by the term in the path. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. With `filterBy` set to `group`, `filterValue` is a group  ID. The call then keeps only the members of that group. If it is not a group ID, the call returns 400. To  search in all states, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for getSearch Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-search/
   *
   * @param query The term to look for, taken from the route. Only accounts with the `Active` status are searched. (required)
   * @param filterBy The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. (optional)
   * @param filterValue The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getSearch(@javax.annotation.Nonnull String query, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'query' is set
    if (query == null) {
      throw new ApiException(400, "Missing the required parameter 'query' when calling getSearch");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/@search/{query}"
      .replaceAll("\\{" + "query" + "\\}", apiClient.escapeString(apiClient.parameterToString(query)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("filterBy", filterBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Filter users in brief
   * Returns a page of the accounts that match all the given filters, with short profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only. The response has the total number of matches. If `count` is out of  range, the call returns 400. If both are set, `employeeType` wins over `employeeTypes`. With `withoutGroup`, the  call ignores `groupId`. The `area` filter cancels the type filters that contradict it. For full profiles with  the same filters, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for getSimpleByFilter Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-simple-by-filter/
   *
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param groupId Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param employeeType Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. (optional)
   * @param employeeTypes Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. (optional)
   * @param isAdministrator Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. (optional)
   * @param payments Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. (optional)
   * @param accountLoginType Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. (optional)
   * @param quotaFilter Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. (optional)
   * @param withoutGroup Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. (optional)
   * @param excludeGroup Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. (optional)
   * @return EmployeeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeArrayWrapper getSimpleByFilter(@javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable UUID groupId, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable EmployeeType employeeType, @javax.annotation.Nullable List<Integer> employeeTypes, @javax.annotation.Nullable Boolean isAdministrator, @javax.annotation.Nullable Payments payments, @javax.annotation.Nullable AccountLoginType accountLoginType, @javax.annotation.Nullable QuotaFilter quotaFilter, @javax.annotation.Nullable Boolean withoutGroup, @javax.annotation.Nullable Boolean excludeGroup, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getSimpleByFilter(employeeStatus, groupId, activationStatus, employeeType, employeeTypes, isAdministrator, payments, accountLoginType, quotaFilter, withoutGroup, excludeGroup, invitedByMe, inviterId, area, count, startIndex, sortBy, sortOrder, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Filter users in brief
   * Returns a page of the accounts that match all the given filters, with short profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only. The response has the total number of matches. If `count` is out of  range, the call returns 400. If both are set, `employeeType` wins over `employeeTypes`. With `withoutGroup`, the  call ignores `groupId`. The `area` filter cancels the type filters that contradict it. For full profiles with  the same filters, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for getSimpleByFilter Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-simple-by-filter/
   *
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param groupId Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param employeeType Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. (optional)
   * @param employeeTypes Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. (optional)
   * @param isAdministrator Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. (optional)
   * @param payments Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. (optional)
   * @param accountLoginType Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. (optional)
   * @param quotaFilter Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. (optional)
   * @param withoutGroup Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. (optional)
   * @param excludeGroup Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeArrayWrapper getSimpleByFilter(@javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable UUID groupId, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable EmployeeType employeeType, @javax.annotation.Nullable List<Integer> employeeTypes, @javax.annotation.Nullable Boolean isAdministrator, @javax.annotation.Nullable Payments payments, @javax.annotation.Nullable AccountLoginType accountLoginType, @javax.annotation.Nullable QuotaFilter quotaFilter, @javax.annotation.Nullable Boolean withoutGroup, @javax.annotation.Nullable Boolean excludeGroup, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/simple/filter";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("groupId", groupId));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("employeeType", employeeType));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("isAdministrator", isAdministrator));
    localVarQueryParams.addAll(apiClient.parameterToPair("payments", payments));
    localVarQueryParams.addAll(apiClient.parameterToPair("accountLoginType", accountLoginType));
    localVarQueryParams.addAll(apiClient.parameterToPair("quotaFilter", quotaFilter));
    localVarQueryParams.addAll(apiClient.parameterToPair("withoutGroup", withoutGroup));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeGroup", excludeGroup));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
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

    TypeReference<EmployeeArrayWrapper> localVarReturnType = new TypeReference<EmployeeArrayWrapper>() {};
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
   * Search users for a file
   * Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.
   *
   * REST API Reference for getUsersWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFilesShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getUsersWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search users for a file
   * Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.
   *
   * REST API Reference for getUsersWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFilesShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getUsersWithFilesShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/file/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users for a file (third-party storage)
   * Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.
   *
   * REST API Reference for getUsersWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFilesShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getUsersWithFilesShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search users for a file (third-party storage)
   * Returns the portal accounts that match a search, with whether each one has access to the file. Any signed-in user  with read access to the file can call it, except a guest. Other callers get 403. If no file has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. Only a caller with the right to change the access learns who has access. For  other callers, `shared` is always false, and `includeShared` returns an empty list with a total of 0. For them,  `excludeShared` removes no account. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. If the user learns who has access, accounts with their own  record that gives access also count. A record on a parent folder counts too. For another account, a user gets only  the id, names, email, avatars, type flags, status, and `shared`. Only a DocSpace admin can filter by the  `inviterId` of another account. For other callers, the call ignores such an `inviterId`. If `count` is out of  range, the call returns 400. To search users and groups together, use `GET api/2.0/accounts/file/{id}/search`.
   *
   * REST API Reference for getUsersWithFilesShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-files-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFilesShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getUsersWithFilesShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/file/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users for a folder
   * Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.
   *
   * REST API Reference for getUsersWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFoldersShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getUsersWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search users for a folder
   * Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.
   *
   * REST API Reference for getUsersWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFoldersShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getUsersWithFoldersShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/folder/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users for a folder (third-party storage)
   * Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.
   *
   * REST API Reference for getUsersWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFoldersShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getUsersWithFoldersShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search users for a folder (third-party storage)
   * Returns the portal accounts that match a search, with whether each one has access to the folder. Any signed-in  user with read access to the folder can call it, except a guest. Other callers get 403. If no folder has the ID,  the call returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the  other filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it  returns only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each  profile shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it,  and `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With  `area` set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an  account with a record that denies access. Only a caller with the right to change the access learns who has access.  A member of a room also learns it if the folder is that room. For other callers, `shared` is always false, and  `includeShared` returns an empty list with a total of 0. For them, `excludeShared` removes no account. A user sees  only the accounts they work with. These are the owners and members of the user's rooms, directly or through a  group. If the user learns who has access, accounts with their own record that gives access also count. A record on  a parent folder counts too. For another account, a user gets only the id, names, email, avatars, type flags,  status, and `shared`. Only a DocSpace admin can filter by the `inviterId` of another account. For other callers,  the call ignores such an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups  together, use `GET api/2.0/accounts/folder/{id}/search`.
   *
   * REST API Reference for getUsersWithFoldersShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-folders-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithFoldersShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getUsersWithFoldersShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/folder/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users for a room
   * Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.
   *
   * REST API Reference for getUsersWithRoomShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithRoomShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getUsersWithRoomShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search users for a room
   * Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.
   *
   * REST API Reference for getUsersWithRoomShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithRoomShared(@javax.annotation.Nonnull Integer id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getUsersWithRoomShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/room/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users for a room (third-party storage)
   * Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.
   *
   * REST API Reference for getUsersWithRoomShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithRoomShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.getUsersWithRoomShared(id, employeeStatus, activationStatus, excludeShared, includeShared, invitedByMe, inviterId, area, employeeTypes, count, startIndex, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Search users for a room (third-party storage)
   * Returns the portal accounts that match a search, with whether each one has access to the room. Any signed-in user  with read access to the room can call it, except a guest. Other callers get 403. If no room has the ID, the call  returns 404. The call is read-only. If `filterValue` is empty, it returns every account that matches the other  filters. With `excludeShared`, the call returns only accounts without access. With `includeShared`, it returns  only accounts with access. If both are set, `excludeShared` wins. Without them, the `shared` field of each profile  shows the access. The call does not sort the list. The `count` and `startIndex` parameters page over it, and  `total` counts all matches. A caller who is not a DocSpace admin sees only the guests related to them. With `area`  set to `All`, they also see guests with access. The `shared` field is also true for the owner and for an account  with a record that denies access. A user sees only the accounts they work with. These are the owners and members  of the user's rooms, directly or through a group. Accounts with their own record on the room that gives access  also count. For another account, a user gets only the id, names, email, avatars, type flags, status, and `shared`.  Only a DocSpace admin can filter by the `inviterId` of another account. For other callers, the call ignores such  an `inviterId`. If `count` is out of range, the call returns 400. To search users and groups together, use `GET  api/2.0/accounts/room/{id}/search`.
   *
   * REST API Reference for getUsersWithRoomShared Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-users-with-room-shared/
   *
   * @param id The ID of the room, folder or file the search is run against, taken from the route. It is an integer for an  entry stored in DocSpace and a provider-specific string for an entry in a connected third-party storage. (required)
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param excludeShared Keeps only the accounts that have no access record on the entry yet, which is the set to offer when granting  access. It takes precedence over `includeShared`, and every returned entry has `shared` set to false. (optional)
   * @param includeShared Keeps only the accounts that already have an access record on the entry, a denying one included, which is the set to offer when changing or  revoking access. Every returned entry has `shared` set to true, and the flag is ignored when `excludeShared`  is also set. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only - and for a caller who is not a DocSpace  administrator, only the guests that caller is related to. (optional)
   * @param employeeTypes Keeps only the accounts of the listed types, combined as alternatives. An empty list, which is the default,  searches every type. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split the  value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to get  every account the caller may offer access to. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper getUsersWithRoomShared(@javax.annotation.Nonnull String id, @javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable Boolean excludeShared, @javax.annotation.Nullable Boolean includeShared, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable List<EmployeeType> employeeTypes, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'id' is set
    if (id == null) {
      throw new ApiException(400, "Missing the required parameter 'id' when calling getUsersWithRoomShared");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/room/{id}"
      .replaceAll("\\{" + "id" + "\\}", apiClient.escapeString(apiClient.parameterToString(id)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeShared", excludeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("includeShared", includeShared));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Filter users in detail
   * Returns a page of the accounts that match all the given filters, with full profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only and works on an unpaid portal. The response has the total number of  matches. If `count` is out of range, the call returns 400. If both are set, `employeeType` wins over  `employeeTypes`. With `withoutGroup`, the call ignores `groupId`. The `area` filter cancels the type filters  that contradict it. For short profiles with the same filters, use `GET api/2.0/people/simple/filter`.
   *
   * REST API Reference for searchUsersByExtendedFilter Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-extended-filter/
   *
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param groupId Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param employeeType Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. (optional)
   * @param employeeTypes Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. (optional)
   * @param isAdministrator Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. (optional)
   * @param payments Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. (optional)
   * @param accountLoginType Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. (optional)
   * @param quotaFilter Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. (optional)
   * @param withoutGroup Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. (optional)
   * @param excludeGroup Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper searchUsersByExtendedFilter(@javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable UUID groupId, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable EmployeeType employeeType, @javax.annotation.Nullable List<Integer> employeeTypes, @javax.annotation.Nullable Boolean isAdministrator, @javax.annotation.Nullable Payments payments, @javax.annotation.Nullable AccountLoginType accountLoginType, @javax.annotation.Nullable QuotaFilter quotaFilter, @javax.annotation.Nullable Boolean withoutGroup, @javax.annotation.Nullable Boolean excludeGroup, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.searchUsersByExtendedFilter(employeeStatus, groupId, activationStatus, employeeType, employeeTypes, isAdministrator, payments, accountLoginType, quotaFilter, withoutGroup, excludeGroup, invitedByMe, inviterId, area, count, startIndex, sortBy, sortOrder, filterSeparator, filterValue, Collections.emptyMap());
  }


  /**
   * Filter users in detail
   * Returns a page of the accounts that match all the given filters, with full profiles. Requires a room admin, a  DocSpace admin, or an admin of the People module. Other callers get 403. A DocSpace admin sees more accounts  than a room admin. The call is read-only and works on an unpaid portal. The response has the total number of  matches. If `count` is out of range, the call returns 400. If both are set, `employeeType` wins over  `employeeTypes`. With `withoutGroup`, the call ignores `groupId`. The `area` filter cancels the type filters  that contradict it. For short profiles with the same filters, use `GET api/2.0/people/simple/filter`.
   *
   * REST API Reference for searchUsersByExtendedFilter Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-extended-filter/
   *
   * @param employeeStatus Keeps only the accounts in the given state: `Active` for working accounts, `Terminated` for disabled ones  and `Pending` for open invitations. Omit it to search every state. (optional)
   * @param groupId Keeps only the members of this group, or excludes them when `excludeGroup` is true. It is ignored when  `withoutGroup` is set. (optional)
   * @param activationStatus Keeps only the accounts whose activation is in the given state: `NotActivated`, `Activated`, `Pending` or  `AutoGenerated`. Omit it to search every state. (optional)
   * @param employeeType Keeps only the accounts of this single type: `DocSpaceAdmin`, `RoomAdmin`, `User` or `Guest`. When it is  sent it wins over `employeeTypes`, and a type that contradicts `area` is dropped. (optional)
   * @param employeeTypes Keeps the accounts of any of the listed types, combined as alternatives. It is ignored when `employeeType`  is also sent. (optional)
   * @param isAdministrator Set it to true to keep only the DocSpace administrators and the module administrators. Setting it to false  is the same as omitting it and does not exclude administrators. (optional)
   * @param payments Keeps only the accounts that take a paid seat when `Paid`, or only the guests and members that do not when  `Free`. Omit it to search both. (optional)
   * @param accountLoginType Keeps only the accounts that sign in this way: `SSO`, `LDAP`, or `Standart` for an ordinary portal  password. Omit it to search all of them. (optional)
   * @param quotaFilter Keeps only the accounts whose storage quota is the portal default when `Default`, or set individually when  `Custom`. `All`, which is the same as omitting the field, searches both. (optional)
   * @param withoutGroup Set it to true to keep only the accounts that belong to no group at all, which makes `groupId` and  `excludeGroup` irrelevant. (optional)
   * @param excludeGroup Inverts `groupId`: with true the members of that group are left out instead of being the only ones kept. It  has no effect without `groupId`. (optional)
   * @param invitedByMe Keeps only the accounts invited by the caller when true, and only those invited by somebody else when  false. Omit it to search regardless of who sent the invitation. (optional)
   * @param inviterId Keeps only the accounts invited by the account with this ID. Omit it to search regardless of who sent the  invitation. (optional)
   * @param area The part of the portal to search in: `All`, the default, searches members and guests together, `People`  leaves the guests out, and `Guests` returns guests only. It also cancels the type filters that contradict  it. (optional)
   * @param count The size of the page. It defaults to 100, which is also the largest value the operation accepts. (optional)
   * @param startIndex The number of matches to skip before the page starts. It defaults to 0, and the total number of matches is  reported in the total count of the response. (optional)
   * @param sortBy What to order the accounts by, compared without regard to case: `FirstName`, `LastName`, `DisplayName`,  `Type`, `Email`, `Department`, `UsedSpace`, `CreatedBy` or `RegistrationDate`. (optional)
   * @param sortOrder The direction of the ordering: `Ascending`, which is the default, or `Descending`. (optional)
   * @param filterSeparator The character that splits `filterValue` into several terms, of which any one may match. Omit it to split  the value on spaces instead, in which case every term has to match. (optional)
   * @param filterValue The text to match against the first name, the last name and the email, case-insensitively. Omit it to apply  no text filter at all. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper searchUsersByExtendedFilter(@javax.annotation.Nullable EmployeeStatus employeeStatus, @javax.annotation.Nullable UUID groupId, @javax.annotation.Nullable EmployeeActivationStatus activationStatus, @javax.annotation.Nullable EmployeeType employeeType, @javax.annotation.Nullable List<Integer> employeeTypes, @javax.annotation.Nullable Boolean isAdministrator, @javax.annotation.Nullable Payments payments, @javax.annotation.Nullable AccountLoginType accountLoginType, @javax.annotation.Nullable QuotaFilter quotaFilter, @javax.annotation.Nullable Boolean withoutGroup, @javax.annotation.Nullable Boolean excludeGroup, @javax.annotation.Nullable Boolean invitedByMe, @javax.annotation.Nullable UUID inviterId, @javax.annotation.Nullable AccountSearchArea area, @javax.annotation.Nullable Integer count, @javax.annotation.Nullable Integer startIndex, @javax.annotation.Nullable String sortBy, @javax.annotation.Nullable SortOrder sortOrder, @javax.annotation.Nullable String filterSeparator, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/filter";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("employeeStatus", employeeStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("groupId", groupId));
    localVarQueryParams.addAll(apiClient.parameterToPair("activationStatus", activationStatus));
    localVarQueryParams.addAll(apiClient.parameterToPair("employeeType", employeeType));
    localVarCollectionQueryParams.addAll(apiClient.parameterToPairs("multi", "employeeTypes", employeeTypes));
    localVarQueryParams.addAll(apiClient.parameterToPair("isAdministrator", isAdministrator));
    localVarQueryParams.addAll(apiClient.parameterToPair("payments", payments));
    localVarQueryParams.addAll(apiClient.parameterToPair("accountLoginType", accountLoginType));
    localVarQueryParams.addAll(apiClient.parameterToPair("quotaFilter", quotaFilter));
    localVarQueryParams.addAll(apiClient.parameterToPair("withoutGroup", withoutGroup));
    localVarQueryParams.addAll(apiClient.parameterToPair("excludeGroup", excludeGroup));
    localVarQueryParams.addAll(apiClient.parameterToPair("invitedByMe", invitedByMe));
    localVarQueryParams.addAll(apiClient.parameterToPair("inviterId", inviterId));
    localVarQueryParams.addAll(apiClient.parameterToPair("area", area));
    localVarQueryParams.addAll(apiClient.parameterToPair("count", count));
    localVarQueryParams.addAll(apiClient.parameterToPair("startIndex", startIndex));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortBy", sortBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("sortOrder", sortOrder));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterSeparator", filterSeparator));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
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

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users by query
   * Searches the active accounts of the portal by the term in `query`. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. It has no group filter. To filter by group, use  `GET api/2.0/people/@search/{query}`. To search in all states, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for searchUsersByQuery Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-query/
   *
   * @param query The term to look for. Only accounts with the `Active` status are searched, and this is the only parameter the  operation reads. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper searchUsersByQuery(@javax.annotation.Nullable String query) throws ApiException {
    return this.searchUsersByQuery(query, Collections.emptyMap());
  }


  /**
   * Search users by query
   * Searches the active accounts of the portal by the term in `query`. Requires a DocSpace admin. Other callers get  403, including a room admin. The call skips pending and disabled accounts. The call is read-only. It returns all  matches with full profiles, without paging or a total. It has no group filter. To filter by group, use  `GET api/2.0/people/@search/{query}`. To search in all states, use `GET api/2.0/people/filter`.
   *
   * REST API Reference for searchUsersByQuery Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-query/
   *
   * @param query The term to look for. Only accounts with the `Active` status are searched, and this is the only parameter the  operation reads. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper searchUsersByQuery(@javax.annotation.Nullable String query, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/search";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("query", query));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
   * Search users by status filter
   * Searches the accounts with the status from the route. The term in `query` must be in the name, user name, email,  or contacts. Requires a DocSpace admin. Other callers get 403, including a room admin. The call is read-only. It  matches the term as a substring and ignores case. If `query` is missing, the call returns 400. With `filterBy`  set to `group`, `filterValue` is a group ID. The call then keeps only the members of that group. If it is not a  group ID, the call returns 400. The list has no paging, no total, and no fixed order. For a page with a total,  use `GET api/2.0/people/filter`.
   *
   * REST API Reference for searchUsersByStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-status/
   *
   * @param status The account state to search in, taken from the route: `Active` for working accounts, `Terminated` for  disabled ones, `Pending` for open invitations, or `All` for every state. (required)
   * @param query The term to look for, matched as a case-insensitive substring of the first name, the last name, the user  name, the email and the contacts. It is required in practice, because the search cannot run without it. (optional)
   * @param filterBy The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. (optional)
   * @param filterValue The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. (optional)
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper searchUsersByStatus(@javax.annotation.Nonnull EmployeeStatus status, @javax.annotation.Nullable String query, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable String filterValue) throws ApiException {
    return this.searchUsersByStatus(status, query, filterBy, filterValue, Collections.emptyMap());
  }


  /**
   * Search users by status filter
   * Searches the accounts with the status from the route. The term in `query` must be in the name, user name, email,  or contacts. Requires a DocSpace admin. Other callers get 403, including a room admin. The call is read-only. It  matches the term as a substring and ignores case. If `query` is missing, the call returns 400. With `filterBy`  set to `group`, `filterValue` is a group ID. The call then keeps only the members of that group. If it is not a  group ID, the call returns 400. The list has no paging, no total, and no fixed order. For a page with a total,  use `GET api/2.0/people/filter`.
   *
   * REST API Reference for searchUsersByStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/search-users-by-status/
   *
   * @param status The account state to search in, taken from the route: `Active` for working accounts, `Terminated` for  disabled ones, `Pending` for open invitations, or `All` for every state. (required)
   * @param query The term to look for, matched as a case-insensitive substring of the first name, the last name, the user  name, the email and the contacts. It is required in practice, because the search cannot run without it. (optional)
   * @param filterBy The only recognised value is `group`, which turns `filterValue` into a group ID and keeps only the members of  that group. Any other value, and omitting the field, applies no group filter. (optional)
   * @param filterValue The group ID to keep the members of, used only when `filterBy` is `group`. It has to be a valid identifier -  a group name is not accepted. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return EmployeeFullArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public EmployeeFullArrayWrapper searchUsersByStatus(@javax.annotation.Nonnull EmployeeStatus status, @javax.annotation.Nullable String query, @javax.annotation.Nullable String filterBy, @javax.annotation.Nullable String filterValue, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'status' is set
    if (status == null) {
      throw new ApiException(400, "Missing the required parameter 'status' when calling searchUsersByStatus");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/people/status/{status}/search"
      .replaceAll("\\{" + "status" + "\\}", apiClient.escapeString(apiClient.parameterToString(status)));

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("query", query));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterBy", filterBy));
    localVarQueryParams.addAll(apiClient.parameterToPair("filterValue", filterValue));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<EmployeeFullArrayWrapper> localVarReturnType = new TypeReference<EmployeeFullArrayWrapper>() {};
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
