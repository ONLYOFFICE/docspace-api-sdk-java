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

package org.openapitools.client.api.Migration;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.FinishDto;
import org.openapitools.client.model.MigrationApiInfo;
import org.openapitools.client.model.MigrationStatusWrapper;
import org.openapitools.client.model.StringArrayWrapper;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class MigrationApi extends BaseApi {

  public MigrationApi() {
    super(Configuration.getDefaultApiClient());
  }

  public MigrationApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Cancel migration
   * Stops the parse job of the portal and deletes the uploaded backup. Use it after a wrong archive or a wrong  migrator name. Requires a DocSpace admin. Other callers get 403. The call only queues the request and returns  an empty body. Soon after, `GET api/2.0/migration/status` no longer shows the parse. You cannot restore the  deleted backup. Before a new parse, upload it to `migrationFileUpload.ashx` again. You can repeat the call. With  no parse job, it still returns 200 and deletes the upload folder. The call does not stop an import. It still  deletes the backup that the import reads. To delete a finished import, use `POST api/2.0/migration/clear`.
   *
   * REST API Reference for cancelMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/cancel-migration/
   *
   * @throws ApiException if fails to make API call
   */
  public void cancelMigration() throws ApiException {
    this.cancelMigration(Collections.emptyMap());
  }


  /**
   * Cancel migration
   * Stops the parse job of the portal and deletes the uploaded backup. Use it after a wrong archive or a wrong  migrator name. Requires a DocSpace admin. Other callers get 403. The call only queues the request and returns  an empty body. Soon after, `GET api/2.0/migration/status` no longer shows the parse. You cannot restore the  deleted backup. Before a new parse, upload it to `migrationFileUpload.ashx` again. You can repeat the call. With  no parse job, it still returns 200 and deletes the upload folder. The call does not stop an import. It still  deletes the backup that the import reads. To delete a finished import, use `POST api/2.0/migration/clear`.
   *
   * REST API Reference for cancelMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/cancel-migration/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void cancelMigration(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/cancel";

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
        null
    );
  }

  /**
   * Clear migration
   * Deletes the finished import job of the portal and the backup uploaded for it. Call it after  `GET api/2.0/migration/status` reports `isCompleted` for a job whose `parseResult.operation` is `migration`.  Requires a DocSpace admin. Other callers get 403. The users, groups, and files already imported stay on the  portal. The call only queues the request and returns an empty body. You can repeat it. With nothing to clear,  it still returns 200. After it runs, `GET api/2.0/migration/status` returns an empty result. Also,  `GET api/2.0/migration/logs` returns 404, so download the log first. The call does not stop a running parse or  import. It still deletes the backup they read. To stop a parse, use `POST api/2.0/migration/cancel`. You do  not need this call after `POST api/2.0/migration/finish`, which does the same clean-up.
   *
   * REST API Reference for clearMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/clear-migration/
   *
   * @throws ApiException if fails to make API call
   */
  public void clearMigration() throws ApiException {
    this.clearMigration(Collections.emptyMap());
  }


  /**
   * Clear migration
   * Deletes the finished import job of the portal and the backup uploaded for it. Call it after  `GET api/2.0/migration/status` reports `isCompleted` for a job whose `parseResult.operation` is `migration`.  Requires a DocSpace admin. Other callers get 403. The users, groups, and files already imported stay on the  portal. The call only queues the request and returns an empty body. You can repeat it. With nothing to clear,  it still returns 200. After it runs, `GET api/2.0/migration/status` returns an empty result. Also,  `GET api/2.0/migration/logs` returns 404, so download the log first. The call does not stop a running parse or  import. It still deletes the backup they read. To stop a parse, use `POST api/2.0/migration/cancel`. You do  not need this call after `POST api/2.0/migration/finish`, which does the same clean-up.
   *
   * REST API Reference for clearMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/clear-migration/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void clearMigration(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/clear";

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
        null
    );
  }

  /**
   * Finish migration
   * Closes a finished import and can email the imported users their activation links. Call it after  `GET api/2.0/migration/status` reports `isCompleted` for the import. Requires a DocSpace admin. Other callers  get 403. If `isSendWelcomeEmail` is true, the call emails each imported user who is not active yet. With  `false`, it sends nothing, and you can invite these users later. Then it queues the same clean-up as  `POST api/2.0/migration/clear`. The clean-up deletes the job and the uploaded backup, and the imported data  stays. The call returns an empty body. After it, `GET api/2.0/migration/status` returns an empty result. Also,  `GET api/2.0/migration/logs` returns 404, so download the log first. You can repeat the call with `false`.  With `true`, do not repeat it. A repeat before the clean-up ends can send the emails again, and after it the  call returns 404. With `true`, the call also returns 404 if there is no job or the job ended before it imported  users. With `true`, it returns 409 while the job still runs and has not imported users yet. It returns 400 if  the body has no `isSendWelcomeEmail`.
   *
   * REST API Reference for finishMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/finish-migration/
   *
   * @param finishDto  (optional)
   * @throws ApiException if fails to make API call
   */
  public void finishMigration(@javax.annotation.Nullable FinishDto finishDto) throws ApiException {
    this.finishMigration(finishDto, Collections.emptyMap());
  }


  /**
   * Finish migration
   * Closes a finished import and can email the imported users their activation links. Call it after  `GET api/2.0/migration/status` reports `isCompleted` for the import. Requires a DocSpace admin. Other callers  get 403. If `isSendWelcomeEmail` is true, the call emails each imported user who is not active yet. With  `false`, it sends nothing, and you can invite these users later. Then it queues the same clean-up as  `POST api/2.0/migration/clear`. The clean-up deletes the job and the uploaded backup, and the imported data  stays. The call returns an empty body. After it, `GET api/2.0/migration/status` returns an empty result. Also,  `GET api/2.0/migration/logs` returns 404, so download the log first. You can repeat the call with `false`.  With `true`, do not repeat it. A repeat before the clean-up ends can send the emails again, and after it the  call returns 404. With `true`, the call also returns 404 if there is no job or the job ended before it imported  users. With `true`, it returns 409 while the job still runs and has not imported users yet. It returns 400 if  the body has no `isSendWelcomeEmail`.
   *
   * REST API Reference for finishMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/finish-migration/
   *
   * @param finishDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void finishMigration(@javax.annotation.Nullable FinishDto finishDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = finishDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/finish";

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

    apiClient.invokeAPI(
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
        null
    );
  }

  /**
   * Get migration logs
   * Returns the log of the parse or import job of the portal as a file. The log has a timestamped line for each  step, including why the job skipped a user or file. Requires a DocSpace admin. Other callers get 403. The  call is read-only. The body is not JSON. It is `text/plain; charset=UTF-8`, sent as the attachment  `migration.log`. Each job has its own log, and the call returns the log of the job that  `GET api/2.0/migration/status` shows. The portal saves the log only when the job ends. So wait until  `isCompleted` is true, since the call fails while the job runs. If the portal has no job, the call  returns 404. This happens after `POST api/2.0/migration/clear` or `POST api/2.0/migration/finish`.
   *
   * REST API Reference for getMigrationLogs Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-migration-logs/
   *
   * @throws ApiException if fails to make API call
   */
  public void getMigrationLogs() throws ApiException {
    this.getMigrationLogs(Collections.emptyMap());
  }


  /**
   * Get migration logs
   * Returns the log of the parse or import job of the portal as a file. The log has a timestamped line for each  step, including why the job skipped a user or file. Requires a DocSpace admin. Other callers get 403. The  call is read-only. The body is not JSON. It is `text/plain; charset=UTF-8`, sent as the attachment  `migration.log`. Each job has its own log, and the call returns the log of the job that  `GET api/2.0/migration/status` shows. The portal saves the log only when the job ends. So wait until  `isCompleted` is true, since the call fails while the job runs. If the portal has no job, the call  returns 404. This happens after `POST api/2.0/migration/clear` or `POST api/2.0/migration/finish`.
   *
   * REST API Reference for getMigrationLogs Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-migration-logs/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void getMigrationLogs(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/logs";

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
        null
    );
  }

  /**
   * Get migration status
   * Returns the progress and the result of the parse or import job of the portal. The other operations of this  group only queue work, so their outcome appears here. Requires a DocSpace admin. Other callers get 403. The  call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. A failed job also sets  `isCompleted` to true, so then check `error`. If the portal has no job, the call returns 200 with an empty  result. This happens before the first parse and after `POST api/2.0/migration/finish`. To read each step of  the job, use `GET api/2.0/migration/logs`.
   *
   * REST API Reference for getMigrationStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-migration-status/
   *
   * @return MigrationStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public MigrationStatusWrapper getMigrationStatus() throws ApiException {
    return this.getMigrationStatus(Collections.emptyMap());
  }


  /**
   * Get migration status
   * Returns the progress and the result of the parse or import job of the portal. The other operations of this  group only queue work, so their outcome appears here. Requires a DocSpace admin. Other callers get 403. The  call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. A failed job also sets  `isCompleted` to true, so then check `error`. If the portal has no job, the call returns 200 with an empty  result. This happens before the first parse and after `POST api/2.0/migration/finish`. To read each step of  the job, use `GET api/2.0/migration/logs`.
   *
   * REST API Reference for getMigrationStatus Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-migration-status/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return MigrationStatusWrapper
   * @throws ApiException if fails to make API call
   */
  public MigrationStatusWrapper getMigrationStatus(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/status";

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

    TypeReference<MigrationStatusWrapper> localVarReturnType = new TypeReference<MigrationStatusWrapper>() {};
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
   * Get available migrators
   * Returns the names of the source products this installation can import a portal from. Pass a name as  `migratorName` to `POST api/2.0/migration/init/{migratorName}`, which ignores case. Requires a DocSpace admin.  Other callers get 403. The call is read-only. The names are not localized, for example `GoogleWorkspace` or  `Nextcloud`. The list keeps the order in which the installation registers its migrators. It depends on the  installation, not on the portal. The parse call does not reject a name outside this list. Instead, its job  ends with an error in `GET api/2.0/migration/status`.
   *
   * REST API Reference for listMigrations Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/list-migrations/
   *
   * @return StringArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public StringArrayWrapper listMigrations() throws ApiException {
    return this.listMigrations(Collections.emptyMap());
  }


  /**
   * Get available migrators
   * Returns the names of the source products this installation can import a portal from. Pass a name as  `migratorName` to `POST api/2.0/migration/init/{migratorName}`, which ignores case. Requires a DocSpace admin.  Other callers get 403. The call is read-only. The names are not localized, for example `GoogleWorkspace` or  `Nextcloud`. The list keeps the order in which the installation registers its migrators. It depends on the  installation, not on the portal. The parse call does not reject a name outside this list. Instead, its job  ends with an error in `GET api/2.0/migration/status`.
   *
   * REST API Reference for listMigrations Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/list-migrations/
   *
   * @param additionalHeaders additionalHeaders for this call
   * @return StringArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public StringArrayWrapper listMigrations(Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/list";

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

    TypeReference<StringArrayWrapper> localVarReturnType = new TypeReference<StringArrayWrapper>() {};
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
   * Start migration
   * Starts the import of the users, groups, and files selected in the body from the parsed backup. First, call  `POST api/2.0/migration/init/{migratorName}` and wait until `isCompleted` is true. Then send `parseResult`  from `GET api/2.0/migration/status` back here. Mark the users and groups to import with `shouldImport`, and  the content with the `import` flags. Requires a DocSpace admin. Other callers get 403. Only the portal owner  can import a user as `DocSpaceAdmin` who is not a DocSpace admin of this portal yet. If another admin tries  this, the call returns 403 and imports nothing. The call only queues the job and returns an empty body  immediately. Repeat `GET api/2.0/migration/status` until `isCompleted` is true. There, `successedUsers`,  `failedUsers`, and `error` show the result. The log in `GET api/2.0/migration/logs` has a line for each step.  The import changes the portal and cannot be undone. Do not repeat the call. While the job runs, a repeated  call does nothing. After the job ends, the portal deletes the backup. A repeated call then starts a job that  fails and replaces the result and the log of the import. So read them first, and upload and parse the backup  before a new import. The call returns 400 for a missing or unreadable body, an unknown `userType`, or an empty  or invalid `email`. When the import ends, close it with `POST api/2.0/migration/finish`. That call can also  email the imported users their activation links.  Raises the `room.created` webhook for every room the queued import creates, but no webhooks for imported users, groups, and files. Raises the `folder.created` webhook for every folder the queued import creates, including one per imported user for their files. Raises the `room.updated` webhook for every room the queued import moves to its owner, a room admin or DocSpace admin.
   *
   * REST API Reference for startMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-migration/
   *
   * @param migrationApiInfo  (optional)
   * @throws ApiException if fails to make API call
   */
  public void startMigration(@javax.annotation.Nullable MigrationApiInfo migrationApiInfo) throws ApiException {
    this.startMigration(migrationApiInfo, Collections.emptyMap());
  }


  /**
   * Start migration
   * Starts the import of the users, groups, and files selected in the body from the parsed backup. First, call  `POST api/2.0/migration/init/{migratorName}` and wait until `isCompleted` is true. Then send `parseResult`  from `GET api/2.0/migration/status` back here. Mark the users and groups to import with `shouldImport`, and  the content with the `import` flags. Requires a DocSpace admin. Other callers get 403. Only the portal owner  can import a user as `DocSpaceAdmin` who is not a DocSpace admin of this portal yet. If another admin tries  this, the call returns 403 and imports nothing. The call only queues the job and returns an empty body  immediately. Repeat `GET api/2.0/migration/status` until `isCompleted` is true. There, `successedUsers`,  `failedUsers`, and `error` show the result. The log in `GET api/2.0/migration/logs` has a line for each step.  The import changes the portal and cannot be undone. Do not repeat the call. While the job runs, a repeated  call does nothing. After the job ends, the portal deletes the backup. A repeated call then starts a job that  fails and replaces the result and the log of the import. So read them first, and upload and parse the backup  before a new import. The call returns 400 for a missing or unreadable body, an unknown `userType`, or an empty  or invalid `email`. When the import ends, close it with `POST api/2.0/migration/finish`. That call can also  email the imported users their activation links.  Raises the `room.created` webhook for every room the queued import creates, but no webhooks for imported users, groups, and files. Raises the `folder.created` webhook for every folder the queued import creates, including one per imported user for their files. Raises the `room.updated` webhook for every room the queued import moves to its owner, a room admin or DocSpace admin.
   *
   * REST API Reference for startMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/start-migration/
   *
   * @param migrationApiInfo  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void startMigration(@javax.annotation.Nullable MigrationApiInfo migrationApiInfo, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = migrationApiInfo;
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/migrate";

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

    apiClient.invokeAPI(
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
        null
    );
  }

  /**
   * Parse migration archive
   * Starts a job that reads the uploaded backup of the portal with the migrator named in the path. The job lists  the users, the groups, and the archives it cannot open. Users without an email and users that already exist  come in lists of their own. First, call `migrationFileUpload.ashx` with `Init=true`. This opens a new upload  folder and deletes the previous one. Then post each part of the archive to it with `Name` set to the file  name. Take `migratorName` from `GET api/2.0/migration/list`. Requires a DocSpace admin. Other callers get 403.  The call only queues the job and returns an empty body immediately. Repeat `GET api/2.0/migration/status`  until `isCompleted` is true. Then read the result from `parseResult` and any failure from `error`. The job  changes nothing on the portal. To import, edit `parseResult` and send it to `POST api/2.0/migration/migrate`.  A portal runs one job at a time. While a parse or an import runs, the call does nothing and reports nothing.  After the job ends, a repeated call starts a new parse. A failed parse deletes the backup, so upload it again  first. If the backup is larger than the storage quota of the portal, the job ends with an error.
   *
   * REST API Reference for uploadAndInitializeMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-and-initialize-migration/
   *
   * @param migratorName The migrator that knows the format of the uploaded backup. It has to be one of the names  `GET api/2.0/migration/list` reports for this installation, spelled exactly as listed. (required)
   * @throws ApiException if fails to make API call
   */
  public void uploadAndInitializeMigration(@javax.annotation.Nonnull String migratorName) throws ApiException {
    this.uploadAndInitializeMigration(migratorName, Collections.emptyMap());
  }


  /**
   * Parse migration archive
   * Starts a job that reads the uploaded backup of the portal with the migrator named in the path. The job lists  the users, the groups, and the archives it cannot open. Users without an email and users that already exist  come in lists of their own. First, call `migrationFileUpload.ashx` with `Init=true`. This opens a new upload  folder and deletes the previous one. Then post each part of the archive to it with `Name` set to the file  name. Take `migratorName` from `GET api/2.0/migration/list`. Requires a DocSpace admin. Other callers get 403.  The call only queues the job and returns an empty body immediately. Repeat `GET api/2.0/migration/status`  until `isCompleted` is true. Then read the result from `parseResult` and any failure from `error`. The job  changes nothing on the portal. To import, edit `parseResult` and send it to `POST api/2.0/migration/migrate`.  A portal runs one job at a time. While a parse or an import runs, the call does nothing and reports nothing.  After the job ends, a repeated call starts a new parse. A failed parse deletes the backup, so upload it again  first. If the backup is larger than the storage quota of the portal, the job ends with an error.
   *
   * REST API Reference for uploadAndInitializeMigration Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/upload-and-initialize-migration/
   *
   * @param migratorName The migrator that knows the format of the uploaded backup. It has to be one of the names  `GET api/2.0/migration/list` reports for this installation, spelled exactly as listed. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void uploadAndInitializeMigration(@javax.annotation.Nonnull String migratorName, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'migratorName' is set
    if (migratorName == null) {
      throw new ApiException(400, "Missing the required parameter 'migratorName' when calling uploadAndInitializeMigration");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/migration/init/{migratorName}"
      .replaceAll("\\{" + "migratorName" + "\\}", apiClient.escapeString(apiClient.parameterToString(migratorName)));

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
