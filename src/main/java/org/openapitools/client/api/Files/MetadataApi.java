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

package org.openapitools.client.api.Files;

import com.fasterxml.jackson.core.type.TypeReference;

import org.openapitools.client.ApiException;
import org.openapitools.client.ApiClient;
import org.openapitools.client.BaseApi;
import org.openapitools.client.Configuration;
import org.openapitools.client.Pair;

import org.openapitools.client.model.AssignMetadataTemplates;
import org.openapitools.client.model.CreateMetadataTemplateRequestDto;
import org.openapitools.client.model.CustomFieldValueArrayWrapper;
import org.openapitools.client.model.EntryMetadataWrapper;
import org.openapitools.client.model.ErrorApiResponse;
import org.openapitools.client.model.MetadataFieldRequest;
import org.openapitools.client.model.MetadataFieldWrapper;
import org.openapitools.client.model.MetadataOperationWrapper;
import org.openapitools.client.model.MetadataTemplateArrayWrapper;
import org.openapitools.client.model.MetadataTemplateWrapper;
import org.openapitools.client.model.SetCustomFields;
import org.openapitools.client.model.SetMetadataValues;
import org.openapitools.client.model.UpdateFolderMetadataTemplateRequest;
import org.openapitools.client.model.UpdateMetadataFieldRequest;
import org.openapitools.client.model.UpdateMetadataTemplate;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

public class MetadataApi extends BaseApi {

  public MetadataApi() {
    super(Configuration.getDefaultApiClient());
  }

  public MetadataApi(ApiClient apiClient) {
    super(apiClient);
  }


  /**
   * Assign templates to a file
   * Assigns metadata templates to a file. After this call, fill their fields with  `PUT api/2.0/files/metadata/file/{fileId}/values`. Requires editing access to the file. Other callers get 403. The  call changes data but writes no values. You can repeat it with the same body. The call skips templates that the  file already has, and an empty list changes nothing. If the file or any template does not exist, the call returns  404 and assigns nothing. The call returns 400 if the body has no `templateIds`. To remove a template, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}`.
   *
   * REST API Reference for assignFileTemplates Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-file-templates/
   *
   * @param fileId The file ID. (required)
   * @param assignMetadataTemplates The parameters for assigning templates. (required)
   * @throws ApiException if fails to make API call
   */
  public void assignFileTemplates(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull AssignMetadataTemplates assignMetadataTemplates) throws ApiException {
    this.assignFileTemplates(fileId, assignMetadataTemplates, Collections.emptyMap());
  }


  /**
   * Assign templates to a file
   * Assigns metadata templates to a file. After this call, fill their fields with  `PUT api/2.0/files/metadata/file/{fileId}/values`. Requires editing access to the file. Other callers get 403. The  call changes data but writes no values. You can repeat it with the same body. The call skips templates that the  file already has, and an empty list changes nothing. If the file or any template does not exist, the call returns  404 and assigns nothing. The call returns 400 if the body has no `templateIds`. To remove a template, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}`.
   *
   * REST API Reference for assignFileTemplates Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-file-templates/
   *
   * @param fileId The file ID. (required)
   * @param assignMetadataTemplates The parameters for assigning templates. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void assignFileTemplates(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull AssignMetadataTemplates assignMetadataTemplates, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = assignMetadataTemplates;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling assignFileTemplates");
    }
    
    // verify the required parameter 'assignMetadataTemplates' is set
    if (assignMetadataTemplates == null) {
      throw new ApiException(400, "Missing the required parameter 'assignMetadataTemplates' when calling assignFileTemplates");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/file/{fileId}/templates"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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
        null
    );
  }

  /**
   * Assign templates to a folder
   * Assigns metadata templates to a folder or a room. With `cascade` true, it also passes them down to the content.  Requires the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data but writes no values.  With `cascade` false, the assignment ends in the request. The response is then a completed operation without an  ID. With `cascade` true, the call also queues a pass over all folders and files below. The pass assigns the  templates and copies the values of the folder. The response is that pass with the `templateIds` it passes down.  Repeat `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. A failed  pass reports its `error` there. The `conflictResolveType` value `Skip` keeps an existing value below, and  `Overwrite` replaces it with the folder value. A folder below that cascades the same template keeps its own values for its  content. A template that already cascades keeps cascading. To turn a cascade off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. You can repeat the call. With `cascade`  true, each call queues a new pass. It runs after the earlier passes in the same room or section. If a pass with  the same templates and `conflictResolveType` has not started yet, the call returns it instead. An empty list  changes nothing. If the folder or any template does not exist, the call returns 404. The call returns 400 if the  body has no `templateIds`.
   *
   * REST API Reference for assignFolderTemplates Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-folder-templates/
   *
   * @param folderId The folder ID. (required)
   * @param assignMetadataTemplates The parameters for assigning templates. (required)
   * @return MetadataOperationWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataOperationWrapper assignFolderTemplates(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull AssignMetadataTemplates assignMetadataTemplates) throws ApiException {
    return this.assignFolderTemplates(folderId, assignMetadataTemplates, Collections.emptyMap());
  }


  /**
   * Assign templates to a folder
   * Assigns metadata templates to a folder or a room. With `cascade` true, it also passes them down to the content.  Requires the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data but writes no values.  With `cascade` false, the assignment ends in the request. The response is then a completed operation without an  ID. With `cascade` true, the call also queues a pass over all folders and files below. The pass assigns the  templates and copies the values of the folder. The response is that pass with the `templateIds` it passes down.  Repeat `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. A failed  pass reports its `error` there. The `conflictResolveType` value `Skip` keeps an existing value below, and  `Overwrite` replaces it with the folder value. A folder below that cascades the same template keeps its own values for its  content. A template that already cascades keeps cascading. To turn a cascade off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. You can repeat the call. With `cascade`  true, each call queues a new pass. It runs after the earlier passes in the same room or section. If a pass with  the same templates and `conflictResolveType` has not started yet, the call returns it instead. An empty list  changes nothing. If the folder or any template does not exist, the call returns 404. The call returns 400 if the  body has no `templateIds`.
   *
   * REST API Reference for assignFolderTemplates Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/assign-folder-templates/
   *
   * @param folderId The folder ID. (required)
   * @param assignMetadataTemplates The parameters for assigning templates. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataOperationWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataOperationWrapper assignFolderTemplates(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull AssignMetadataTemplates assignMetadataTemplates, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = assignMetadataTemplates;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling assignFolderTemplates");
    }
    
    // verify the required parameter 'assignMetadataTemplates' is set
    if (assignMetadataTemplates == null) {
      throw new ApiException(400, "Missing the required parameter 'assignMetadataTemplates' when calling assignFolderTemplates");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}/templates"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)));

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

    TypeReference<MetadataOperationWrapper> localVarReturnType = new TypeReference<MetadataOperationWrapper>() {};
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
   * Add a metadata field
   * Adds a field to a metadata template. Requires a DocSpace admin. Other callers get 403. The call changes data. A  repeated call returns 400, since the field name is then taken. A field without `order` goes after the last field  of the template. Entries with the template get the field without a value. The response is the created field with  the generated option IDs. If no template has this ID, the call returns 404. The call returns 400 if the name is  empty, over 255 characters, or taken in any case. It also returns 400 for an unknown type or wrong options. A  choice field needs at least one option, and its options must be unique. Other field types take no options.
   *
   * REST API Reference for createField Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-field/
   *
   * @param templateId The template ID. (required)
   * @param metadataFieldRequest The parameters of the field. (required)
   * @return MetadataFieldWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataFieldWrapper createField(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull MetadataFieldRequest metadataFieldRequest) throws ApiException {
    return this.createField(templateId, metadataFieldRequest, Collections.emptyMap());
  }


  /**
   * Add a metadata field
   * Adds a field to a metadata template. Requires a DocSpace admin. Other callers get 403. The call changes data. A  repeated call returns 400, since the field name is then taken. A field without `order` goes after the last field  of the template. Entries with the template get the field without a value. The response is the created field with  the generated option IDs. If no template has this ID, the call returns 404. The call returns 400 if the name is  empty, over 255 characters, or taken in any case. It also returns 400 for an unknown type or wrong options. A  choice field needs at least one option, and its options must be unique. Other field types take no options.
   *
   * REST API Reference for createField Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-field/
   *
   * @param templateId The template ID. (required)
   * @param metadataFieldRequest The parameters of the field. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataFieldWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataFieldWrapper createField(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull MetadataFieldRequest metadataFieldRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = metadataFieldRequest;
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling createField");
    }
    
    // verify the required parameter 'metadataFieldRequest' is set
    if (metadataFieldRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'metadataFieldRequest' when calling createField");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates/{templateId}/fields"
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

    TypeReference<MetadataFieldWrapper> localVarReturnType = new TypeReference<MetadataFieldWrapper>() {};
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
   * Create a metadata template
   * Creates a metadata template of the portal together with its fields. Requires a DocSpace admin. Other callers  get 403. The call changes data. A repeated call returns 400, since the name is then taken. A field without `order` goes  after the fields with one, in the order of the request. The response is the created template with the generated  option IDs. The values of `PUT api/2.0/files/metadata/file/{fileId}/values` refer to these IDs. To add fields  later, use `POST api/2.0/files/metadata/templates/{templateId}/fields`. The call compares names regardless of case.  It returns 400 if `fields` is empty, or the name is empty, `System`, or taken. It also returns 400 for a name  over 255 characters, repeated field names, an unknown field type, or wrong options. A choice field needs at least  one option, and its options must be unique. Other field types take no options. If any field is invalid, the call  creates nothing.
   *
   * REST API Reference for createTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-template/
   *
   * @param createMetadataTemplateRequestDto  (optional)
   * @return MetadataTemplateWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateWrapper createTemplate(@javax.annotation.Nullable CreateMetadataTemplateRequestDto createMetadataTemplateRequestDto) throws ApiException {
    return this.createTemplate(createMetadataTemplateRequestDto, Collections.emptyMap());
  }


  /**
   * Create a metadata template
   * Creates a metadata template of the portal together with its fields. Requires a DocSpace admin. Other callers  get 403. The call changes data. A repeated call returns 400, since the name is then taken. A field without `order` goes  after the fields with one, in the order of the request. The response is the created template with the generated  option IDs. The values of `PUT api/2.0/files/metadata/file/{fileId}/values` refer to these IDs. To add fields  later, use `POST api/2.0/files/metadata/templates/{templateId}/fields`. The call compares names regardless of case.  It returns 400 if `fields` is empty, or the name is empty, `System`, or taken. It also returns 400 for a name  over 255 characters, repeated field names, an unknown field type, or wrong options. A choice field needs at least  one option, and its options must be unique. Other field types take no options. If any field is invalid, the call  creates nothing.
   *
   * REST API Reference for createTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/create-template/
   *
   * @param createMetadataTemplateRequestDto  (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataTemplateWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateWrapper createTemplate(@javax.annotation.Nullable CreateMetadataTemplateRequestDto createMetadataTemplateRequestDto, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = createMetadataTemplateRequestDto;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates";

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

    TypeReference<MetadataTemplateWrapper> localVarReturnType = new TypeReference<MetadataTemplateWrapper>() {};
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
   * Delete a metadata field
   * Deletes a metadata field with its values on all files, folders, and rooms. Requires a DocSpace admin. Other callers  get 403. The deletion cannot be undone. The template and its other fields stay. A template always keeps at least  one field. If this is the last field, the call returns 400 and deletes nothing. To delete the whole template, use  `DELETE api/2.0/files/metadata/templates/{templateId}`. If the template has no field with this ID, the call  returns 404. So a repeated call also returns 404.
   *
   * REST API Reference for deleteField Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-field/
   *
   * @param templateId The template ID. (required)
   * @param fieldId The field ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteField(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull Integer fieldId) throws ApiException {
    this.deleteField(templateId, fieldId, Collections.emptyMap());
  }


  /**
   * Delete a metadata field
   * Deletes a metadata field with its values on all files, folders, and rooms. Requires a DocSpace admin. Other callers  get 403. The deletion cannot be undone. The template and its other fields stay. A template always keeps at least  one field. If this is the last field, the call returns 400 and deletes nothing. To delete the whole template, use  `DELETE api/2.0/files/metadata/templates/{templateId}`. If the template has no field with this ID, the call  returns 404. So a repeated call also returns 404.
   *
   * REST API Reference for deleteField Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-field/
   *
   * @param templateId The template ID. (required)
   * @param fieldId The field ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteField(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull Integer fieldId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling deleteField");
    }
    
    // verify the required parameter 'fieldId' is set
    if (fieldId == null) {
      throw new ApiException(400, "Missing the required parameter 'fieldId' when calling deleteField");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}"
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)))
      .replaceAll("\\{" + "fieldId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fieldId)));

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

  /**
   * Delete a metadata template
   * Deletes a metadata template with its fields, assignments, and the values of its fields on all files, folders,  and rooms. Requires a DocSpace admin. Other callers get 403. The deletion cannot be undone, and the call asks for  no confirmation. All entries lose the template immediately. The call returns 404 for an unknown ID, so a repeated  call also returns 404. To remove the template from one entry only, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` or  `DELETE api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.
   *
   * REST API Reference for deleteTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-template/
   *
   * @param templateId The template ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void deleteTemplate(@javax.annotation.Nonnull Integer templateId) throws ApiException {
    this.deleteTemplate(templateId, Collections.emptyMap());
  }


  /**
   * Delete a metadata template
   * Deletes a metadata template with its fields, assignments, and the values of its fields on all files, folders,  and rooms. Requires a DocSpace admin. Other callers get 403. The deletion cannot be undone, and the call asks for  no confirmation. All entries lose the template immediately. The call returns 404 for an unknown ID, so a repeated  call also returns 404. To remove the template from one entry only, use  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` or  `DELETE api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.
   *
   * REST API Reference for deleteTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/delete-template/
   *
   * @param templateId The template ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void deleteTemplate(@javax.annotation.Nonnull Integer templateId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling deleteTemplate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates/{templateId}"
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

  /**
   * Get cascade progress
   * Returns the running cascade pass of a folder, or the most recent one if none is running. A pass starts with  `PUT api/2.0/files/metadata/folder/{folderId}/templates` or  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. Requires read access to the folder. Other  callers get 403. The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. The  `templateIds` field names the templates of the pass. The `progress` field is the share of the subtree done. A  failed pass has an `error`. A completed pass without an error has written all its templates and values. If the  folder has no pass to report, the response is a completed operation with empty `templateIds`. If no folder or room  has this ID, the call returns 404.
   *
   * REST API Reference for getCascadeProgress Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-cascade-progress/
   *
   * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. (required)
   * @return MetadataOperationWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataOperationWrapper getCascadeProgress(@javax.annotation.Nonnull Integer folderId) throws ApiException {
    return this.getCascadeProgress(folderId, Collections.emptyMap());
  }


  /**
   * Get cascade progress
   * Returns the running cascade pass of a folder, or the most recent one if none is running. A pass starts with  `PUT api/2.0/files/metadata/folder/{folderId}/templates` or  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. Requires read access to the folder. Other  callers get 403. The call is read-only. This is the call to poll. Repeat it until `isCompleted` is true. The  `templateIds` field names the templates of the pass. The `progress` field is the share of the subtree done. A  failed pass has an `error`. A completed pass without an error has written all its templates and values. If the  folder has no pass to report, the response is a completed operation with empty `templateIds`. If no folder or room  has this ID, the call returns 404.
   *
   * REST API Reference for getCascadeProgress Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-cascade-progress/
   *
   * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataOperationWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataOperationWrapper getCascadeProgress(@javax.annotation.Nonnull Integer folderId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling getCascadeProgress");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}/templates/progress"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)));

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

    TypeReference<MetadataOperationWrapper> localVarReturnType = new TypeReference<MetadataOperationWrapper>() {};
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
   * Get file metadata
   * Returns the metadata templates of a file with their fields and values, and the custom text fields of the file. A  template can be assigned directly or inherited from a cascading folder above. The response does not tell these  apart. Requires read access to the file. Other callers get 403. An anonymous caller can use an external link to  the file or to a folder above it. Pass the link key in the `Request-Token` header or the `share` query parameter.  Without a session or a link key, the call returns 401. The call is read-only. A field without a value on the file  has no `value`. For a file, `cascade` is always false, and `conflictResolveType` is absent. The custom fields are  name and value pairs outside any template. A file without metadata returns empty lists. The `hasMetadataFields`  flag is true if a visible template has a field or the file has a custom field. After a write,  `PUT api/2.0/files/metadata/file/{fileId}/values` returns the same object. If no file has this ID, the call  returns 404.
   *
   * REST API Reference for getFileMetadata Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-metadata/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper getFileMetadata(@javax.annotation.Nonnull Integer fileId) throws ApiException {
    return this.getFileMetadata(fileId, Collections.emptyMap());
  }


  /**
   * Get file metadata
   * Returns the metadata templates of a file with their fields and values, and the custom text fields of the file. A  template can be assigned directly or inherited from a cascading folder above. The response does not tell these  apart. Requires read access to the file. Other callers get 403. An anonymous caller can use an external link to  the file or to a folder above it. Pass the link key in the `Request-Token` header or the `share` query parameter.  Without a session or a link key, the call returns 401. The call is read-only. A field without a value on the file  has no `value`. For a file, `cascade` is always false, and `conflictResolveType` is absent. The custom fields are  name and value pairs outside any template. A file without metadata returns empty lists. The `hasMetadataFields`  flag is true if a visible template has a field or the file has a custom field. After a write,  `PUT api/2.0/files/metadata/file/{fileId}/values` returns the same object. If no file has this ID, the call  returns 404.
   *
   * REST API Reference for getFileMetadata Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-file-metadata/
   *
   * @param fileId The file the operation addresses. Take the identifier from a listing such as `GET api/2.0/files/{folderId}`: a  file stored on the portal is numbered, while a file in a connected third-party account is named by an opaque  string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper getFileMetadata(@javax.annotation.Nonnull Integer fileId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling getFileMetadata");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/file/{fileId}"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<EntryMetadataWrapper> localVarReturnType = new TypeReference<EntryMetadataWrapper>() {};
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
   * Get folder metadata
   * Returns the metadata templates of a folder or a room with their fields and values, and its custom text fields. A  template can be assigned directly or inherited from a cascading folder above. Requires read access to the folder.  Other callers get 403. An anonymous caller can use an external link to the folder or to a folder above it. Pass  the link key in the `Request-Token` header or the `share` query parameter. Without a session or a link key, the  call returns 401. The call is read-only. A field without a value on the folder has no `value`. A template has  `cascade` true if this folder passes it down to its content. Then `conflictResolveType` gives the rule for  existing values. Otherwise, `conflictResolveType` is absent. The custom fields are name and value pairs outside any  template. A folder without metadata returns empty lists. The `hasMetadataFields` flag is true if a visible  template has a field or the folder has a custom field. To turn a cascade on or off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. If no folder or room has this ID, the call  returns 404.
   *
   * REST API Reference for getFolderMetadata Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-metadata/
   *
   * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. (required)
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper getFolderMetadata(@javax.annotation.Nonnull Integer folderId) throws ApiException {
    return this.getFolderMetadata(folderId, Collections.emptyMap());
  }


  /**
   * Get folder metadata
   * Returns the metadata templates of a folder or a room with their fields and values, and its custom text fields. A  template can be assigned directly or inherited from a cascading folder above. Requires read access to the folder.  Other callers get 403. An anonymous caller can use an external link to the folder or to a folder above it. Pass  the link key in the `Request-Token` header or the `share` query parameter. Without a session or a link key, the  call returns 401. The call is read-only. A field without a value on the folder has no `value`. A template has  `cascade` true if this folder passes it down to its content. Then `conflictResolveType` gives the rule for  existing values. Otherwise, `conflictResolveType` is absent. The custom fields are name and value pairs outside any  template. A folder without metadata returns empty lists. The `hasMetadataFields` flag is true if a visible  template has a field or the folder has a custom field. To turn a cascade on or off, use  `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`. If no folder or room has this ID, the call  returns 404.
   *
   * REST API Reference for getFolderMetadata Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-folder-metadata/
   *
   * @param folderId The folder the operation acts on. Take the identifier from a listing such as `GET api/2.0/files/@root` or  `GET api/2.0/files/{folderId}`: a folder stored in the portal is numbered, while a folder in a connected  third-party account is named by an opaque string. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper getFolderMetadata(@javax.annotation.Nonnull Integer folderId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling getFolderMetadata");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)));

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

    TypeReference<EntryMetadataWrapper> localVarReturnType = new TypeReference<EntryMetadataWrapper>() {};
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
   * Get a metadata template
   * Returns one metadata template with its fields and the options of its choice fields. The fields come in display  order. Any signed-in user can call it. The call is read-only. Use it to get the names and fields of the IDs  in `assignedMetadataTemplates` of a file or a folder. If no template has this ID, the call returns 404.
   *
   * REST API Reference for getTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-template/
   *
   * @param templateId The template ID. (required)
   * @return MetadataTemplateWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateWrapper getTemplate(@javax.annotation.Nonnull Integer templateId) throws ApiException {
    return this.getTemplate(templateId, Collections.emptyMap());
  }


  /**
   * Get a metadata template
   * Returns one metadata template with its fields and the options of its choice fields. The fields come in display  order. Any signed-in user can call it. The call is read-only. Use it to get the names and fields of the IDs  in `assignedMetadataTemplates` of a file or a folder. If no template has this ID, the call returns 404.
   *
   * REST API Reference for getTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-template/
   *
   * @param templateId The template ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataTemplateWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateWrapper getTemplate(@javax.annotation.Nonnull Integer templateId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling getTemplate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates/{templateId}"
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

    TypeReference<MetadataTemplateWrapper> localVarReturnType = new TypeReference<MetadataTemplateWrapper>() {};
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
   * Get metadata templates
   * Returns the metadata templates of the portal with their fields. A template is a set of fields that describes a file,  a folder, or a room. Any signed-in user can call it. The call is read-only. Every caller gets the same list. The  templates come in the order of their creation. Their fields come in display order, with the options of choice  fields. Without `visible`, the call returns both shown and hidden templates. The author and the last editor of a  template come as user objects. An empty list means the portal has no templates. The custom text fields of entries  are not templates, and the call does not return them. To read them, use `GET api/2.0/files/metadata/file/{fileId}`  or `GET api/2.0/files/metadata/folder/{folderId}`.
   *
   * REST API Reference for getTemplates Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-templates/
   *
   * @param visible Filters the templates by their visibility. (optional)
   * @return MetadataTemplateArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateArrayWrapper getTemplates(@javax.annotation.Nullable Boolean visible) throws ApiException {
    return this.getTemplates(visible, Collections.emptyMap());
  }


  /**
   * Get metadata templates
   * Returns the metadata templates of the portal with their fields. A template is a set of fields that describes a file,  a folder, or a room. Any signed-in user can call it. The call is read-only. Every caller gets the same list. The  templates come in the order of their creation. Their fields come in display order, with the options of choice  fields. Without `visible`, the call returns both shown and hidden templates. The author and the last editor of a  template come as user objects. An empty list means the portal has no templates. The custom text fields of entries  are not templates, and the call does not return them. To read them, use `GET api/2.0/files/metadata/file/{fileId}`  or `GET api/2.0/files/metadata/folder/{folderId}`.
   *
   * REST API Reference for getTemplates Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/get-templates/
   *
   * @param visible Filters the templates by their visibility. (optional)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataTemplateArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateArrayWrapper getTemplates(@javax.annotation.Nullable Boolean visible, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates";

    StringJoiner localVarQueryStringJoiner = new StringJoiner("&");
    String localVarQueryParameterBaseName;
    List<Pair> localVarQueryParams = new ArrayList<Pair>();
    List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
    Map<String, String> localVarHeaderParams = new HashMap<String, String>();
    Map<String, String> localVarCookieParams = new HashMap<String, String>();
    Map<String, Object> localVarFormParams = new HashMap<String, Object>();

    localVarQueryParams.addAll(apiClient.parameterToPair("visible", visible));
      
    
    localVarHeaderParams.putAll(additionalHeaders);

    
    
    final String[] localVarAccepts = {
      "application/json"
    };
    final String localVarAccept = apiClient.selectHeaderAccept(localVarAccepts);

    final String[] localVarContentTypes = {
      
    };
    final String localVarContentType = apiClient.selectHeaderContentType(localVarContentTypes);

    String[] localVarAuthNames = new String[] { "Basic", "OAuth2", "ApiKeyBearer", "asc_auth_key", "Bearer", "OpenId" };

    TypeReference<MetadataTemplateArrayWrapper> localVarReturnType = new TypeReference<MetadataTemplateArrayWrapper>() {};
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
   * Set file custom fields
   * Sets the custom text fields of a file. These are name and value pairs that need no template. Requires editing  access to the file. Other callers get 403. The call changes data, and you can repeat it with the same body. The  call matches names regardless of case. A listed name gets the value, and a null or empty value removes the field.  The call leaves the names that are not listed unchanged. A new name creates the field for the whole portal. When no  entry has a value for a name, the portal deletes that field. The text search and the `metadataFilters` of listings  find the values. The response is the custom fields of the file after the write. The call returns 400 for an empty  list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value over 8000. It  also returns 400 if the file would have more than 50 custom fields. If no file has this ID, the call returns 404.
   *
   * REST API Reference for setFileCustomFields Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-custom-fields/
   *
   * @param fileId The file ID. (required)
   * @param setCustomFields The custom fields to set. (required)
   * @return CustomFieldValueArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomFieldValueArrayWrapper setFileCustomFields(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull SetCustomFields setCustomFields) throws ApiException {
    return this.setFileCustomFields(fileId, setCustomFields, Collections.emptyMap());
  }


  /**
   * Set file custom fields
   * Sets the custom text fields of a file. These are name and value pairs that need no template. Requires editing  access to the file. Other callers get 403. The call changes data, and you can repeat it with the same body. The  call matches names regardless of case. A listed name gets the value, and a null or empty value removes the field.  The call leaves the names that are not listed unchanged. A new name creates the field for the whole portal. When no  entry has a value for a name, the portal deletes that field. The text search and the `metadataFilters` of listings  find the values. The response is the custom fields of the file after the write. The call returns 400 for an empty  list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value over 8000. It  also returns 400 if the file would have more than 50 custom fields. If no file has this ID, the call returns 404.
   *
   * REST API Reference for setFileCustomFields Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-custom-fields/
   *
   * @param fileId The file ID. (required)
   * @param setCustomFields The custom fields to set. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return CustomFieldValueArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomFieldValueArrayWrapper setFileCustomFields(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull SetCustomFields setCustomFields, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setCustomFields;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling setFileCustomFields");
    }
    
    // verify the required parameter 'setCustomFields' is set
    if (setCustomFields == null) {
      throw new ApiException(400, "Missing the required parameter 'setCustomFields' when calling setFileCustomFields");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/file/{fileId}/customfields"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<CustomFieldValueArrayWrapper> localVarReturnType = new TypeReference<CustomFieldValueArrayWrapper>() {};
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
   * Set file metadata values
   * Writes the values of metadata fields on a file. Requires editing access to the file. Other callers get 403. An  anonymous caller can use an external link that grants editing. Pass the link key in the `Request-Token` header or  the `share` query parameter. A link for viewing, commenting, reviewing, or form filling gets 403. Without a session  or a link key, the call returns 401. The call changes data, and you can repeat it with the same body. Each field  must belong to a template of the file, assigned with `PUT api/2.0/files/metadata/file/{fileId}/templates` or  inherited. Fill only the member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A  text value has at most 8000 characters. A single-choice field takes one option. An empty value clears the field.  The metadata filters of listings find the new values immediately. To set the custom text fields, use  `PUT api/2.0/files/metadata/file/{fileId}/customFields`. The response is the whole metadata of the file, as  `GET api/2.0/files/metadata/file/{fileId}` returns it. The call returns 400 if a value does not fit the field type  or limits. It also returns 400 for a field listed twice, a custom field, or a field of another template. If any  value is invalid, the call writes nothing. If the file or a field does not exist, the call returns 404.
   *
   * REST API Reference for setFileValues Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-values/
   *
   * @param fileId The file ID. (required)
   * @param setMetadataValues The parameters for setting values. (required)
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper setFileValues(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull SetMetadataValues setMetadataValues) throws ApiException {
    return this.setFileValues(fileId, setMetadataValues, Collections.emptyMap());
  }


  /**
   * Set file metadata values
   * Writes the values of metadata fields on a file. Requires editing access to the file. Other callers get 403. An  anonymous caller can use an external link that grants editing. Pass the link key in the `Request-Token` header or  the `share` query parameter. A link for viewing, commenting, reviewing, or form filling gets 403. Without a session  or a link key, the call returns 401. The call changes data, and you can repeat it with the same body. Each field  must belong to a template of the file, assigned with `PUT api/2.0/files/metadata/file/{fileId}/templates` or  inherited. Fill only the member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A  text value has at most 8000 characters. A single-choice field takes one option. An empty value clears the field.  The metadata filters of listings find the new values immediately. To set the custom text fields, use  `PUT api/2.0/files/metadata/file/{fileId}/customFields`. The response is the whole metadata of the file, as  `GET api/2.0/files/metadata/file/{fileId}` returns it. The call returns 400 if a value does not fit the field type  or limits. It also returns 400 for a field listed twice, a custom field, or a field of another template. If any  value is invalid, the call writes nothing. If the file or a field does not exist, the call returns 404.
   *
   * REST API Reference for setFileValues Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-file-values/
   *
   * @param fileId The file ID. (required)
   * @param setMetadataValues The parameters for setting values. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper setFileValues(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull SetMetadataValues setMetadataValues, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setMetadataValues;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling setFileValues");
    }
    
    // verify the required parameter 'setMetadataValues' is set
    if (setMetadataValues == null) {
      throw new ApiException(400, "Missing the required parameter 'setMetadataValues' when calling setFileValues");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/file/{fileId}/values"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)));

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

    TypeReference<EntryMetadataWrapper> localVarReturnType = new TypeReference<EntryMetadataWrapper>() {};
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
   * Set folder custom fields
   * Sets the custom text fields of a folder or a room. These are name and value pairs that need no template. Requires  the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data, and you can repeat it with the same  body. The call matches names regardless of case. A listed name gets the value, and a null or empty value removes  the field. The call leaves the names that are not listed unchanged. A new name creates the field for the whole  portal. When no entry has a value for a name, the portal deletes that field. The custom fields never cascade to the  content of the folder. The response is the custom fields of the folder after the write. The call returns 400 for  an empty list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value  over 8000. It also returns 400 if the folder would have more than 50 custom fields. If no folder or room has this ID,  the call returns 404.
   *
   * REST API Reference for setFolderCustomFields Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-custom-fields/
   *
   * @param folderId The folder ID. (required)
   * @param setCustomFields The custom fields to set. (required)
   * @return CustomFieldValueArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomFieldValueArrayWrapper setFolderCustomFields(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull SetCustomFields setCustomFields) throws ApiException {
    return this.setFolderCustomFields(folderId, setCustomFields, Collections.emptyMap());
  }


  /**
   * Set folder custom fields
   * Sets the custom text fields of a folder or a room. These are name and value pairs that need no template. Requires  the right to create content in the folder, or a room manager for a room itself. Other callers  get 403. The root folders of sections also return 403. The call changes data, and you can repeat it with the same  body. The call matches names regardless of case. A listed name gets the value, and a null or empty value removes  the field. The call leaves the names that are not listed unchanged. A new name creates the field for the whole  portal. When no entry has a value for a name, the portal deletes that field. The custom fields never cascade to the  content of the folder. The response is the custom fields of the folder after the write. The call returns 400 for  an empty list, or a blank or repeated name. It also returns 400 for a name over 255 characters or a value  over 8000. It also returns 400 if the folder would have more than 50 custom fields. If no folder or room has this ID,  the call returns 404.
   *
   * REST API Reference for setFolderCustomFields Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-custom-fields/
   *
   * @param folderId The folder ID. (required)
   * @param setCustomFields The custom fields to set. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return CustomFieldValueArrayWrapper
   * @throws ApiException if fails to make API call
   */
  public CustomFieldValueArrayWrapper setFolderCustomFields(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull SetCustomFields setCustomFields, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setCustomFields;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling setFolderCustomFields");
    }
    
    // verify the required parameter 'setCustomFields' is set
    if (setCustomFields == null) {
      throw new ApiException(400, "Missing the required parameter 'setCustomFields' when calling setFolderCustomFields");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}/customfields"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)));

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

    TypeReference<CustomFieldValueArrayWrapper> localVarReturnType = new TypeReference<CustomFieldValueArrayWrapper>() {};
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
   * Set folder metadata values
   * Writes the values of metadata fields on a folder or a room. Requires the right to create content in the folder,  or a room manager for a room itself. Other callers get 403. The root folders of sections also  return 403. The call changes data, and you can repeat it with the same body. Each field must belong to a template  of the folder, assigned with `PUT api/2.0/files/metadata/folder/{folderId}/templates` or inherited. Fill only the  member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A text value has at most  8000 characters. A single-choice field takes one option. An empty value clears the field. The call writes on the  folder only. To pass the new values down, run the cascade again with `Overwrite`. To set the custom text fields,  use `PUT api/2.0/files/metadata/folder/{folderId}/customFields`. The response is the whole metadata of the folder.  The call returns 400 if a value does not fit the field type or limits. It also returns 400 for a field listed  twice, a custom field, or a field of another template. If any value is invalid, the call writes nothing. If the  folder or a field does not exist, the call returns 404.
   *
   * REST API Reference for setFolderValues Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-values/
   *
   * @param folderId The folder ID. (required)
   * @param setMetadataValues The parameters for setting values. (required)
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper setFolderValues(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull SetMetadataValues setMetadataValues) throws ApiException {
    return this.setFolderValues(folderId, setMetadataValues, Collections.emptyMap());
  }


  /**
   * Set folder metadata values
   * Writes the values of metadata fields on a folder or a room. Requires the right to create content in the folder,  or a room manager for a room itself. Other callers get 403. The root folders of sections also  return 403. The call changes data, and you can repeat it with the same body. Each field must belong to a template  of the folder, assigned with `PUT api/2.0/files/metadata/folder/{folderId}/templates` or inherited. Fill only the  member for the field type: `stringValue`, `numberValue`, `dateValue`, or `optionIds`. A text value has at most  8000 characters. A single-choice field takes one option. An empty value clears the field. The call writes on the  folder only. To pass the new values down, run the cascade again with `Overwrite`. To set the custom text fields,  use `PUT api/2.0/files/metadata/folder/{folderId}/customFields`. The response is the whole metadata of the folder.  The call returns 400 if a value does not fit the field type or limits. It also returns 400 for a field listed  twice, a custom field, or a field of another template. If any value is invalid, the call writes nothing. If the  folder or a field does not exist, the call returns 404.
   *
   * REST API Reference for setFolderValues Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/set-folder-values/
   *
   * @param folderId The folder ID. (required)
   * @param setMetadataValues The parameters for setting values. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return EntryMetadataWrapper
   * @throws ApiException if fails to make API call
   */
  public EntryMetadataWrapper setFolderValues(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull SetMetadataValues setMetadataValues, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = setMetadataValues;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling setFolderValues");
    }
    
    // verify the required parameter 'setMetadataValues' is set
    if (setMetadataValues == null) {
      throw new ApiException(400, "Missing the required parameter 'setMetadataValues' when calling setFolderValues");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}/values"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)));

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

    TypeReference<EntryMetadataWrapper> localVarReturnType = new TypeReference<EntryMetadataWrapper>() {};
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
   * Unassign a template from a file
   * Removes a metadata template from a file, together with the values of its fields. Requires editing access to the  file. Other callers get 403. The deletion of the values cannot be undone. The template stays on the portal and on other  entries. The call also removes a template inherited from a cascading folder. A later cascade from that folder  assigns it again. A repeated call changes nothing. If the file or the template does not exist, the call  returns 404.
   *
   * REST API Reference for unassignFileTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-file-template/
   *
   * @param fileId The file ID. (required)
   * @param templateId The template ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void unassignFileTemplate(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull Integer templateId) throws ApiException {
    this.unassignFileTemplate(fileId, templateId, Collections.emptyMap());
  }


  /**
   * Unassign a template from a file
   * Removes a metadata template from a file, together with the values of its fields. Requires editing access to the  file. Other callers get 403. The deletion of the values cannot be undone. The template stays on the portal and on other  entries. The call also removes a template inherited from a cascading folder. A later cascade from that folder  assigns it again. A repeated call changes nothing. If the file or the template does not exist, the call  returns 404.
   *
   * REST API Reference for unassignFileTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-file-template/
   *
   * @param fileId The file ID. (required)
   * @param templateId The template ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void unassignFileTemplate(@javax.annotation.Nonnull Integer fileId, @javax.annotation.Nonnull Integer templateId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'fileId' is set
    if (fileId == null) {
      throw new ApiException(400, "Missing the required parameter 'fileId' when calling unassignFileTemplate");
    }
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling unassignFileTemplate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/file/{fileId}/templates/{templateId}"
      .replaceAll("\\{" + "fileId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fileId)))
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

  /**
   * Unassign a template from a folder
   * Removes a metadata template from a folder or a room, together with the values of its fields. Requires the right to  create content in the folder, or a room manager for a room itself. Other callers get 403. The root folders  of sections also return 403. The deletion of the values cannot be undone. If this folder cascaded the  template, the cascade stops here. A running pass also stops for this template. The folders and files below keep  the template and their values as direct assignments. To remove it from them, call this operation or  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` on each entry. To stop the cascade but keep  the template and values on the folder, use `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.  Set `cascade` to false there. A repeated call changes nothing. If the folder or the template does not exist, the  call returns 404.
   *
   * REST API Reference for unassignFolderTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-folder-template/
   *
   * @param folderId The folder ID. (required)
   * @param templateId The template ID. (required)
   * @throws ApiException if fails to make API call
   */
  public void unassignFolderTemplate(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull Integer templateId) throws ApiException {
    this.unassignFolderTemplate(folderId, templateId, Collections.emptyMap());
  }


  /**
   * Unassign a template from a folder
   * Removes a metadata template from a folder or a room, together with the values of its fields. Requires the right to  create content in the folder, or a room manager for a room itself. Other callers get 403. The root folders  of sections also return 403. The deletion of the values cannot be undone. If this folder cascaded the  template, the cascade stops here. A running pass also stops for this template. The folders and files below keep  the template and their values as direct assignments. To remove it from them, call this operation or  `DELETE api/2.0/files/metadata/file/{fileId}/templates/{templateId}` on each entry. To stop the cascade but keep  the template and values on the folder, use `PUT api/2.0/files/metadata/folder/{folderId}/templates/{templateId}`.  Set `cascade` to false there. A repeated call changes nothing. If the folder or the template does not exist, the  call returns 404.
   *
   * REST API Reference for unassignFolderTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/unassign-folder-template/
   *
   * @param folderId The folder ID. (required)
   * @param templateId The template ID. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @throws ApiException if fails to make API call
   */
  public void unassignFolderTemplate(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull Integer templateId, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = null;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling unassignFolderTemplate");
    }
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling unassignFolderTemplate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}/templates/{templateId}"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)))
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

  /**
   * Update a metadata field
   * Changes the name, the type, the options, or the display order of a metadata field. Requires a DocSpace admin.  Other callers get 403. The call changes data. A property left out keeps its value. The `options` list replaces  all options of the field. Send a new option without an ID. The response gives it a new ID. So a repeat replaces  the options of the first call with new options and new IDs. If an entry has selected one of them by then, the  repeat returns 400. To repeat safely, send the options with the IDs from the response. The values already written  stay as they are. The call returns 400 if another field of the template has the new name in any case. It also  returns 400 if you change the type of a field with values. It also returns 400 if you remove an option that an  entry has selected, or if the field is invalid. If the template has no field with this ID, the call returns 404.  A field of another template also returns 404.
   *
   * REST API Reference for updateField Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-field/
   *
   * @param templateId The template ID. (required)
   * @param fieldId The field ID. (required)
   * @param updateMetadataFieldRequest The parameters of the field update. (required)
   * @return MetadataFieldWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataFieldWrapper updateField(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull Integer fieldId, @javax.annotation.Nonnull UpdateMetadataFieldRequest updateMetadataFieldRequest) throws ApiException {
    return this.updateField(templateId, fieldId, updateMetadataFieldRequest, Collections.emptyMap());
  }


  /**
   * Update a metadata field
   * Changes the name, the type, the options, or the display order of a metadata field. Requires a DocSpace admin.  Other callers get 403. The call changes data. A property left out keeps its value. The `options` list replaces  all options of the field. Send a new option without an ID. The response gives it a new ID. So a repeat replaces  the options of the first call with new options and new IDs. If an entry has selected one of them by then, the  repeat returns 400. To repeat safely, send the options with the IDs from the response. The values already written  stay as they are. The call returns 400 if another field of the template has the new name in any case. It also  returns 400 if you change the type of a field with values. It also returns 400 if you remove an option that an  entry has selected, or if the field is invalid. If the template has no field with this ID, the call returns 404.  A field of another template also returns 404.
   *
   * REST API Reference for updateField Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-field/
   *
   * @param templateId The template ID. (required)
   * @param fieldId The field ID. (required)
   * @param updateMetadataFieldRequest The parameters of the field update. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataFieldWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataFieldWrapper updateField(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull Integer fieldId, @javax.annotation.Nonnull UpdateMetadataFieldRequest updateMetadataFieldRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMetadataFieldRequest;
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling updateField");
    }
    
    // verify the required parameter 'fieldId' is set
    if (fieldId == null) {
      throw new ApiException(400, "Missing the required parameter 'fieldId' when calling updateField");
    }
    
    // verify the required parameter 'updateMetadataFieldRequest' is set
    if (updateMetadataFieldRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'updateMetadataFieldRequest' when calling updateField");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}"
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)))
      .replaceAll("\\{" + "fieldId" + "\\}", apiClient.escapeString(apiClient.parameterToString(fieldId)));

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

    TypeReference<MetadataFieldWrapper> localVarReturnType = new TypeReference<MetadataFieldWrapper>() {};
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
   * Update a template assignment on a folder
   * Turns the cascade of a metadata template on a folder or a room on or off. The template stays on the folder. First,  assign the template with `PUT api/2.0/files/metadata/folder/{folderId}/templates`, or inherit it from a folder  above. Requires the right to create content in the folder, or a room manager for a room itself. Other  callers get 403. The root folders of sections also return 403. The call changes data. With `cascade` true, the  template cascades with the given `conflictResolveType`. An inherited assignment becomes the folder's own. The call  queues a pass, even if the cascade was already on. The response is that pass. Repeat  `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. With `cascade`  false or left out, the call turns the cascade off. The folder then keeps the template and its values. The entries  below keep them as their own assignments. New entries no longer inherit the template from this folder. A running  pass stops at its next batch. The response is then a completed operation without an ID, and the call ignores  `conflictResolveType`. You can repeat the call. With `cascade` true, each call queues a new pass. It runs after  the earlier passes in the same room or section. If a pass of this template with the same `conflictResolveType`  has not started yet, the call returns it instead. The call returns 404 if the folder or template does not exist,  or the template is not on the folder. If the body cannot be read, the call returns 400.
   *
   * REST API Reference for updateFolderTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-folder-template/
   *
   * @param folderId The folder ID. (required)
   * @param templateId The ID of a template the folder already carries. (required)
   * @param updateFolderMetadataTemplateRequest The new state of the assignment. (required)
   * @return MetadataOperationWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataOperationWrapper updateFolderTemplate(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull UpdateFolderMetadataTemplateRequest updateFolderMetadataTemplateRequest) throws ApiException {
    return this.updateFolderTemplate(folderId, templateId, updateFolderMetadataTemplateRequest, Collections.emptyMap());
  }


  /**
   * Update a template assignment on a folder
   * Turns the cascade of a metadata template on a folder or a room on or off. The template stays on the folder. First,  assign the template with `PUT api/2.0/files/metadata/folder/{folderId}/templates`, or inherit it from a folder  above. Requires the right to create content in the folder, or a room manager for a room itself. Other  callers get 403. The root folders of sections also return 403. The call changes data. With `cascade` true, the  template cascades with the given `conflictResolveType`. An inherited assignment becomes the folder's own. The call  queues a pass, even if the cascade was already on. The response is that pass. Repeat  `GET api/2.0/files/metadata/folder/{folderId}/templates/progress` until `isCompleted` is true. With `cascade`  false or left out, the call turns the cascade off. The folder then keeps the template and its values. The entries  below keep them as their own assignments. New entries no longer inherit the template from this folder. A running  pass stops at its next batch. The response is then a completed operation without an ID, and the call ignores  `conflictResolveType`. You can repeat the call. With `cascade` true, each call queues a new pass. It runs after  the earlier passes in the same room or section. If a pass of this template with the same `conflictResolveType`  has not started yet, the call returns it instead. The call returns 404 if the folder or template does not exist,  or the template is not on the folder. If the body cannot be read, the call returns 400.
   *
   * REST API Reference for updateFolderTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-folder-template/
   *
   * @param folderId The folder ID. (required)
   * @param templateId The ID of a template the folder already carries. (required)
   * @param updateFolderMetadataTemplateRequest The new state of the assignment. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataOperationWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataOperationWrapper updateFolderTemplate(@javax.annotation.Nonnull Integer folderId, @javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull UpdateFolderMetadataTemplateRequest updateFolderMetadataTemplateRequest, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateFolderMetadataTemplateRequest;
    
    // verify the required parameter 'folderId' is set
    if (folderId == null) {
      throw new ApiException(400, "Missing the required parameter 'folderId' when calling updateFolderTemplate");
    }
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling updateFolderTemplate");
    }
    
    // verify the required parameter 'updateFolderMetadataTemplateRequest' is set
    if (updateFolderMetadataTemplateRequest == null) {
      throw new ApiException(400, "Missing the required parameter 'updateFolderMetadataTemplateRequest' when calling updateFolderTemplate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/folder/{folderId}/templates/{templateId}"
      .replaceAll("\\{" + "folderId" + "\\}", apiClient.escapeString(apiClient.parameterToString(folderId)))
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

    TypeReference<MetadataOperationWrapper> localVarReturnType = new TypeReference<MetadataOperationWrapper>() {};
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
   * Update a metadata template
   * Renames a metadata template or changes whether it is shown in the pickers. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it with the same body. A property left out keeps its  value. This call does not change the fields. To change a field, use  `PUT api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}`. With `visible` false, the template keeps its  assignments and values. Its fields leave the pickers, the filling, and the default text search. An entry with the  template then has `hasMetadataFields` false if no other visible template or custom field gives it fields. With  `visible` true, the call reverses this. The response is the whole template with its fields. If no template has  this ID, the call returns 404. The call returns 400 if another template has the new name in any case. It also  returns 400 for a name over 255 characters.
   *
   * REST API Reference for updateTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-template/
   *
   * @param templateId The template ID. (required)
   * @param updateMetadataTemplate The parameters for updating the template. (required)
   * @return MetadataTemplateWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateWrapper updateTemplate(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull UpdateMetadataTemplate updateMetadataTemplate) throws ApiException {
    return this.updateTemplate(templateId, updateMetadataTemplate, Collections.emptyMap());
  }


  /**
   * Update a metadata template
   * Renames a metadata template or changes whether it is shown in the pickers. Requires a DocSpace admin. Other  callers get 403. The call changes data, and you can repeat it with the same body. A property left out keeps its  value. This call does not change the fields. To change a field, use  `PUT api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}`. With `visible` false, the template keeps its  assignments and values. Its fields leave the pickers, the filling, and the default text search. An entry with the  template then has `hasMetadataFields` false if no other visible template or custom field gives it fields. With  `visible` true, the call reverses this. The response is the whole template with its fields. If no template has  this ID, the call returns 404. The call returns 400 if another template has the new name in any case. It also  returns 400 for a name over 255 characters.
   *
   * REST API Reference for updateTemplate Operation
   * @see https://api.onlyoffice.com/docspace/api-backend/usage-api/update-template/
   *
   * @param templateId The template ID. (required)
   * @param updateMetadataTemplate The parameters for updating the template. (required)
   * @param additionalHeaders additionalHeaders for this call
   * @return MetadataTemplateWrapper
   * @throws ApiException if fails to make API call
   */
  public MetadataTemplateWrapper updateTemplate(@javax.annotation.Nonnull Integer templateId, @javax.annotation.Nonnull UpdateMetadataTemplate updateMetadataTemplate, Map<String, String> additionalHeaders) throws ApiException {
    Object localVarPostBody = updateMetadataTemplate;
    
    // verify the required parameter 'templateId' is set
    if (templateId == null) {
      throw new ApiException(400, "Missing the required parameter 'templateId' when calling updateTemplate");
    }
    
    // verify the required parameter 'updateMetadataTemplate' is set
    if (updateMetadataTemplate == null) {
      throw new ApiException(400, "Missing the required parameter 'updateMetadataTemplate' when calling updateTemplate");
    }
    
    // create path and map variables
    String localVarPath = "/api/2.0/files/metadata/templates/{templateId}"
      .replaceAll("\\{" + "templateId" + "\\}", apiClient.escapeString(apiClient.parameterToString(templateId)));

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

    TypeReference<MetadataTemplateWrapper> localVarReturnType = new TypeReference<MetadataTemplateWrapper>() {};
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
