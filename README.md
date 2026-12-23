# docspace-api-sdk

The ONLYOFFICE DocSpace SDK for Java is a library that provides tools for integrating and managing DocSpace features within your applications. It simplifies interaction with the DocSpace API by offering ready-to-use methods and models.

For more information, please visit [https://helpdesk.onlyoffice.com/hc/en-us](https://helpdesk.onlyoffice.com/hc/en-us)

## Requirements

Building the API client library requires:

1. Java 1.8+
2. Maven/Gradle

## Getting Started

Please follow the [installation](#installation) instruction and execute the following Java code:

```java

import org.openapitools.client.*;
import org.openapitools.client.auth.*;
import org.openapitools.client.model.*;
import org.openapitools.client.api.AiAiApi;

public class AiAiApiExample {

    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("http://localhost:8092");
        
        // Configure API key authorization: cookieAuth
        ApiKeyAuth cookieAuth = (ApiKeyAuth) defaultClient.getAuthentication("cookieAuth");
        cookieAuth.setApiKey("YOUR API KEY");
        // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
        //cookieAuth.setApiKeyPrefix("Token");

        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        AiAiApi apiInstance = new AiAiApi(defaultClient);
        AiApproveToolCallRequest aiApproveToolCallRequest = new AiApproveToolCallRequest(); // AiApproveToolCallRequest | 
        try {
            AiSendWithStream200Response result = apiInstance.aiApproveToolCall(aiApproveToolCallRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AiAiApi#aiApproveToolCall");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}

```
## Documentation for Authorization


Authentication schemes defined for the API:
<a id="cookieAuth"></a>
### cookieAuth


- **Type**: API key
- **API key parameter name**: asc_auth_key
- **Location**: 
<a id="bearerAuth"></a>
### bearerAuth


- **Type**: HTTP Bearer Token authentication
<a id="asc_auth_key"></a>
### asc_auth_key


- **Type**: API key
- **API key parameter name**: asc_auth_key
- **Location**: 
<a id="Basic"></a>
### Basic


- **Type**: HTTP basic authentication
<a id="Bearer"></a>
### Bearer


- **Type**: HTTP Bearer Token authentication (JWT)
<a id="ApiKeyBearer"></a>
### ApiKeyBearer


- **Type**: API key
- **API key parameter name**: ApiKeyBearer
- **Location**: HTTP header
<a id="OAuth2"></a>
### OAuth2


- **Type**: OAuth
- **Flow**: accessCode
- **Authorization URL**: {{authBaseUrl}}/oauth2/authorize
- **Token Url**: {{authBaseUrl}}/oauth2/token
- **Scopes**: 
  - read: Read access to protected resources
  - write: Write access to protected resources
<a id="OpenId"></a>
### OpenId


- **Type**: OpenId Connect
- **OpenId Connect URL**: {{authBaseUrl}}/.well-known/openid-configuration
<a id="x-signature"></a>
### x-signature


- **Type**: API key
- **API key parameter name**: x-signature
- **Location**: 

## Rate Limiting

All API responses may include the following rate limiting headers:

| Header | Description |
|--------|-------------|
| `X-RateLimit-Limit` | Sliding window rate limit: 1500 requests per minute per user/IP. |
| `X-RateLimit-Remaining` | Number of requests remaining in the current sliding window (1500 req/min). Concurrent limits also apply: 50 parallel GET requests, 15 parallel POST/PUT requests. |
| `X-RateLimit-Reset` | Unix timestamp (seconds) when the current sliding window rate limit resets. |
| `Retry-After` | Seconds to wait before retrying. Up to 60s for the sliding window (1500 req/min), up to 86400s for the daily POST/PUT limit (10000/day). |

## Documentation for API Endpoints

All URIs are relative to *https://your-docspace.onlyoffice.com*

### API Endoints tables:

<details>
  <summary>AI</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AIApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aiapprovetoolcall"><strong>aiApproveToolCall</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/approve-tool-call</td>
        <td>Approve tool call</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aidenytoolcall"><strong>aiDenyToolCall</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/deny-tool-call</td>
        <td>Deny tool call</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aiqueuemessages"><strong>aiQueueMessages</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/queue-messages</td>
        <td>Queue messages for a running reply</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#airegeneratestream"><strong>aiRegenerateStream</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/regenerate-stream</td>
        <td>Regenerate stream</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aisend"><strong>aiSend</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/send</td>
        <td>Run an AI action</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aisendcustom"><strong>aiSendCustom</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/send-custom</td>
        <td>Send custom</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aisendwithstream"><strong>aiSendWithStream</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/send-with-stream</td>
        <td>Send with stream</td>
      </tr>
      <tr>
        <td><a href="docs/AiAiApi.md#aisendwithstreamopenai"><strong>aiSendWithStreamOpenAI</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/ai/send-with-stream-openai</td>
        <td>Stream a chat in OpenAI format</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AssignmentsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentsassign"><strong>aiAssignmentsAssign</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/assignments/assign</td>
        <td>Bind a profile to an action</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentsbulkassign"><strong>aiAssignmentsBulkAssign</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/assignments/bulk-assign</td>
        <td>Bulk assign</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentscascadeprofiledelete"><strong>aiAssignmentsCascadeProfileDelete</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/assignments/cascade-profile-delete</td>
        <td>Cascade profile delete</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentsgetallassignments"><strong>aiAssignmentsGetAllAssignments</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/assignments/get-all-assignments</td>
        <td>Get all assignments</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentsgetassignment"><strong>aiAssignmentsGetAssignment</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/assignments/get-assignment</td>
        <td>Get assignment</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentsresolveforaction"><strong>aiAssignmentsResolveForAction</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/assignments/resolve-for-action</td>
        <td>Resolve for action</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentstryresolveforaction"><strong>aiAssignmentsTryResolveForAction</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/assignments/try-resolve-for-action</td>
        <td>Try resolve for action</td>
      </tr>
      <tr>
        <td><a href="docs/AiAssignmentsApi.md#aiassignmentsunassign"><strong>aiAssignmentsUnassign</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/assignments/unassign</td>
        <td>Clear an action's profile</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AttachmentsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentsdelete"><strong>aiAttachmentsDelete</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/attachments/delete</td>
        <td>Delete one attachment</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentsdeletemany"><strong>aiAttachmentsDeleteMany</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/attachments/delete-many</td>
        <td>Delete many</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentsget"><strong>aiAttachmentsGet</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/attachments/get</td>
        <td>Get one attachment</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentsgetmany"><strong>aiAttachmentsGetMany</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/attachments/get-many</td>
        <td>Get many</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentsgetsuggestedquestions"><strong>aiAttachmentsGetSuggestedQuestions</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/attachments/suggested-questions</td>
        <td>Get suggested questions</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentslinktomessage"><strong>aiAttachmentsLinkToMessage</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/attachments/link-to-message</td>
        <td>Link to message</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentssavefile"><strong>aiAttachmentsSaveFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/attachments/save-file</td>
        <td>Save file</td>
      </tr>
      <tr>
        <td><a href="docs/AiAttachmentsApi.md#aiattachmentssavefilesmany"><strong>aiAttachmentsSaveFilesMany</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/attachments/save-files-many</td>
        <td>Save files many</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>BYOKApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiByokApi.md#aibyokkeysdelete"><strong>aiByokKeysDelete</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/byok/{id}</td>
        <td>Delete a BYOK key</td>
      </tr>
      <tr>
        <td><a href="docs/AiByokApi.md#aibyokkeyslist"><strong>aiByokKeysList</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/byok</td>
        <td>List BYOK keys</td>
      </tr>
      <tr>
        <td><a href="docs/AiByokApi.md#aibyokkeysset"><strong>aiByokKeysSet</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/byok/{id}</td>
        <td>Set a BYOK key</td>
      </tr>
      <tr>
        <td><a href="docs/AiByokApi.md#aibyokproviders"><strong>aiByokProviders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/byok/providers</td>
        <td>List BYOK providers</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ContextApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiContextApi.md#aicontextgetcontextfolders"><strong>aiContextGetContextFolders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/context/get-context-folders</td>
        <td>Get context folders</td>
      </tr>
      <tr>
        <td><a href="docs/AiContextApi.md#aicontextgetknowledgefolders"><strong>aiContextGetKnowledgeFolders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/context/get-knowledge-folders</td>
        <td>Get knowledge folders</td>
      </tr>
      <tr>
        <td><a href="docs/AiContextApi.md#aicontextgetroomskill"><strong>aiContextGetRoomSkill</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/context/get-room-skill</td>
        <td>Get room skill</td>
      </tr>
      <tr>
        <td><a href="docs/AiContextApi.md#aicontextgetroomskills"><strong>aiContextGetRoomSkills</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/context/get-room-skills</td>
        <td>Get room skills</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>EditorToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiEditorToolsApi.md#aieditortoolscall"><strong>aiEditorToolsCall</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/editor-tools/call</td>
        <td>Call an editor tool</td>
      </tr>
      <tr>
        <td><a href="docs/AiEditorToolsApi.md#aieditortoolslist"><strong>aiEditorToolsList</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/editor-tools/list</td>
        <td>List editor tools</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ExportApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiExportApi.md#aiexporttexttodocx"><strong>aiExportTextToDocx</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/text-to-docx</td>
        <td>Start markdown export</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>MetadataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiMetadataApi.md#aimetafill"><strong>aiMetaFill</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/meta/fill</td>
        <td>Fill metadata values</td>
      </tr>
      <tr>
        <td><a href="docs/AiMetadataApi.md#aimetagenerate"><strong>aiMetaGenerate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/meta/generate</td>
        <td>Generate metadata fields</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OpenAIPassthroughApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiOpenAiPassthroughApi.md#aiopenaichatcompletions"><strong>aiOpenaiChatCompletions</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/openai/{profileId}/v1/chat/completions</td>
        <td>OpenAI chat completions passthrough</td>
      </tr>
      <tr>
        <td><a href="docs/AiOpenAiPassthroughApi.md#aiopenaiimagesgenerations"><strong>aiOpenaiImagesGenerations</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/openai/{profileId}/v1/images/generations</td>
        <td>OpenAI image generation passthrough</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PreferencesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencescleardeepmode"><strong>aiPreferencesClearDeepMode</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/preferences/clear-deep-mode</td>
        <td>Clear deep mode</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencesgetdeepmode"><strong>aiPreferencesGetDeepMode</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/preferences/get-deep-mode</td>
        <td>Get deep mode</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencesgetreasoninglevel"><strong>aiPreferencesGetReasoningLevel</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/preferences/get-reasoning-level</td>
        <td>Get reasoning level</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencesgettoolpermissionmode"><strong>aiPreferencesGetToolPermissionMode</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/preferences/get-tool-permission-mode</td>
        <td>Get tool permission mode</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencesisdeepmodeset"><strong>aiPreferencesIsDeepModeSet</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/preferences/is-deep-mode-set</td>
        <td>Is deep mode set</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencessetdeepmode"><strong>aiPreferencesSetDeepMode</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/preferences/set-deep-mode</td>
        <td>Set deep mode</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencessetreasoninglevel"><strong>aiPreferencesSetReasoningLevel</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/preferences/set-reasoning-level</td>
        <td>Set reasoning level</td>
      </tr>
      <tr>
        <td><a href="docs/AiPreferencesApi.md#aipreferencessettoolpermissionmode"><strong>aiPreferencesSetToolPermissionMode</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/preferences/set-tool-permission-mode</td>
        <td>Set tool permission mode</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ProfilesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofilescreate"><strong>aiProfilesCreate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/profiles/create</td>
        <td>Create a provider profile</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofilesdelete"><strong>aiProfilesDelete</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/profiles/delete</td>
        <td>Delete a provider profile</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofilesgetbyid"><strong>aiProfilesGetById</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/profiles/get-by-id</td>
        <td>Get a provider profile</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofileslist"><strong>aiProfilesList</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/profiles/list</td>
        <td>List provider profiles</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofileslistmodels"><strong>aiProfilesListModels</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/profiles/list-models</td>
        <td>List models</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofileslistprovidermodels"><strong>aiProfilesListProviderModels</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/profiles/list-provider-models</td>
        <td>List provider models</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofilestestconnection"><strong>aiProfilesTestConnection</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/profiles/test-connection</td>
        <td>Test a profile's provider</td>
      </tr>
      <tr>
        <td><a href="docs/AiProfilesApi.md#aiprofilesupdate"><strong>aiProfilesUpdate</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/profiles/update</td>
        <td>Update a provider profile</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PromptsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptscreate"><strong>aiPromptsCreate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/prompts/create</td>
        <td>Save a prompt</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptscreatefolder"><strong>aiPromptsCreateFolder</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/prompts/create-folder</td>
        <td>Create folder</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsdelete"><strong>aiPromptsDelete</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/prompts/delete</td>
        <td>Delete a saved prompt</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsdeletefolder"><strong>aiPromptsDeleteFolder</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/prompts/delete-folder</td>
        <td>Delete folder</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsexport"><strong>aiPromptsExport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/prompts/export</td>
        <td>Export the prompt library</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsgetbyid"><strong>aiPromptsGetById</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/prompts/get-by-id</td>
        <td>Get a saved prompt</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsgetfolderbyid"><strong>aiPromptsGetFolderById</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/prompts/get-folder-by-id</td>
        <td>Get a prompt folder</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsimportbundle"><strong>aiPromptsImportBundle</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/prompts/import-bundle</td>
        <td>Import bundle</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptslist"><strong>aiPromptsList</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/prompts/list</td>
        <td>List saved prompts</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptslistfolders"><strong>aiPromptsListFolders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/prompts/list-folders</td>
        <td>List folders</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsmove"><strong>aiPromptsMove</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/prompts/move</td>
        <td>Move a prompt to a folder</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsrenamefolder"><strong>aiPromptsRenameFolder</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/prompts/rename-folder</td>
        <td>Rename folder</td>
      </tr>
      <tr>
        <td><a href="docs/AiPromptsApi.md#aipromptsupdate"><strong>aiPromptsUpdate</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/prompts/update</td>
        <td>Update a saved prompt</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingsget"><strong>aiSettingsGet</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/config</td>
        <td>Get AI settings</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingsgetdocumentagent"><strong>aiSettingsGetDocumentAgent</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/document-agent/settings</td>
        <td>Get the document agent settings</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingsgetpluginagent"><strong>aiSettingsGetPluginAgent</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/plugin-agent</td>
        <td>Get the availability of the plugin agent</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingsgettoolmode"><strong>aiSettingsGetToolMode</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/config/tool-mode</td>
        <td>Get the tool permission mode</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingsgetuser"><strong>aiSettingsGetUser</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/config/user</td>
        <td>Get user AI settings</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingsgetvectorization"><strong>aiSettingsGetVectorization</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/config/vectorization</td>
        <td>Get vectorization settings</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingssetdocumentagent"><strong>aiSettingsSetDocumentAgent</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/document-agent/settings</td>
        <td>Set the document agent settings</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingssettoolmode"><strong>aiSettingsSetToolMode</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/config/tool-mode</td>
        <td>Set the tool permission mode</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingssetuser"><strong>aiSettingsSetUser</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/config/user</td>
        <td>Update user AI settings</td>
      </tr>
      <tr>
        <td><a href="docs/AiSettingsApi.md#aisettingssetvectorization"><strong>aiSettingsSetVectorization</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/config/vectorization</td>
        <td>Update vectorization settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SkillsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiSkillsApi.md#aiskillscreate"><strong>aiSkillsCreate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/skills/create</td>
        <td>Create a skill from the template</td>
      </tr>
      <tr>
        <td><a href="docs/AiSkillsApi.md#aiskillsgenerate"><strong>aiSkillsGenerate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/skills/generate</td>
        <td>Generate a skill</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>TemplatesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiTemplatesApi.md#aitemplatesinstall"><strong>aiTemplatesInstall</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/templates/install</td>
        <td>Install a template</td>
      </tr>
      <tr>
        <td><a href="docs/AiTemplatesApi.md#aitemplateslist"><strong>aiTemplatesList</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/templates</td>
        <td>Get the templates</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThreadsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsappendusermessage"><strong>aiThreadsAppendUserMessage</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/threads/append-user-message</td>
        <td>Append user message</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsclearmessages"><strong>aiThreadsClearMessages</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/threads/clear-messages</td>
        <td>Clear messages</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadscreate"><strong>aiThreadsCreate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/threads/create</td>
        <td>Create a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsdelete"><strong>aiThreadsDelete</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/threads/delete</td>
        <td>Delete a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsdeletemessage"><strong>aiThreadsDeleteMessage</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/threads/delete-message</td>
        <td>Delete message</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsgetbyid"><strong>aiThreadsGetById</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/threads/get-by-id</td>
        <td>Get a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsgetmessagebyid"><strong>aiThreadsGetMessageById</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/threads/get-message-by-id</td>
        <td>Get one chat message</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadslist"><strong>aiThreadsList</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/threads/list</td>
        <td>List chat threads</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsopenorcreate"><strong>aiThreadsOpenOrCreate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/threads/open-or-create</td>
        <td>Open or create</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsreadmessages"><strong>aiThreadsReadMessages</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/threads/read-messages</td>
        <td>Read messages</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsregeneratetitle"><strong>aiThreadsRegenerateTitle</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/threads/regenerate-title</td>
        <td>Regenerate title</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsrename"><strong>aiThreadsRename</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/threads/rename</td>
        <td>Rename a chat thread</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadstouch"><strong>aiThreadsTouch</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/threads/touch</td>
        <td>Bump a thread's activity</td>
      </tr>
      <tr>
        <td><a href="docs/AiThreadsApi.md#aithreadsupdatemessage"><strong>aiThreadsUpdateMessage</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/threads/update-message</td>
        <td>Update message</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsaddcustomserver"><strong>aiToolsAddCustomServer</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/tools/add-custom-server</td>
        <td>Add custom server</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsgetallowalways"><strong>aiToolsGetAllowAlways</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/get-allow-always</td>
        <td>Get allow always</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsgetcustomserver"><strong>aiToolsGetCustomServer</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/get-custom-server</td>
        <td>Get custom server</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsgetdisabled"><strong>aiToolsGetDisabled</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/get-disabled</td>
        <td>Get disabled</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsisallowalways"><strong>aiToolsIsAllowAlways</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/is-allow-always</td>
        <td>Is allow always</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsistooldisabled"><strong>aiToolsIsToolDisabled</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/is-tool-disabled</td>
        <td>Is tool disabled</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolslistcustomservers"><strong>aiToolsListCustomServers</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/list-custom-servers</td>
        <td>List custom servers</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolslistsystemtools"><strong>aiToolsListSystemTools</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/tools/list-system-tools</td>
        <td>List system tools</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsremovecustomserver"><strong>aiToolsRemoveCustomServer</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/tools/remove-custom-server</td>
        <td>Remove custom server</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsreplaceallcustomservers"><strong>aiToolsReplaceAllCustomServers</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/tools/replace-all-custom-servers</td>
        <td>Replace all custom servers</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolssetallowalways"><strong>aiToolsSetAllowAlways</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/tools/set-allow-always</td>
        <td>Set allow always</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolssetdisabled"><strong>aiToolsSetDisabled</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/tools/set-disabled</td>
        <td>Set disabled</td>
      </tr>
      <tr>
        <td><a href="docs/AiToolsApi.md#aitoolsupdatecustomserver"><strong>aiToolsUpdateCustomServer</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/tools/update-custom-server</td>
        <td>Update custom server</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>VectorizationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiVectorizationApi.md#aivectorizationstarttask"><strong>aiVectorizationStartTask</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/vectorization/tasks</td>
        <td>Start a vectorization task</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>WebSearchApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchclear"><strong>aiWebSearchClear</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/ai/web-search/clear</td>
        <td>Clear the web-search configuration</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchconfigure"><strong>aiWebSearchConfigure</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/web-search/configure</td>
        <td>Configure and verify web search</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchgetactiveconfig"><strong>aiWebSearchGetActiveConfig</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/web-search/get-active-config</td>
        <td>Get active config</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchisconfigured"><strong>aiWebSearchIsConfigured</strong></a></td>
        <td><strong>GET</strong> /api/2.0/ai/web-search/is-configured</td>
        <td>Is configured</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchpassthroughcontents"><strong>aiWebSearchPassthroughContents</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/websearch/v1/contents</td>
        <td>Web page contents passthrough</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchpassthroughsearch"><strong>aiWebSearchPassthroughSearch</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/websearch/v1/search</td>
        <td>Web search passthrough</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchsetactiveconfig"><strong>aiWebSearchSetActiveConfig</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/ai/web-search/set-active-config</td>
        <td>Set active config</td>
      </tr>
      <tr>
        <td><a href="docs/AiWebSearchApi.md#aiwebsearchtestconnection"><strong>aiWebSearchTestConnection</strong></a></td>
        <td><strong>POST</strong> /api/2.0/ai/web-search/test-connection</td>
        <td>Test a web-search provider</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>ApiKeys</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>ApiKeysApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#createapikey"><strong>createApiKey</strong></a></td>
        <td><strong>POST</strong> /api/2.0/keys</td>
        <td>Create a user API key</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#deleteapikey"><strong>deleteApiKey</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/keys/{keyId}</td>
        <td>Delete an API key</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#getallpermissions"><strong>getAllPermissions</strong></a></td>
        <td><strong>GET</strong> /api/2.0/keys/permissions</td>
        <td>Get API key permissions</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#getapikey"><strong>getApiKey</strong></a></td>
        <td><strong>GET</strong> /api/2.0/keys/@self</td>
        <td>Get the current API key</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#getapikeys"><strong>getApiKeys</strong></a></td>
        <td><strong>GET</strong> /api/2.0/keys</td>
        <td>Get the API keys</td>
      </tr>
      <tr>
        <td><a href="docs/ApiKeysApi.md#updateapikey"><strong>updateApiKey</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/keys/{keyId}</td>
        <td>Update an API key</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>APISystem</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>PortalApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#changestatus"><strong>changeStatus</strong></a></td>
        <td><strong>PUT</strong> /apisystem/portal/status</td>
        <td>Change a portal status</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#checkexistingnameportal"><strong>checkExistingNamePortal</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/validateportalname</td>
        <td>Validate the portal name</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#createdocumentserverlicensequotareport"><strong>createDocumentServerLicenseQuotaReport</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/licensequota/report</td>
        <td>Generate the Document Server license quota report</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#getdocumentserverlicensequota"><strong>getDocumentServerLicenseQuota</strong></a></td>
        <td><strong>GET</strong> /apisystem/portal/licensequota</td>
        <td>Get an Document Server license quota</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#getportals"><strong>getPortals</strong></a></td>
        <td><strong>GET</strong> /apisystem/portal/get</td>
        <td>Get portals</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#provision"><strong>provision</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/provision</td>
        <td>Provision a portal with an OAuth provider</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#register"><strong>register</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/register</td>
        <td>Register a portal</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#registerbyemail"><strong>registerByEmail</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/registerbyemail</td>
        <td>Register a portal by email</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#registerbyoauth"><strong>registerByOAuth</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/registerbyoauth</td>
        <td>Register a portal by OAuth</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#remove"><strong>remove</strong></a></td>
        <td><strong>DELETE</strong> /apisystem/portal/remove</td>
        <td>Remove a portal</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemPortalApi.md#signintoportal"><strong>signInToPortal</strong></a></td>
        <td><strong>POST</strong> /apisystem/portal/signin</td>
        <td>Sign in to the portal</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemSettingsApi.md#checkapisystemdomain"><strong>checkApiSystemDomain</strong></a></td>
        <td><strong>POST</strong> /apisystem/settings/checkdomain</td>
        <td>Check the domain name</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemSettingsApi.md#getapisystemsettings"><strong>getApiSystemSettings</strong></a></td>
        <td><strong>GET</strong> /apisystem/settings/get</td>
        <td>Get settings</td>
      </tr>
      <tr>
        <td><a href="docs/ApiSystemSettingsApi.md#saveapisystemsettings"><strong>saveApiSystemSettings</strong></a></td>
        <td><strong>POST</strong> /apisystem/settings/save</td>
        <td>Save settings</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Apps</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AppsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#get"><strong>get</strong></a></td>
        <td><strong>GET</strong> /api/2.0/apps/{id}</td>
        <td>Get an app</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#getall"><strong>getAll</strong></a></td>
        <td><strong>GET</strong> /api/2.0/apps</td>
        <td>Get all apps</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#getsettings"><strong>getSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/apps/{id}/settings</td>
        <td>Get app settings</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#setenabled"><strong>setEnabled</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/apps/{id}/enabled</td>
        <td>Enable or disable an app</td>
      </tr>
      <tr>
        <td><a href="docs/AppsApi.md#setsettings"><strong>setSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/apps/{id}/settings</td>
        <td>Save app settings</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Authentication</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AuthenticationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#authenticateme"><strong>authenticateMe</strong></a></td>
        <td><strong>POST</strong> /api/2.0/authentication</td>
        <td>Authenticate a user</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#authenticatemefrombodywithcode"><strong>authenticateMeFromBodyWithCode</strong></a></td>
        <td><strong>POST</strong> /api/2.0/authentication/{code}</td>
        <td>Authenticate a user by code</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#checkconfirm"><strong>checkConfirm</strong></a></td>
        <td><strong>POST</strong> /api/2.0/authentication/confirm</td>
        <td>Check a confirmation link</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#getisauthentificated"><strong>getIsAuthentificated</strong></a></td>
        <td><strong>GET</strong> /api/2.0/authentication</td>
        <td>Check authentication</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#logout"><strong>logout</strong></a></td>
        <td><strong>POST</strong> /api/2.0/authentication/logout</td>
        <td>Log out</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#savemobilephone"><strong>saveMobilePhone</strong></a></td>
        <td><strong>POST</strong> /api/2.0/authentication/setphone</td>
        <td>Set a mobile phone</td>
      </tr>
      <tr>
        <td><a href="docs/AuthenticationApi.md#sendsmscode"><strong>sendSmsCode</strong></a></td>
        <td><strong>POST</strong> /api/2.0/authentication/sendsms</td>
        <td>Send SMS code</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Backup</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>BackupApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#cancelbackup"><strong>cancelBackup</strong></a></td>
        <td><strong>POST</strong> /api/2.0/backup/cancelbackup</td>
        <td>Cancel the running backup</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#createbackupschedule"><strong>createBackupSchedule</strong></a></td>
        <td><strong>POST</strong> /api/2.0/backup/createbackupschedule</td>
        <td>Create the backup schedule</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#deletebackup"><strong>deleteBackup</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/backup/deletebackup/{id}</td>
        <td>Delete the backup</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#deletebackuphistory"><strong>deleteBackupHistory</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/backup/deletebackuphistory</td>
        <td>Delete the backup history</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#deletebackupschedule"><strong>deleteBackupSchedule</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/backup/deletebackupschedule</td>
        <td>Delete the backup schedule</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackuphistory"><strong>getBackupHistory</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getbackuphistory</td>
        <td>Get the backup history</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupprogress"><strong>getBackupProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getbackupprogress</td>
        <td>Get the backup progress</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupschedule"><strong>getBackupSchedule</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getbackupschedule</td>
        <td>Get the backup schedule</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupscount"><strong>getBackupsCount</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getbackupscount</td>
        <td>Get the number of backups</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupscounts"><strong>getBackupsCounts</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getbackupscountbypaid</td>
        <td>Get free and paid backup counts</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getbackupsservicestate"><strong>getBackupsServiceState</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getservicestate</td>
        <td>Check whether backups are enabled</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#getrestoreprogress"><strong>getRestoreProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/backup/getrestoreprogress</td>
        <td>Get the restoring progress</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#startbackup"><strong>startBackup</strong></a></td>
        <td><strong>POST</strong> /api/2.0/backup/startbackup</td>
        <td>Start the backup</td>
      </tr>
      <tr>
        <td><a href="docs/BackupApi.md#startbackuprestore"><strong>startBackupRestore</strong></a></td>
        <td><strong>POST</strong> /api/2.0/backup/startrestore</td>
        <td>Start the restoring process</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Capabilities</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>CapabilitiesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/CapabilitiesApi.md#getportalcapabilities"><strong>getPortalCapabilities</strong></a></td>
        <td><strong>GET</strong> /api/2.0/capabilities</td>
        <td>Get portal capabilities</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Docs</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>DocsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#convertfile"><strong>convertFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/docs/converter</td>
        <td>Convert a file</td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#fillform"><strong>fillForm</strong></a></td>
        <td><strong>POST</strong> /api/2.0/docs/fillform</td>
        <td>Fill a form</td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#getformfields"><strong>getFormFields</strong></a></td>
        <td><strong>GET</strong> /api/2.0/docs/formfields/{fileId}</td>
        <td>Get form fields</td>
      </tr>
      <tr>
        <td><a href="docs/DocsApi.md#runbuilderscript"><strong>runBuilderScript</strong></a></td>
        <td><strong>POST</strong> /api/2.0/docs/builder</td>
        <td>Run a document builder script</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Files</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>FilesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#addfiletorecent"><strong>addFileToRecent</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/recent</td>
        <td>Add a file to Recent</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#addtemplates"><strong>addTemplates</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/templates</td>
        <td>Add template files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#changeversionhistory"><strong>changeVersionHistory</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/history</td>
        <td>Change version history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#checkfillformdraft"><strong>checkFillFormDraft</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/masterform/{fileId}/checkfillformdraft</td>
        <td>Open a form draft for filling</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#copyfileas"><strong>copyFileAs</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/copyas</td>
        <td>Copy a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createeditsession"><strong>createEditSession</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/edit_session</td>
        <td>Create the editing session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createfile"><strong>createFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/file</td>
        <td>Create a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createfileinmydocuments"><strong>createFileInMyDocuments</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/@my/file</td>
        <td>Create a file in My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createfileprimaryexternallink"><strong>createFilePrimaryExternalLink</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{id}/link</td>
        <td>Create the file primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createhtmlfile"><strong>createHtmlFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/html</td>
        <td>Create an HTML file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createhtmlfileinmydocuments"><strong>createHtmlFileInMyDocuments</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/@my/html</td>
        <td>Create an HTML file in My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createtextfile"><strong>createTextFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/text</td>
        <td>Create a text file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createtextfileinmydocuments"><strong>createTextFileInMyDocuments</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/@my/text</td>
        <td>Create a text file in My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#createthumbnails"><strong>createThumbnails</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/thumbnails</td>
        <td>Queue file thumbnails</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#deletefile"><strong>deleteFile</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/file/{fileId}</td>
        <td>Delete a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#deleterecent"><strong>deleteRecent</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/recent</td>
        <td>Delete recent files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#deletetemplates"><strong>deleteTemplates</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/templates</td>
        <td>Delete template files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#generatexlsx"><strong>generateXlsx</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/xlsx</td>
        <td>Generate a form answers report</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getallformroles"><strong>getAllFormRoles</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/formroles</td>
        <td>Get form roles</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#geteditdiffurl"><strong>getEditDiffUrl</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/edit/diff</td>
        <td>Get changes URL</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getedithistory"><strong>getEditHistory</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/edit/history</td>
        <td>Get version history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getencryptioninfo"><strong>getEncryptionInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/{fileId}/access</td>
        <td>Get file encryption information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfilehistory"><strong>getFileHistory</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/log</td>
        <td>Get file history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfileinfo"><strong>getFileInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}</td>
        <td>Get file information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfilelinks"><strong>getFileLinks</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{id}/links</td>
        <td>Get file external links</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfileprimaryexternallink"><strong>getFilePrimaryExternalLink</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{id}/link</td>
        <td>Get the file primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfileversioninfo"><strong>getFileVersionInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/history</td>
        <td>Get file versions</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getfillresult"><strong>getFillResult</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/fillresult</td>
        <td>Get form-filling result</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getformsubmissions"><strong>getFormSubmissions</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/submissions</td>
        <td>Get form submission results</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getpresignedfileuri"><strong>getPresignedFileUri</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/presigned</td>
        <td>Get a signed download address</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getpresigneduri"><strong>getPresignedUri</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/presigneduri</td>
        <td>Get file download link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getprotectedfileusers"><strong>getProtectedFileUsers</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/protectusers</td>
        <td>Get users for document protection</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getreferencedata"><strong>getReferenceData</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/referencedata</td>
        <td>Resolve a spreadsheet reference</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#gettemplategalleryavailable"><strong>getTemplateGalleryAvailable</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/templategallery/available</td>
        <td>Check the template gallery</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#getxlsx"><strong>getXlsx</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/xlsx</td>
        <td>Get form report generation status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#isformpdf"><strong>isFormPDF</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/isformpdf</td>
        <td>Check the PDF file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#lockfile"><strong>lockFile</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/lock</td>
        <td>Lock a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#manageformfilling"><strong>manageFormFilling</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/manageformfilling</td>
        <td>Perform form filling action</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#openeditfile"><strong>openEditFile</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/openedit</td>
        <td>Get the editor configuration</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#restorefileversion"><strong>restoreFileVersion</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/restoreversion</td>
        <td>Restore a file version</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#saveeditingfilefromform"><strong>saveEditingFileFromForm</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/saveediting</td>
        <td>Save edited file content</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#savefileaspdf"><strong>saveFileAsPdf</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{id}/saveaspdf</td>
        <td>Save a file as PDF</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#saveformrolemapping"><strong>saveFormRoleMapping</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/formrolemapping</td>
        <td>Save form role mapping</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setcustomfiltertag"><strong>setCustomFilterTag</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/customfilter</td>
        <td>Set the Custom Filter editing mode</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setencryptioninfo"><strong>setEncryptionInfo</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/{fileId}/access</td>
        <td>Set file encryption information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setfileexternallink"><strong>setFileExternalLink</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{id}/links</td>
        <td>Set a file external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setfileorder"><strong>setFileOrder</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/{fileId}/order</td>
        <td>Set file order</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setfilesorder"><strong>setFilesOrder</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/order</td>
        <td>Set order of files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#setformfieldchanges"><strong>setFormFieldChanges</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/fieldchanges</td>
        <td>Report renamed form fields</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#starteditfile"><strong>startEditFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/startedit</td>
        <td>Open an editing session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#startfillingfile"><strong>startFillingFile</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/startfilling</td>
        <td>Start filling a form</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#togglefilefavorite"><strong>toggleFileFavorite</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/favorites/{fileId}</td>
        <td>Set the file favorite status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#trackeditfile"><strong>trackEditFile</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/trackeditfile</td>
        <td>Track an editing session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFilesApi.md#updatefile"><strong>updateFile</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}</td>
        <td>Update a file</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>FoldersApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#checkupload"><strong>checkUpload</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/upload/check</td>
        <td>Check for upload conflicts</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#createfolder"><strong>createFolder</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/folder/{folderId}</td>
        <td>Create a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#createfolderprimaryexternallink"><strong>createFolderPrimaryExternalLink</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/folder/{id}/link</td>
        <td>Create the folder primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#createreportfolderhistory"><strong>createReportFolderHistory</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/folder/{folderId}/log/report</td>
        <td>Start the folder history report generation</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#deletefolder"><strong>deleteFolder</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/folder/{folderId}</td>
        <td>Delete a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#generatexlsxbyfolder"><strong>generateXlsxByFolder</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/folder/{folderId}/xlsx</td>
        <td>Generate XLSX report by folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfavoritesfolder"><strong>getFavoritesFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/@favorites</td>
        <td>Get the Favorites section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfilesusedspace"><strong>getFilesUsedSpace</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/filesusedspace</td>
        <td>Get used space of files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolder"><strong>getFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/{folderId}/formfilter</td>
        <td>Get folder form filter</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderbyfolderid"><strong>getFolderByFolderId</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/{folderId}</td>
        <td>Get a folder by ID</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderhistory"><strong>getFolderHistory</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{folderId}/log</td>
        <td>Get folder history</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderinfo"><strong>getFolderInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{folderId}</td>
        <td>Get folder information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderlinks"><strong>getFolderLinks</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{id}/links</td>
        <td>Get folder external links</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderpath"><strong>getFolderPath</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{folderId}/path</td>
        <td>Get the folder path</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolderprimaryexternallink"><strong>getFolderPrimaryExternalLink</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{id}/link</td>
        <td>Get the folder primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getfolders"><strong>getFolders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/{folderId}/subfolders</td>
        <td>Get subfolders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getformsfolder"><strong>getFormsFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/@forms</td>
        <td>Get the Forms section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getmyfolder"><strong>getMyFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/@my</td>
        <td>Get the My documents section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getnewfolderitems"><strong>getNewFolderItems</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/{folderId}/news</td>
        <td>Get new folder items</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getprivateroomsfolder"><strong>getPrivateRoomsFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/@encrypted</td>
        <td>Get the private rooms section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getrecentfolder"><strong>getRecentFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/recent</td>
        <td>Get the Recent section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getreportfolderhistory"><strong>getReportFolderHistory</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{folderId}/log/report</td>
        <td>Get the folder history report generation status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#getrootfolders"><strong>getRootFolders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/@root</td>
        <td>Get filtered sections</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#gettrashfolder"><strong>getTrashFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/@trash</td>
        <td>Get the Trash section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#insertfile"><strong>insertFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/insert</td>
        <td>Insert a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#insertfiletomyfrombody"><strong>insertFileToMyFromBody</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/@my/insert</td>
        <td>Insert a file into My documents</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#renamefolder"><strong>renameFolder</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/folder/{folderId}</td>
        <td>Rename a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#searchfolder"><strong>searchFolder</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/search</td>
        <td>Search a folder by metadata</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#setfolderorder"><strong>setFolderOrder</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/folder/{folderId}/order</td>
        <td>Set folder order</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#setfolderprimaryexternallink"><strong>setFolderPrimaryExternalLink</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/folder/{id}/links</td>
        <td>Set the folder external link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#terminatereportfolderhistory"><strong>terminateReportFolderHistory</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/folder/{folderId}/log/report</td>
        <td>Terminate the folder history report generation</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#uploadfile"><strong>uploadFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/upload</td>
        <td>Upload a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesFoldersApi.md#uploadfiletomy"><strong>uploadFileToMy</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/@my/upload</td>
        <td>Upload a file to My documents</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>MetadataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#assignfiletemplates"><strong>assignFileTemplates</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/file/{fileId}/templates</td>
        <td>Assign templates to a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#assignfoldertemplates"><strong>assignFolderTemplates</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/folder/{folderId}/templates</td>
        <td>Assign templates to a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#createfield"><strong>createField</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/metadata/templates/{templateId}/fields</td>
        <td>Add a metadata field</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#createtemplate"><strong>createTemplate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/metadata/templates</td>
        <td>Create a metadata template</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#deletefield"><strong>deleteField</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}</td>
        <td>Delete a metadata field</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#deletetemplate"><strong>deleteTemplate</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/metadata/templates/{templateId}</td>
        <td>Delete a metadata template</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#getcascadeprogress"><strong>getCascadeProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/metadata/folder/{folderId}/templates/progress</td>
        <td>Get cascade progress</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#getfilemetadata"><strong>getFileMetadata</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/metadata/file/{fileId}</td>
        <td>Get file metadata</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#getfoldermetadata"><strong>getFolderMetadata</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/metadata/folder/{folderId}</td>
        <td>Get folder metadata</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#gettemplate"><strong>getTemplate</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/metadata/templates/{templateId}</td>
        <td>Get a metadata template</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#gettemplates"><strong>getTemplates</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/metadata/templates</td>
        <td>Get metadata templates</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfilecustomfields"><strong>setFileCustomFields</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/file/{fileId}/customfields</td>
        <td>Set file custom fields</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfilevalues"><strong>setFileValues</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/file/{fileId}/values</td>
        <td>Set file metadata values</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfoldercustomfields"><strong>setFolderCustomFields</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/folder/{folderId}/customfields</td>
        <td>Set folder custom fields</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#setfoldervalues"><strong>setFolderValues</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/folder/{folderId}/values</td>
        <td>Set folder metadata values</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#unassignfiletemplate"><strong>unassignFileTemplate</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/metadata/file/{fileId}/templates/{templateId}</td>
        <td>Unassign a template from a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#unassignfoldertemplate"><strong>unassignFolderTemplate</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/metadata/folder/{folderId}/templates/{templateId}</td>
        <td>Unassign a template from a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#updatefield"><strong>updateField</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/templates/{templateId}/fields/{fieldId}</td>
        <td>Update a metadata field</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#updatefoldertemplate"><strong>updateFolderTemplate</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/folder/{folderId}/templates/{templateId}</td>
        <td>Update a template assignment on a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesMetadataApi.md#updatetemplate"><strong>updateTemplate</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/metadata/templates/{templateId}</td>
        <td>Update a metadata template</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OperationsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#abortuploadsession"><strong>abortUploadSession</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/{folderId}/session/{sessionId}</td>
        <td>Abort an upload session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#addfavorites"><strong>addFavorites</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/favorites</td>
        <td>Add favorite files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#bulkdownload"><strong>bulkDownload</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/bulkdownload</td>
        <td>Bulk download</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#checkconversionstatus"><strong>checkConversionStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/checkconversion</td>
        <td>Get conversion status</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#checkmoveorcopybatchitems"><strong>checkMoveOrCopyBatchItems</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/fileops/move</td>
        <td>Check move or copy conflicts</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#checkmoveorcopydestfolder"><strong>checkMoveOrCopyDestFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/fileops/checkdestfolder</td>
        <td>Check the destination folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#copybatchitems"><strong>copyBatchItems</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/copy</td>
        <td>Copy files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#createuploadsession"><strong>createUploadSession</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/upload/create_session</td>
        <td>Chunked upload</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#createuploadsessioninfolder"><strong>createUploadSessionInFolder</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/session</td>
        <td>Create an upload session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#deletebatchitems"><strong>deleteBatchItems</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/delete</td>
        <td>Delete files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#deletefavoritesfrombody"><strong>deleteFavoritesFromBody</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/favorites</td>
        <td>Delete favorite files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#deletefileversions"><strong>deleteFileVersions</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/deleteversion</td>
        <td>Delete file versions</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#duplicatebatchitems"><strong>duplicateBatchItems</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/duplicate</td>
        <td>Duplicate files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#emptytrash"><strong>emptyTrash</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/emptytrash</td>
        <td>Empty the Trash folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#finalizesession"><strong>finalizeSession</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/{folderId}/session/{sessionId}/finalize</td>
        <td>Finalize an upload session</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#getoperationstatuses"><strong>getOperationStatuses</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/fileops</td>
        <td>Get active file operations</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#getoperationstatusesbytype"><strong>getOperationStatusesByType</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/fileops/{operationType}</td>
        <td>Get file operations by type</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#markasread"><strong>markAsRead</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/markasread</td>
        <td>Mark files and folders as read</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#movebatchitems"><strong>moveBatchItems</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/move</td>
        <td>Move files and folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#startfileconversion"><strong>startFileConversion</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/checkconversion</td>
        <td>Start file conversion</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#terminatetasks"><strong>terminateTasks</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/fileops/terminate/{id}</td>
        <td>Cancel file operations</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#updatefilecomment"><strong>updateFileComment</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{fileId}/comment</td>
        <td>Update a comment</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#uploadasyncsession"><strong>uploadAsyncSession</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/session/{sessionId}/upload</td>
        <td>Upload a numbered chunk</td>
      </tr>
      <tr>
        <td><a href="docs/FilesOperationsApi.md#uploadsession"><strong>uploadSession</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/{folderId}/session/{sessionId}</td>
        <td>Upload the next chunk</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesQuotaApi.md#resetroomquota"><strong>resetRoomQuota</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/resetquota</td>
        <td>Reset the room quota limit</td>
      </tr>
      <tr>
        <td><a href="docs/FilesQuotaApi.md#updateroomsquota"><strong>updateRoomsQuota</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/roomquota</td>
        <td>Change the room quota limit</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changeaccesstothirdparty"><strong>changeAccessToThirdparty</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/thirdparty</td>
        <td>Change the third-party settings access</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changeautomaticallycleanup"><strong>changeAutomaticallyCleanUp</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/autocleanup</td>
        <td>Update the trash bin auto-clearing setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changedefaultaccessrights"><strong>changeDefaultAccessRights</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/dafaultaccessrights</td>
        <td>Change the default access rights</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changedeleteconfirm"><strong>changeDeleteConfirm</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/changedeleteconfrim</td>
        <td>Ask for delete confirmation</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changedownloadzip"><strong>changeDownloadZip</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/downloadtargz</td>
        <td>Change the download archive format</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#changeexternalsharingsettings"><strong>changeExternalSharingSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/externalsharingsettings</td>
        <td>Configure external sharing</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#checkdocserviceurl"><strong>checkDocServiceUrl</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/docservice</td>
        <td>Set the document service address</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#displayfileextension"><strong>displayFileExtension</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/displayfileextension</td>
        <td>Display a file extension</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#displayrecent"><strong>displayRecent</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/displayrecent</td>
        <td>Show the Recent section</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#externalshare"><strong>externalShare</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/external</td>
        <td>Change the external sharing ability</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#externalsharesocialmedia"><strong>externalShareSocialMedia</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/externalsocialmedia</td>
        <td>Change the external sharing ability on social networks</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#forcesave"><strong>forcesave</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/forcesave</td>
        <td>Change the forcesaving ability</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getautomaticallycleanup"><strong>getAutomaticallyCleanUp</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/settings/autocleanup</td>
        <td>Get the trash bin auto-clearing setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getdefaulttemplates"><strong>getDefaultTemplates</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/settings/defaulttemplate</td>
        <td>Get the default template setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getdocserviceurl"><strong>getDocServiceUrl</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/docservice</td>
        <td>Get the document service address</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getfilesmodule"><strong>getFilesModule</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/info</td>
        <td>Get the Documents module information</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#getfilessettings"><strong>getFilesSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/settings</td>
        <td>Get file settings</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#hideconfirmcanceloperation"><strong>hideConfirmCancelOperation</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/hideconfirmcanceloperation</td>
        <td>Hide confirmation dialog when canceling operations</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#hideconfirmconvert"><strong>hideConfirmConvert</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/hideconfirmconvert</td>
        <td>Hide the confirmation dialog when converting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#hideconfirmroomlifetime"><strong>hideConfirmRoomLifetime</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/hideconfirmroomlifetime</td>
        <td>Hide confirmation dialog when changing room lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#keepnewfilename"><strong>keepNewFileName</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/keepnewfilename</td>
        <td>Keep the default file name</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#privateroomlinks"><strong>privateRoomLinks</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/external/encrypted</td>
        <td>Change the private room links setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#resetdefaulttemplate"><strong>resetDefaultTemplate</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/settings/defaulttemplate</td>
        <td>Reset the default template setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setdeeplinkhandlingmode"><strong>setDeepLinkHandlingMode</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/deeplinkhandlingmode</td>
        <td>Set the deep link handling mode</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setdefaulttemplate"><strong>setDefaultTemplate</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/defaulttemplate</td>
        <td>Change the default template setting</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setopeneditorinsametab"><strong>setOpenEditorInSameTab</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/openeditorinsametab</td>
        <td>Open document in the same browser tab</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#setorganizeroomsgrouping"><strong>setOrganizeRoomsGrouping</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/settings/organizegrouping</td>
        <td>Organize rooms grouping</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#showquickactions"><strong>showQuickActions</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/showquickactions</td>
        <td>Display quick actions</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#storeforcesave"><strong>storeForcesave</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/storeforcesave</td>
        <td>Change the ability to store the forcesaved files</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#storeoriginal"><strong>storeOriginal</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/storeoriginal</td>
        <td>Change the ability to upload original formats</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#updatefileifexist"><strong>updateFileIfExist</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/updateifexist</td>
        <td>Update a file version if it exists</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSettingsApi.md#uploaddefaulttemplate"><strong>uploadDefaultTemplate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/settings/defaulttemplate</td>
        <td>Upload a file as the default template setting</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SharingApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#applyexternalsharepassword"><strong>applyExternalSharePassword</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/share/{key}/password</td>
        <td>Unlock a password-protected link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#changefileowner"><strong>changeFileOwner</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/owner</td>
        <td>Change the room or file owner</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getencryptionaccess"><strong>getEncryptionAccess</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/publickeys</td>
        <td>Get file encryption keys</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getexternalsharedata"><strong>getExternalShareData</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/share/{key}</td>
        <td>Resolve an external share link</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getfilesecurityinfo"><strong>getFileSecurityInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{id}/share</td>
        <td>Get file sharing rights</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getfoldersecurityinfo"><strong>getFolderSecurityInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{id}/share</td>
        <td>Get folder sharing rights</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getgroupsmemberswithfilesecurity"><strong>getGroupsMembersWithFileSecurity</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/group/{groupId}/share</td>
        <td>Get file access of group members</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getgroupsmemberswithfoldersecurity"><strong>getGroupsMembersWithFolderSecurity</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/folder/{folderId}/group/{groupId}/share</td>
        <td>Get folder access of group members</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getsecurityinfo"><strong>getSecurityInfo</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/share</td>
        <td>Get sharing rights in batch</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#getsharedusers"><strong>getSharedUsers</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/file/{fileId}/sharedusers</td>
        <td>Get users to mention in a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#removesecurityinfo"><strong>removeSecurityInfo</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/share</td>
        <td>Remove sharing rights in batch</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#sendeditornotify"><strong>sendEditorNotify</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/file/{fileId}/sendeditornotify</td>
        <td>Notify mentioned users</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#setfilesecurityinfo"><strong>setFileSecurityInfo</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/file/{id}/share</td>
        <td>Share a file</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#setfoldersecurityinfo"><strong>setFolderSecurityInfo</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/folder/{id}/share</td>
        <td>Share a folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesSharingApi.md#setsecurityinfo"><strong>setSecurityInfo</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/share</td>
        <td>Set sharing rights in batch</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThirdPartyIntegrationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#deletethirdparty"><strong>deleteThirdParty</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/thirdparty/{providerId}</td>
        <td>Remove a third-party account</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getallproviders"><strong>getAllProviders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/thirdparty/providers</td>
        <td>Get all third-party providers</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getbackupthirdpartyaccount"><strong>getBackupThirdPartyAccount</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/thirdparty/backup</td>
        <td>Get the third-party backup folder</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getcapabilities"><strong>getCapabilities</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/thirdparty/capabilities</td>
        <td>Get third-party provider capabilities</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getcommonthirdpartyfolders"><strong>getCommonThirdPartyFolders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/thirdparty/common</td>
        <td>Get common third-party folders</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#getthirdpartyaccounts"><strong>getThirdPartyAccounts</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/thirdparty</td>
        <td>Get the third-party accounts</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#savethirdparty"><strong>saveThirdParty</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/thirdparty</td>
        <td>Connect a third-party account</td>
      </tr>
      <tr>
        <td><a href="docs/FilesThirdPartyIntegrationApi.md#savethirdpartybackup"><strong>saveThirdPartyBackup</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/thirdparty/backup</td>
        <td>Connect the third-party backup storage</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Group</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>GroupApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#addgroup"><strong>addGroup</strong></a></td>
        <td><strong>POST</strong> /api/2.0/group</td>
        <td>Add a new group</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#addmembersto"><strong>addMembersTo</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/group/{id}/members</td>
        <td>Add group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#deletegroup"><strong>deleteGroup</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/group/{id}</td>
        <td>Delete a group</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#getgroup"><strong>getGroup</strong></a></td>
        <td><strong>GET</strong> /api/2.0/group/{id}</td>
        <td>Get a group</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#getgroupbyuserid"><strong>getGroupByUserId</strong></a></td>
        <td><strong>GET</strong> /api/2.0/group/user/{userId}</td>
        <td>Get user groups</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#getgroups"><strong>getGroups</strong></a></td>
        <td><strong>GET</strong> /api/2.0/group</td>
        <td>Get groups</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#movemembersto"><strong>moveMembersTo</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/group/{fromId}/members/{toId}</td>
        <td>Move group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#removemembersfrom"><strong>removeMembersFrom</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/group/{id}/members</td>
        <td>Remove group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#setgroupmanager"><strong>setGroupManager</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/group/{id}/manager</td>
        <td>Set a group manager</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#setmembersto"><strong>setMembersTo</strong></a></td>
        <td><strong>POST</strong> /api/2.0/group/{id}/members</td>
        <td>Replace group members</td>
      </tr>
      <tr>
        <td><a href="docs/GroupApi.md#updategroup"><strong>updateGroup</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/group/{id}</td>
        <td>Update a group</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SearchApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/GroupSearchApi.md#getgroupswithfilesshared"><strong>getGroupsWithFilesShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/group/file/{id}</td>
        <td>Search groups for a file</td>
      </tr>
      <tr>
        <td><a href="docs/GroupSearchApi.md#getgroupswithfoldersshared"><strong>getGroupsWithFoldersShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/group/folder/{id}</td>
        <td>Search groups for a folder</td>
      </tr>
      <tr>
        <td><a href="docs/GroupSearchApi.md#getgroupswithroomsshared"><strong>getGroupsWithRoomsShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/group/room/{id}</td>
        <td>Search groups for a room</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Migration</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>MigrationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#cancelmigration"><strong>cancelMigration</strong></a></td>
        <td><strong>POST</strong> /api/2.0/migration/cancel</td>
        <td>Cancel migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#clearmigration"><strong>clearMigration</strong></a></td>
        <td><strong>POST</strong> /api/2.0/migration/clear</td>
        <td>Clear migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#finishmigration"><strong>finishMigration</strong></a></td>
        <td><strong>POST</strong> /api/2.0/migration/finish</td>
        <td>Finish migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#getmigrationlogs"><strong>getMigrationLogs</strong></a></td>
        <td><strong>GET</strong> /api/2.0/migration/logs</td>
        <td>Get migration logs</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#getmigrationstatus"><strong>getMigrationStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/migration/status</td>
        <td>Get migration status</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#listmigrations"><strong>listMigrations</strong></a></td>
        <td><strong>GET</strong> /api/2.0/migration/list</td>
        <td>Get available migrators</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#startmigration"><strong>startMigration</strong></a></td>
        <td><strong>POST</strong> /api/2.0/migration/migrate</td>
        <td>Start migration</td>
      </tr>
      <tr>
        <td><a href="docs/MigrationApi.md#uploadandinitializemigration"><strong>uploadAndInitializeMigration</strong></a></td>
        <td><strong>POST</strong> /api/2.0/migration/init/{migratorName}</td>
        <td>Parse migration archive</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>OAuth20</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AuthorizationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20AuthorizationApi.md#authorizeoauth"><strong>authorizeOAuth</strong></a></td>
        <td><strong>GET</strong> /oauth2/authorize</td>
        <td>Start the authorization flow</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20AuthorizationApi.md#exchangetoken"><strong>exchangeToken</strong></a></td>
        <td><strong>POST</strong> /oauth2/token</td>
        <td>Exchange the authorization code</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20AuthorizationApi.md#submitconsent"><strong>submitConsent</strong></a></td>
        <td><strong>POST</strong> /oauth2/authorize</td>
        <td>Submit the consent decision</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ClientManagementApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#changeactivation"><strong>changeActivation</strong></a></td>
        <td><strong>PATCH</strong> /api/2.0/oauth2/clients/{clientId}/activation</td>
        <td>Change client activation status</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#createclient"><strong>createClient</strong></a></td>
        <td><strong>POST</strong> /api/2.0/oauth2/clients</td>
        <td>Create a new OAuth2 client</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#deleteclient"><strong>deleteClient</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/oauth2/clients/{clientId}</td>
        <td>Delete an OAuth2 client</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#deletetenantclients"><strong>deleteTenantClients</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/oauth2/clients/tenant</td>
        <td>Delete all tenant OAuth2 clients</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#deleteuserclients"><strong>deleteUserClients</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/oauth2/clients</td>
        <td>Delete all user OAuth2 clients</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#regeneratesecret"><strong>regenerateSecret</strong></a></td>
        <td><strong>PATCH</strong> /api/2.0/oauth2/clients/{clientId}/regenerate</td>
        <td>Regenerate client secret</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#revokeuserclient"><strong>revokeUserClient</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/oauth2/clients/{clientId}/revoke</td>
        <td>Revoke client consent</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientManagementApi.md#updateclient"><strong>updateClient</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/oauth2/clients/{clientId}</td>
        <td>Update an existing OAuth2 client</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ClientQueryingApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclient"><strong>getClient</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/clients/{clientId}</td>
        <td>Get client details</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclientinfo"><strong>getClientInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/clients/{clientId}/info</td>
        <td>Get client info</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclients"><strong>getClients</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/clients</td>
        <td>List clients</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getclientsinfo"><strong>getClientsInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/clients/info</td>
        <td>List client info</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getconsents"><strong>getConsents</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/clients/consents</td>
        <td>List user consents</td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ClientQueryingApi.md#getpublicclientinfo"><strong>getPublicClientInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/clients/{clientId}/public/info</td>
        <td>Get public client info</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>DiscoveryApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20DiscoveryApi.md#handleoptions"><strong>handleOptions</strong></a></td>
        <td><strong>OPTIONS</strong> /.well-known/oauth-authorization-server</td>
        <td>Probe the discovery endpoint</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ScopeManagementApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/OAuth20ScopeManagementApi.md#getscopes"><strong>getScopes</strong></a></td>
        <td><strong>GET</strong> /api/2.0/oauth2/scopes</td>
        <td>List available OAuth2 scopes</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>People</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>EmailApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleEmailApi.md#changeuseremail"><strong>changeUserEmail</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/{userId}/email</td>
        <td>Change a user email</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleEmailApi.md#sendemailchangeinstructions"><strong>sendEmailChangeInstructions</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/email</td>
        <td>Send instructions to change email</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>GuestsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleGuestsApi.md#approveguestsharelink"><strong>approveGuestShareLink</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/guests/share/approve</td>
        <td>Approve a guest sharing link</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleGuestsApi.md#deleteguests"><strong>deleteGuests</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/people/guests</td>
        <td>Remove guest relations</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PasswordApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePasswordApi.md#changeuserpassword"><strong>changeUserPassword</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/{userId}/password</td>
        <td>Change a user password</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePasswordApi.md#senduserpassword"><strong>sendUserPassword</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/password</td>
        <td>Remind a user password</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PhotosApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#creatememberphotothumbnails"><strong>createMemberPhotoThumbnails</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/{userId}/photo/thumbnails</td>
        <td>Create photo thumbnails</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#deletememberphoto"><strong>deleteMemberPhoto</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/people/{userId}/photo</td>
        <td>Delete a user photo</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#getmemberphoto"><strong>getMemberPhoto</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/{userId}/photo</td>
        <td>Get a user photo</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#updatememberphoto"><strong>updateMemberPhoto</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/{userId}/photo</td>
        <td>Update a user photo</td>
      </tr>
      <tr>
        <td><a href="docs/PeoplePhotosApi.md#uploadmemberphoto"><strong>uploadMemberPhoto</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/{userId}/photo</td>
        <td>Upload a user photo</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ProfilesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#addmember"><strong>addMember</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people</td>
        <td>Add a user</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#checkuserexistsbyemail"><strong>checkUserExistsByEmail</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/exists</td>
        <td>Check whether an email is taken</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#deletemember"><strong>deleteMember</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/people/{userId}</td>
        <td>Delete a user</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#deleteprofile"><strong>deleteProfile</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/people/@self</td>
        <td>Close my own profile</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getallprofiles"><strong>getAllProfiles</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people</td>
        <td>Get the active profiles</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getclaims"><strong>getClaims</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/tokendiagnostics</td>
        <td>Get user claims</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getprofilebyemail"><strong>getProfileByEmail</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/email</td>
        <td>Get a profile by user email</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getprofilebyuserid"><strong>getProfileByUserId</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/{userId}</td>
        <td>Get a profile by user ID</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#getselfprofile"><strong>getSelfProfile</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/@self</td>
        <td>Get my profile</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#inviteusers"><strong>inviteUsers</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/invite</td>
        <td>Invite users</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#removeusers"><strong>removeUsers</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/delete</td>
        <td>Delete users</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#resenduserinvites"><strong>resendUserInvites</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/invite</td>
        <td>Resend activation emails</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#updatemember"><strong>updateMember</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/{userId}</td>
        <td>Update a user</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleProfilesApi.md#updatememberculture"><strong>updateMemberCulture</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/{userId}/culture</td>
        <td>Update a user culture</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleQuotaApi.md#resetusersquota"><strong>resetUsersQuota</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/resetquota</td>
        <td>Reset a user quota limit</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleQuotaApi.md#updateuserquota"><strong>updateUserQuota</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/userquota</td>
        <td>Change a user quota limit</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SearchApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getaccountsentrieswithfilesshared"><strong>getAccountsEntriesWithFilesShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/accounts/file/{id}/search</td>
        <td>Search accounts for a file</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getaccountsentrieswithfoldersshared"><strong>getAccountsEntriesWithFoldersShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/accounts/folder/{id}/search</td>
        <td>Search accounts for a folder</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getaccountsentrieswithroomsshared"><strong>getAccountsEntriesWithRoomsShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/accounts/room/{id}/search</td>
        <td>Search accounts for a room</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getsearch"><strong>getSearch</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/@search/{query}</td>
        <td>Search users</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getsimplebyfilter"><strong>getSimpleByFilter</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/simple/filter</td>
        <td>Filter users in brief</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getuserswithfilesshared"><strong>getUsersWithFilesShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/file/{id}</td>
        <td>Search users for a file</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getuserswithfoldersshared"><strong>getUsersWithFoldersShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/folder/{id}</td>
        <td>Search users for a folder</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#getuserswithroomshared"><strong>getUsersWithRoomShared</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/room/{id}</td>
        <td>Search users for a room</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#searchusersbyextendedfilter"><strong>searchUsersByExtendedFilter</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/filter</td>
        <td>Filter users in detail</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#searchusersbyquery"><strong>searchUsersByQuery</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/search</td>
        <td>Search users by query</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleSearchApi.md#searchusersbystatus"><strong>searchUsersByStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/status/{status}/search</td>
        <td>Search users by status filter</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThemeApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThemeApi.md#changeportaltheme"><strong>changePortalTheme</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/theme</td>
        <td>Change the portal theme</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThemeApi.md#getportaltheme"><strong>getPortalTheme</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/theme</td>
        <td>Get the portal theme</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ThirdPartyAccountsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#getthirdpartyauthproviders"><strong>getThirdPartyAuthProviders</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/thirdparty/providers</td>
        <td>Get third-party providers</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#linkthirdpartyaccount"><strong>linkThirdPartyAccount</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/thirdparty/linkaccount</td>
        <td>Link a third-party account</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#signupthirdpartyaccount"><strong>signupThirdPartyAccount</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/thirdparty/signup</td>
        <td>Sign up with a provider</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleThirdPartyAccountsApi.md#unlinkthirdpartyaccount"><strong>unlinkThirdPartyAccount</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/people/thirdparty/unlinkaccount</td>
        <td>Unlink a third-party account</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UserDataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#getdeletepersonalfolderprogress"><strong>getDeletePersonalFolderProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/delete/personal/progress</td>
        <td>Get the personal folder deletion progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#getreassignprogress"><strong>getReassignProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/reassign/progress/{userId}</td>
        <td>Get the reassignment progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#getremoveprogress"><strong>getRemoveProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/remove/progress/{userId}</td>
        <td>Get the deletion progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#necessaryreassign"><strong>necessaryReassign</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/reassign/necessary</td>
        <td>Check data for reassignment need</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#sendinstructionstodelete"><strong>sendInstructionsToDelete</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/self/delete</td>
        <td>Send the deletion instructions</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#startdeletepersonalfolder"><strong>startDeletePersonalFolder</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/delete/personal/start</td>
        <td>Delete the personal folder</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#startreassign"><strong>startReassign</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/reassign/start</td>
        <td>Start the data reassignment</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#startremove"><strong>startRemove</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/remove/start</td>
        <td>Start the data deletion</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#terminatereassign"><strong>terminateReassign</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/reassign/terminate</td>
        <td>Terminate the data reassignment</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserDataApi.md#terminateremove"><strong>terminateRemove</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/remove/terminate</td>
        <td>Terminate the data deletion</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UserStatusApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserStatusApi.md#getbystatus"><strong>getByStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/status/{status}</td>
        <td>Get profiles by status</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserStatusApi.md#updateuseractivationstatus"><strong>updateUserActivationStatus</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/activationstatus/{activationStatus}</td>
        <td>Set my activation status</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserStatusApi.md#updateuserstatus"><strong>updateUserStatus</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/status/{status}</td>
        <td>Change a user status</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UserTypeApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#getusertypeupdateprogress"><strong>getUserTypeUpdateProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/type/progress/{userId}</td>
        <td>Get the user type change progress</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#startusertypeupdate"><strong>startUserTypeUpdate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/people/type</td>
        <td>Start updating user type</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#terminateusertypeupdate"><strong>terminateUserTypeUpdate</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/type/terminate</td>
        <td>Terminate updating user type</td>
      </tr>
      <tr>
        <td><a href="docs/PeopleUserTypeApi.md#updateusertype"><strong>updateUserType</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/people/type/{type}</td>
        <td>Change a user type</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Portal</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>GuestsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalGuestsApi.md#getguestsharinglink"><strong>getGuestSharingLink</strong></a></td>
        <td><strong>GET</strong> /api/2.0/people/guests/{userId}/share</td>
        <td>Get a guest sharing link</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ModuleEventsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalModuleEventsApi.md#sendmoduleevent"><strong>sendModuleEvent</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/moduleevents</td>
        <td>Send a module event</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PaymentApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#applypromocode"><strong>applyPromoCode</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/promocode</td>
        <td>Redeem a promo code</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#calculatewalletpayment"><strong>calculateWalletPayment</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/calculatewallet</td>
        <td>Calculate the wallet payment amount</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#changetenantwalletservicestate"><strong>changeTenantWalletServiceState</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/servicestate</td>
        <td>Switch a wallet service</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createcustomermonthlyusagereport"><strong>createCustomerMonthlyUsageReport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/customer/usage/monthly/report</td>
        <td>Start the monthly usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createcustomeroperationsreport"><strong>createCustomerOperationsReport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/customer/operationsreport</td>
        <td>Start the operations report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createcustomerserviceusagereport"><strong>createCustomerServiceUsageReport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/customer/usage/report</td>
        <td>Start the service usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#createservicelimit"><strong>createServiceLimit</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/servicelimit</td>
        <td>Create a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#deleteservicelimit"><strong>deleteServiceLimit</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/portal/payment/servicelimit/{id}</td>
        <td>Delete a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#disableparticipantservicelimits"><strong>disableParticipantServiceLimits</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/servicelimit/participants/disable</td>
        <td>Disable the user service limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getaccountingserviceprices"><strong>getAccountingServicePrices</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/accounting/prices/{serviceName}</td>
        <td>Get the service prices from the accounting service</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getactiveservices"><strong>getActiveServices</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/activeservices</td>
        <td>Get the active wallet services</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getaiprices"><strong>getAiPrices</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/ai-prices</td>
        <td>Get AI model prices</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcheckoutsetupurl"><strong>getCheckoutSetupUrl</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/checkoutsetupurl</td>
        <td>Get the checkout setup page URL</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerbalance"><strong>getCustomerBalance</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/balance</td>
        <td>Get the customer balance</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerdeposits"><strong>getCustomerDeposits</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/deposits</td>
        <td>Get the wallet top-ups</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomergoodwill"><strong>getCustomerGoodwill</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/goodwill</td>
        <td>Get the bonus balance</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerinfo"><strong>getCustomerInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customerinfo</td>
        <td>Get the customer information</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomermonthlyusage"><strong>getCustomerMonthlyUsage</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/usage/monthly</td>
        <td>Get the customer monthly usage</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomermonthlyusagereport"><strong>getCustomerMonthlyUsageReport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/usage/monthly/report</td>
        <td>Get the monthly usage report status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomeroperations"><strong>getCustomerOperations</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/operations</td>
        <td>Get the wallet operations</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomeroperationsreport"><strong>getCustomerOperationsReport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/operationsreport</td>
        <td>Get the operations report status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerserviceusage"><strong>getCustomerServiceUsage</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/usage</td>
        <td>Get the customer service usage</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getcustomerserviceusagereport"><strong>getCustomerServiceUsageReport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/usage/report</td>
        <td>Get the service usage report status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getdepositinvoice"><strong>getDepositInvoice</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/customer/deposits/{id}/invoice</td>
        <td>Get the top-up invoice</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getglobalservicelimit"><strong>getGlobalServiceLimit</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/servicelimit/global</td>
        <td>Get the global service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getopendeposit"><strong>getOpenDeposit</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/deposit/open</td>
        <td>Get the open top-up status</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getparticipantservicelimits"><strong>getParticipantServiceLimits</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/servicelimit/participants</td>
        <td>Get the user service limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymentaccount"><strong>getPaymentAccount</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/account</td>
        <td>Get the billing account page</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymentcurrencies"><strong>getPaymentCurrencies</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/currencies</td>
        <td>Get the billing currencies</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymentquotas"><strong>getPaymentQuotas</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/quotas</td>
        <td>Get the purchasable quotas</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getpaymenturl"><strong>getPaymentUrl</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/url</td>
        <td>Get the payment page URL</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getportalprices"><strong>getPortalPrices</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/prices</td>
        <td>Get the product prices</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getquotapaymentinformation"><strong>getQuotaPaymentInformation</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/quota</td>
        <td>Get the current plan and limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getrestrictedaimodels"><strong>getRestrictedAiModels</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/ai-model/restrictions</td>
        <td>Get restricted AI models</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getservicelimit"><strong>getServiceLimit</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/servicelimit/{id}</td>
        <td>Get a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getsubscriptionbalanceinfo"><strong>getSubscriptionBalanceInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/subscription/balance</td>
        <td>Get the subscription balance information</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#gettenantwalletservicesettings"><strong>getTenantWalletServiceSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/servicessettings</td>
        <td>Get the wallet service settings</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#gettenantwalletsettings"><strong>getTenantWalletSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/topupsettings</td>
        <td>Get the auto top-up settings</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#gettotalservicelimit"><strong>getTotalServiceLimit</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/servicelimit/total</td>
        <td>Get the portal service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getwalletservice"><strong>getWalletService</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/walletservice</td>
        <td>Get a wallet service</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#getwalletservices"><strong>getWalletServices</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/payment/walletservices</td>
        <td>Get wallet services</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#movesubscriptiontowallet"><strong>moveSubscriptionToWallet</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/subscription/movetowallet</td>
        <td>Move the subscription to the wallet</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#sendpaymentrequest"><strong>sendPaymentRequest</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/request</td>
        <td>Contact the sales team</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#setparticipantservicelimits"><strong>setParticipantServiceLimits</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/servicelimit/participants</td>
        <td>Set the user service limits</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#setrestrictedaimodels"><strong>setRestrictedAiModels</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/ai-model/restrictions</td>
        <td>Set restricted AI models</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#settenantwalletsettings"><strong>setTenantWalletSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/topupsettings</td>
        <td>Set the auto top-up settings</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#terminatecustomermonthlyusagereport"><strong>terminateCustomerMonthlyUsageReport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/portal/payment/customer/usage/monthly/report</td>
        <td>Terminate the monthly usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#terminatecustomeroperationsreport"><strong>terminateCustomerOperationsReport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/portal/payment/customer/operationsreport</td>
        <td>Terminate the operations report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#terminatecustomerserviceusagereport"><strong>terminateCustomerServiceUsageReport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/portal/payment/customer/usage/report</td>
        <td>Terminate the service usage report</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#topupdeposit"><strong>topUpDeposit</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/payment/deposit</td>
        <td>Top up the wallet</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#updatepayment"><strong>updatePayment</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/update</td>
        <td>Change the subscription quantity</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#updateservicelimit"><strong>updateServiceLimit</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/servicelimit</td>
        <td>Update a service limit</td>
      </tr>
      <tr>
        <td><a href="docs/PortalPaymentApi.md#updatewalletpayment"><strong>updateWalletPayment</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/payment/updatewallet</td>
        <td>Change a wallet service quantity</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getportalquota"><strong>getPortalQuota</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/quota</td>
        <td>Get the portal quota</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getportaltariff"><strong>getPortalTariff</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/tariff</td>
        <td>Get the portal tariff</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getportalusedspace"><strong>getPortalUsedSpace</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/usedspace</td>
        <td>Get the portal used space</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getrightquota"><strong>getRightQuota</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/quota/right</td>
        <td>Get the recommended quota</td>
      </tr>
      <tr>
        <td><a href="docs/PortalQuotaApi.md#getupcomingpayments"><strong>getUpcomingPayments</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/tariff/upcoming</td>
        <td>Get upcoming payments</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#continueportal"><strong>continuePortal</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/continue</td>
        <td>Restore a portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#deleteportal"><strong>deletePortal</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/portal/delete</td>
        <td>Delete a portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#getportalinformation"><strong>getPortalInformation</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal</td>
        <td>Get portal information</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#getportalpath"><strong>getPortalPath</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/path</td>
        <td>Get a path to the portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#senddeleteinstructions"><strong>sendDeleteInstructions</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/delete</td>
        <td>Send removal instructions</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#sendsuspendinstructions"><strong>sendSuspendInstructions</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/suspend</td>
        <td>Send suspension instructions</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#suspendportal"><strong>suspendPortal</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/suspend</td>
        <td>Deactivate a portal</td>
      </tr>
      <tr>
        <td><a href="docs/PortalSettingsApi.md#unblockportal"><strong>unblockPortal</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/unblock</td>
        <td>Unblock a portal</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>UsersApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#createinvitationlink"><strong>createInvitationLink</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/users/invitationlink</td>
        <td>Create an invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#deleteinvitationlink"><strong>deleteInvitationLink</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/portal/users/invitationlink</td>
        <td>Delete an invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getinvitationlink"><strong>getInvitationLink</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/users/invite/{employeeType}</td>
        <td>Get a legacy invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getinvitationlinkbyemployeetype"><strong>getInvitationLinkByEmployeeType</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/users/invitationlink/{employeeType}</td>
        <td>Get an invitation link by role</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getportaluserscount"><strong>getPortalUsersCount</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/userscount</td>
        <td>Get a number of portal users</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#getuserbyid"><strong>getUserById</strong></a></td>
        <td><strong>GET</strong> /api/2.0/portal/users/{userId}</td>
        <td>Get a portal user</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#markgiftmessageasread"><strong>markGiftMessageAsRead</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/present/mark</td>
        <td>Mark a gift message as read</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#sendcongratulations"><strong>sendCongratulations</strong></a></td>
        <td><strong>POST</strong> /api/2.0/portal/sendcongratulations</td>
        <td>Send congratulations</td>
      </tr>
      <tr>
        <td><a href="docs/PortalUsersApi.md#updateinvitationlink"><strong>updateInvitationLink</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/portal/users/invitationlink</td>
        <td>Update an invitation link</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Rooms</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>RoomsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#addroomtags"><strong>addRoomTags</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/tags</td>
        <td>Attach tags to a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#archiveroom"><strong>archiveRoom</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/archive</td>
        <td>Archive a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#changeroomcover"><strong>changeRoomCover</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/cover</td>
        <td>Change the room cover</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroom"><strong>createRoom</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms</td>
        <td>Create a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomfromtemplate"><strong>createRoomFromTemplate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/fromtemplate</td>
        <td>Create a room from the template</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomlogo"><strong>createRoomLogo</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/logo</td>
        <td>Set the room logo</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomtag"><strong>createRoomTag</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/tags</td>
        <td>Create a room tag</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomtemplate"><strong>createRoomTemplate</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/roomtemplate</td>
        <td>Create a room template</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#createroomthirdparty"><strong>createRoomThirdParty</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/thirdparty/{id}</td>
        <td>Create a third-party room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deletecustomtags"><strong>deleteCustomTags</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/tags</td>
        <td>Delete the custom room tags</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deleteroom"><strong>deleteRoom</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/rooms/{id}</td>
        <td>Remove a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deleteroomlogo"><strong>deleteRoomLogo</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/rooms/{id}/logo</td>
        <td>Remove a room logo</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#deleteroomtags"><strong>deleteRoomTags</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/rooms/{id}/tags</td>
        <td>Detach tags from a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getexternaldbsyncstatus"><strong>getExternalDbSyncStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/externaldbsync</td>
        <td>Get external DB sync status</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getnewroomitems"><strong>getNewRoomItems</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/news</td>
        <td>Get new items in a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getpublicsettings"><strong>getPublicSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/roomtemplate/{id}/public</td>
        <td>Get room template public access</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomaifolder"><strong>getRoomAiFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/ai</td>
        <td>Get the skills folder of an Instructions room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomcovers"><strong>getRoomCovers</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/covers</td>
        <td>Get room cover gallery</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomcreatingstatus"><strong>getRoomCreatingStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/fromtemplate/status</td>
        <td>Get the room creation progress</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomindexexport"><strong>getRoomIndexExport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/indexexport</td>
        <td>Get the room index export</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroominfo"><strong>getRoomInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}</td>
        <td>Get room information</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomlinks"><strong>getRoomLinks</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/links</td>
        <td>Get the room links</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsecurityinfo"><strong>getRoomSecurityInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/share</td>
        <td>Get the room access rights</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomtagsinfo"><strong>getRoomTagsInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/tags</td>
        <td>Get available room tags</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomtemplatecreatingstatus"><strong>getRoomTemplateCreatingStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/roomtemplate/status</td>
        <td>Get room template creation status</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsfolder"><strong>getRoomsFolder</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms</td>
        <td>Get rooms</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsnewitems"><strong>getRoomsNewItems</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/news</td>
        <td>Get new items in all rooms</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#getroomsprimaryexternallink"><strong>getRoomsPrimaryExternalLink</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/link</td>
        <td>Get the room primary external link</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#hastaglinks"><strong>hasTagLinks</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/tags/{tagName}/haslinks</td>
        <td>Check room tag usage</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#pinroom"><strong>pinRoom</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/pin</td>
        <td>Pin a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#reorderroom"><strong>reorderRoom</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/reorder</td>
        <td>Reorder room contents</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#resendemailinvitations"><strong>resendEmailInvitations</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/resend</td>
        <td>Resend the room invitations</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#searchrooms"><strong>searchRooms</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/search</td>
        <td>Search the rooms by metadata</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#setpublicsettings"><strong>setPublicSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/roomtemplate/public</td>
        <td>Set room template public access</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#setroomlink"><strong>setRoomLink</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/links</td>
        <td>Set the room external or invitation link</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#setroomsecurity"><strong>setRoomSecurity</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/share</td>
        <td>Set the room access rights</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#startexternaldbsync"><strong>startExternalDbSync</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/externaldbsync</td>
        <td>Start external DB sync</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#startroomindexexport"><strong>startRoomIndexExport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/indexexport</td>
        <td>Start the room index export</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#terminateroomindexexport"><strong>terminateRoomIndexExport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/rooms/indexexport</td>
        <td>Terminate the room index export</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#unarchiveroom"><strong>unarchiveRoom</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/unarchive</td>
        <td>Unarchive a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#unpinroom"><strong>unpinRoom</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/unpin</td>
        <td>Unpin a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#updateroom"><strong>updateRoom</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}</td>
        <td>Update a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#updateroomtag"><strong>updateRoomTag</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/tags</td>
        <td>Rename a room tag</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsApi.md#uploadroomlogo"><strong>uploadRoomLogo</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/logos</td>
        <td>Upload a room logo image</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AIApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#createknowledgebasefromroom"><strong>createKnowledgeBaseFromRoom</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/knowledgebase</td>
        <td>Create knowledge base from a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getknowledgebasecreatingstatus"><strong>getKnowledgeBaseCreatingStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/knowledgebase/status</td>
        <td>Get the knowledge base creation progress</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getknowledgebasesourcesummary"><strong>getKnowledgeBaseSourceSummary</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/knowledgebase/summary</td>
        <td>Get the knowledge base source summary</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getprojectmodel"><strong>getProjectModel</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/model</td>
        <td>Get the AI agent model</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getprojectsources"><strong>getProjectSources</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/sources</td>
        <td>Get the AI agent sources</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getroomprojects"><strong>getRoomProjects</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/projects</td>
        <td>Get the AI agents of a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getroomskills"><strong>getRoomSkills</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/skills</td>
        <td>Get the skills of an AI room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getroomsskills"><strong>getRoomsSkills</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/skills</td>
        <td>Get the skills of skill sets</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getthreadartifacts"><strong>getThreadArtifacts</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/threads/{threadId}/artifacts</td>
        <td>Get the AI thread artifacts</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#getthreadattachments"><strong>getThreadAttachments</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/rooms/{id}/threads/{threadId}/attachments</td>
        <td>Get the AI thread attachments</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#linkprojectsources"><strong>linkProjectSources</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/rooms/{id}/sources</td>
        <td>Link sources to an AI agent</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#setprojectmodel"><strong>setProjectModel</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/rooms/{id}/model</td>
        <td>Set the AI agent model</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsAiApi.md#unlinkprojectsources"><strong>unlinkProjectSources</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/rooms/{id}/sources</td>
        <td>Unlink sources from an AI agent</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>GroupsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#addroomgroup"><strong>addRoomGroup</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/group</td>
        <td>Add a new room group</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#changeroomgroupicon"><strong>changeRoomGroupIcon</strong></a></td>
        <td><strong>POST</strong> /api/2.0/files/group/{id}/icon</td>
        <td>Change room group icon</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#deleteroomgroup"><strong>deleteRoomGroup</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/files/group/{id}</td>
        <td>Delete a room group</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#getroomgroupinfo"><strong>getRoomGroupInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/group/{id}</td>
        <td>Get room group info</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#getroomgroups"><strong>getRoomGroups</strong></a></td>
        <td><strong>GET</strong> /api/2.0/files/group</td>
        <td>List room groups</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsGroupsApi.md#updateroomgroup"><strong>updateRoomGroup</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/files/group/{id}</td>
        <td>Update room group</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>PrivacyRoomApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#deletekeys"><strong>deleteKeys</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/privacyroom/keys/{id}</td>
        <td>Delete an encryption key</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getroomcandidatekeys"><strong>getRoomCandidateKeys</strong></a></td>
        <td><strong>GET</strong> /api/2.0/privacyroom/{roomId}/access/candidates</td>
        <td>Get public keys of room invitees</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getroommissingfilekeys"><strong>getRoomMissingFileKeys</strong></a></td>
        <td><strong>GET</strong> /api/2.0/privacyroom/{roomId}/access/missing</td>
        <td>Get missing file keys of a room</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getuserkeys"><strong>getUserKeys</strong></a></td>
        <td><strong>GET</strong> /api/2.0/privacyroom/keys</td>
        <td>Get own encryption keys</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#getuserkeysforroom"><strong>getUserKeysForRoom</strong></a></td>
        <td><strong>GET</strong> /api/2.0/privacyroom/{roomId}/access</td>
        <td>Get private room access keys</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#replacekey"><strong>replaceKey</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/privacyroom/keys</td>
        <td>Rotate an encryption key</td>
      </tr>
      <tr>
        <td><a href="docs/RoomsPrivacyRoomApi.md#setkeys"><strong>setKeys</strong></a></td>
        <td><strong>POST</strong> /api/2.0/privacyroom/keys</td>
        <td>Create an encryption key</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Security</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AccessToDevToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAccessToDevToolsApi.md#settenantdevtoolsaccesssettings"><strong>setTenantDevToolsAccessSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/devtoolsaccess</td>
        <td>Set the Developer Tools access settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>ActiveConnectionsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#getallactiveconnections"><strong>getAllActiveConnections</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/activeconnections</td>
        <td>Get active connections</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutactiveconnection"><strong>logOutActiveConnection</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/security/activeconnections/logout/{loginEventId}</td>
        <td>Log out one connection</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutallactiveconnectionschangepassword"><strong>logOutAllActiveConnectionsChangePassword</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/security/activeconnections/logoutallchangepassword</td>
        <td>Log out and reset password</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutallactiveconnectionsforuser"><strong>logOutAllActiveConnectionsForUser</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/security/activeconnections/logoutall/{userId}</td>
        <td>Log out a user everywhere</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityActiveConnectionsApi.md#logoutallexceptthisconnection"><strong>logOutAllExceptThisConnection</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/security/activeconnections/logoutallexceptthis</td>
        <td>Log out other connections</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AuditTrailDataApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#createaudittrailreport"><strong>createAuditTrailReport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/security/audit/events/report</td>
        <td>Start audit trail report</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getauditeventsbyfilter"><strong>getAuditEventsByFilter</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/events/filter</td>
        <td>Get filtered audit events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getauditsettings"><strong>getAuditSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/settings/lifetime</td>
        <td>Get audit lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getaudittrailmappers"><strong>getAuditTrailMappers</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/mappers</td>
        <td>Get audit trail mappers</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getaudittrailreport"><strong>getAuditTrailReport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/events/report</td>
        <td>Get audit trail report status</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getaudittrailtypes"><strong>getAuditTrailTypes</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/types</td>
        <td>Get audit trail types</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#getlastauditevents"><strong>getLastAuditEvents</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/events/last</td>
        <td>Get recent audit events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#setauditsettings"><strong>setAuditSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/security/audit/settings/lifetime</td>
        <td>Set audit lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityAuditTrailDataApi.md#terminateaudittrailreport"><strong>terminateAuditTrailReport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/security/audit/events/report</td>
        <td>Terminate audit trail report</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>BannersVisibilityApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityBannersVisibilityApi.md#settenantbannersettings"><strong>setTenantBannerSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/banner</td>
        <td>Set the banners visibility</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>CSPApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityCspApi.md#configurecsp"><strong>configureCsp</strong></a></td>
        <td><strong>POST</strong> /api/2.0/security/csp</td>
        <td>Configure CSP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityCspApi.md#getcspsettings"><strong>getCspSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/csp</td>
        <td>Get CSP settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>FirebaseApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityFirebaseApi.md#docregisterpusnnotificationdevice"><strong>docRegisterPusnNotificationDevice</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/push/docregisterdevice</td>
        <td>Register a push device</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityFirebaseApi.md#subscribedocumentspushnotification"><strong>subscribeDocumentsPushNotification</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/push/docsubscribe</td>
        <td>Set push subscription</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>LoginHistoryApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#createloginhistoryreport"><strong>createLoginHistoryReport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/security/audit/login/report</td>
        <td>Start login history report</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#getlastloginevents"><strong>getLastLoginEvents</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/login/last</td>
        <td>Get recent login events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#getlogineventsbyfilter"><strong>getLoginEventsByFilter</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/login/filter</td>
        <td>Get filtered login events</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#getloginhistoryreport"><strong>getLoginHistoryReport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/audit/login/report</td>
        <td>Get login history report status</td>
      </tr>
      <tr>
        <td><a href="docs/SecurityLoginHistoryApi.md#terminateloginhistoryreport"><strong>terminateLoginHistoryReport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/security/audit/login/report</td>
        <td>Terminate login history report</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OAuth2Api</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecurityOAuth2Api.md#generatejwttoken"><strong>generateJwtToken</strong></a></td>
        <td><strong>GET</strong> /api/2.0/security/oauth2/token</td>
        <td>Generate JWT token</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SMTPSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySmtpSettingsApi.md#getsmtpoperationstatus"><strong>getSmtpOperationStatus</strong></a></td>
        <td><strong>GET</strong> /api/2.0/smtpsettings/smtp/test/status</td>
        <td>Get SMTP test status</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySmtpSettingsApi.md#getsmtpsettings"><strong>getSmtpSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/smtpsettings/smtp</td>
        <td>Get SMTP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySmtpSettingsApi.md#resetsmtpsettings"><strong>resetSmtpSettings</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/smtpsettings/smtp</td>
        <td>Reset SMTP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySmtpSettingsApi.md#savesmtpsettings"><strong>saveSmtpSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/smtpsettings/smtp</td>
        <td>Save SMTP settings</td>
      </tr>
      <tr>
        <td><a href="docs/SecuritySmtpSettingsApi.md#testsmtpsettings"><strong>testSmtpSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/smtpsettings/smtp/test</td>
        <td>Test SMTP settings</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>Settings</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>AccessToDevToolsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAccessToDevToolsApi.md#gettenantaccessdevtoolssettings"><strong>getTenantAccessDevToolsSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/devtoolsaccess</td>
        <td>Get the Developer Tools access settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>AuthorizationApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAuthorizationApi.md#getauthservices"><strong>getAuthServices</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/authservice</td>
        <td>Get the authorization services</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAuthorizationApi.md#saveauthkeys"><strong>saveAuthKeys</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/authservice</td>
        <td>Save the authorization keys</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsAuthorizationApi.md#testexternaldatabaseconnection"><strong>testExternalDatabaseConnection</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/authservice/externaldb/test</td>
        <td>Test external database connection</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>BannersVisibilityApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsBannersVisibilityApi.md#gettenantbannersettings"><strong>getTenantBannerSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/banner</td>
        <td>Get the banners visibility</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>CommonSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#closeadminhelper"><strong>closeAdminHelper</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/closeadminhelper</td>
        <td>Close the admin helper</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#completewizard"><strong>completeWizard</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/wizard/complete</td>
        <td>Complete the Wizard settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#configuredeeplink"><strong>configureDeepLink</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/deeplink</td>
        <td>Configure the deep link settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#deleteportalcolortheme"><strong>deletePortalColorTheme</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/colortheme</td>
        <td>Delete a color theme</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getdeeplinksettings"><strong>getDeepLinkSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/deeplink</td>
        <td>Get the deep link settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getpaymentsettings"><strong>getPaymentSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/payment</td>
        <td>Get the payment settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportalcolortheme"><strong>getPortalColorTheme</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/colortheme</td>
        <td>Get a color theme</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportalhostname"><strong>getPortalHostname</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/machine</td>
        <td>Get the portal hostname</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportallogo"><strong>getPortalLogo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/logo</td>
        <td>Get a portal logo</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getportalsettings"><strong>getPortalSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings</td>
        <td>Get the portal settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getsocketsettings"><strong>getSocketSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/socket</td>
        <td>Get the socket settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#getsupportedcultures"><strong>getSupportedCultures</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/cultures</td>
        <td>Get supported languages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#gettenantaiaccesssettings"><strong>getTenantAiAccessSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/ai-access</td>
        <td>Get the AI access settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#gettenantuserinvitationsettings"><strong>getTenantUserInvitationSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/invitationsettings</td>
        <td>Get the user invitation settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#gettimezones"><strong>getTimeZones</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/timezones</td>
        <td>Get time zones</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#savedefaultfolder"><strong>saveDefaultFolder</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/defaultfolder</td>
        <td>Set the default folder</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#savednssettings"><strong>saveDnsSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/dns</td>
        <td>Save the DNS settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#savemaildomainsettings"><strong>saveMailDomainSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/maildomainsettings</td>
        <td>Save the mail domain settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#saveportalcolortheme"><strong>savePortalColorTheme</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/colortheme</td>
        <td>Save a color theme</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#settenantaiaccesssettings"><strong>setTenantAiAccessSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/ai-access</td>
        <td>Set the AI access settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#updateemailactivationsettings"><strong>updateEmailActivationSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/emailactivation</td>
        <td>Update the email activation settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCommonSettingsApi.md#updateinvitationsettings"><strong>updateInvitationSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/invitationsettings</td>
        <td>Update the user invitation settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>CookiesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCookiesApi.md#getcookiesettings"><strong>getCookieSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/cookiesettings</td>
        <td>Get the cookie lifetime settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsCookiesApi.md#updatecookiesettings"><strong>updateCookieSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/cookiesettings</td>
        <td>Update the cookie lifetime settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>DocsCloudApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#calculatedevpack"><strong>calculateDevPack</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/docscloud/calculatedevpack</td>
        <td>Calculate the Docs Connect Dev Pack switch cost</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#createtenantquotareport"><strong>createTenantQuotaReport</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/docscloud/tenant/quota/report</td>
        <td>Start the Docs Connect quota report</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenant"><strong>getTenant</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/docscloud/tenant</td>
        <td>Get the Docs Connect tenant</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantconfig"><strong>getTenantConfig</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/docscloud/tenant/config</td>
        <td>Get the Docs Connect tenant configuration</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantinfo"><strong>getTenantInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/docscloud/tenant/info</td>
        <td>Get the Docs Connect tenant information</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantquota"><strong>getTenantQuota</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/docscloud/tenant/quota</td>
        <td>Get the Docs Connect tenant quota</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantquotareport"><strong>getTenantQuotaReport</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/docscloud/tenant/quota/report</td>
        <td>Get the Docs Connect quota report status</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#gettenantusage"><strong>getTenantUsage</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/docscloud/tenant/usage</td>
        <td>Get the Docs Connect tenant usage</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#startdocscloudtrial"><strong>startDocsCloudTrial</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/docscloud/trial</td>
        <td>Start the Docs Connect trial</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#switchtodevpack"><strong>switchToDevPack</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/docscloud/switchtodevpack</td>
        <td>Switch Docs Connect to Docs Connect Dev Pack</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#terminatetenantquotareport"><strong>terminateTenantQuotaReport</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/docscloud/tenant/quota/report</td>
        <td>Terminate the Docs Connect quota report</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsDocsCloudApi.md#updatetenantconfig"><strong>updateTenantConfig</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/docscloud/tenant/config</td>
        <td>Update the Docs Connect tenant configuration</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>EncryptionApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsEncryptionApi.md#getstorageencryptionprogress"><strong>getStorageEncryptionProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/encryption/progress</td>
        <td>Get the storage encryption progress</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsEncryptionApi.md#getstorageencryptionsettings"><strong>getStorageEncryptionSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/encryption/settings</td>
        <td>Get the storage encryption settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsEncryptionApi.md#startstorageencryption"><strong>startStorageEncryption</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/encryption/start</td>
        <td>Start the storage encryption</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>GreetingSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#getgreetingsettings"><strong>getGreetingSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/greetingsettings</td>
        <td>Get greeting settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#getisdefaultgreetingsettings"><strong>getIsDefaultGreetingSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/greetingsettings/isdefault</td>
        <td>Check the default greeting settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#restoregreetingsettings"><strong>restoreGreetingSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/greetingsettings/restore</td>
        <td>Restore the greeting settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsGreetingSettingsApi.md#savegreetingsettings"><strong>saveGreetingSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/greetingsettings</td>
        <td>Save the greeting settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>IPRestrictionsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIpRestrictionsApi.md#getiprestrictions"><strong>getIpRestrictions</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/iprestrictions</td>
        <td>Get IP restrictions</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIpRestrictionsApi.md#readiprestrictionssettings"><strong>readIpRestrictionsSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/iprestrictions/settings</td>
        <td>Get IP restriction settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIpRestrictionsApi.md#saveiprestrictions"><strong>saveIpRestrictions</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/iprestrictions</td>
        <td>Save IP restrictions</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsIpRestrictionsApi.md#updateiprestrictionssettings"><strong>updateIpRestrictionsSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/iprestrictions/settings</td>
        <td>Update IP restriction settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>LicenseApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#acceptlicense"><strong>acceptLicense</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/license/accept</td>
        <td>Activate a license</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#getislicenserequired"><strong>getIsLicenseRequired</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/license/required</td>
        <td>Check if a license is required</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#refreshlicense"><strong>refreshLicense</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/license/refresh</td>
        <td>Refresh the license</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLicenseApi.md#uploadlicense"><strong>uploadLicense</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/license</td>
        <td>Upload a license</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>LoginSettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLoginSettingsApi.md#getloginsettings"><strong>getLoginSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security/loginsettings</td>
        <td>Get login settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLoginSettingsApi.md#setdefaultloginsettings"><strong>setDefaultLoginSettings</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/security/loginsettings</td>
        <td>Reset login settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsLoginSettingsApi.md#updateloginsettings"><strong>updateLoginSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/security/loginsettings</td>
        <td>Update login settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>MessagesApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsMessagesApi.md#enableadminmessagesettings"><strong>enableAdminMessageSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/messagesettings</td>
        <td>Enable or disable administrator messages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsMessagesApi.md#sendadminmail"><strong>sendAdminMail</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/sendadmmail</td>
        <td>Send a message to the administrator</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsMessagesApi.md#sendjoininvitemail"><strong>sendJoinInviteMail</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/sendjoininvite</td>
        <td>Send an invitation email</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>NotificationsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#getnotificationchannels"><strong>getNotificationChannels</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/notification/channels</td>
        <td>Get notification channels</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#getnotificationsettings"><strong>getNotificationSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/notification/{type}</td>
        <td>Check notification availability</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#getroomsnotificationsettings"><strong>getRoomsNotificationSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/notification/rooms</td>
        <td>Get muted rooms</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#setnotificationsettings"><strong>setNotificationSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/notification</td>
        <td>Set notification status</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsNotificationsApi.md#setroomsnotificationstatus"><strong>setRoomsNotificationStatus</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/notification/rooms</td>
        <td>Mute or unmute a room</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>OwnerApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsOwnerApi.md#sendownerchangeinstructions"><strong>sendOwnerChangeInstructions</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/owner</td>
        <td>Start the portal owner change</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsOwnerApi.md#updateportalowner"><strong>updatePortalOwner</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/owner</td>
        <td>Confirm the portal owner change</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>QuotaApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#getuserquotasettings"><strong>getUserQuotaSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/userquotasettings</td>
        <td>Get the user quota settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#saveaiagentquotasettings"><strong>saveAiAgentQuotaSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/aiagentquotasettings</td>
        <td>Save the AI Agent quota settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#saveroomquotasettings"><strong>saveRoomQuotaSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/roomquotasettings</td>
        <td>Save the room quota settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsQuotaApi.md#settenantquotasettings"><strong>setTenantQuotaSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/tenantquotasettings</td>
        <td>Save the tenant quota settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>RebrandingApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#deleteadditionalwhitelabelsettings"><strong>deleteAdditionalWhiteLabelSettings</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/rebranding/additional</td>
        <td>Delete the additional white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#deletecompanywhitelabelsettings"><strong>deleteCompanyWhiteLabelSettings</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/rebranding/company</td>
        <td>Delete the company white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getadditionalwhitelabelsettings"><strong>getAdditionalWhiteLabelSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/rebranding/additional</td>
        <td>Get the additional white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getcompanywhitelabelsettings"><strong>getCompanyWhiteLabelSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/rebranding/company</td>
        <td>Get the company white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getenablewhitelabel"><strong>getEnableWhitelabel</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/enablewhitelabel</td>
        <td>Check the white label availability</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getisdefaultwhitelabellogotext"><strong>getIsDefaultWhiteLabelLogoText</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/whitelabel/logotext/isdefault</td>
        <td>Check the default logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getisdefaultwhitelabellogos"><strong>getIsDefaultWhiteLabelLogos</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/whitelabel/logos/isdefault</td>
        <td>Check the default white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getlicensordata"><strong>getLicensorData</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/companywhitelabel</td>
        <td>Get the licensor data</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getwhitelabellogotext"><strong>getWhiteLabelLogoText</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/whitelabel/logotext</td>
        <td>Get the white label logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#getwhitelabellogos"><strong>getWhiteLabelLogos</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/whitelabel/logos</td>
        <td>Get the white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#restorewhitelabellogotext"><strong>restoreWhiteLabelLogoText</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/whitelabel/logotext/restore</td>
        <td>Restore the white label logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#restorewhitelabellogos"><strong>restoreWhiteLabelLogos</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/whitelabel/logos/restore</td>
        <td>Restore the white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#saveadditionalwhitelabelsettings"><strong>saveAdditionalWhiteLabelSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/rebranding/additional</td>
        <td>Save the additional white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savecompanywhitelabelsettings"><strong>saveCompanyWhiteLabelSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/rebranding/company</td>
        <td>Save the company white label settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savewhitelabellogotext"><strong>saveWhiteLabelLogoText</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/whitelabel/logotext/save</td>
        <td>Save the white label logo text</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savewhitelabelsettings"><strong>saveWhiteLabelSettings</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/whitelabel/logos/save</td>
        <td>Save the white label logos</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsRebrandingApi.md#savewhitelabelsettingsfromfiles"><strong>saveWhiteLabelSettingsFromFiles</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/whitelabel/logos/savefromfiles</td>
        <td>Save the logos from files</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SecurityApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getenabledmodules"><strong>getEnabledModules</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security/modules</td>
        <td>Get enabled modules</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getisproductadministrator"><strong>getIsProductAdministrator</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security/administrator</td>
        <td>Check product administrator</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getpasswordsettings"><strong>getPasswordSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security/password</td>
        <td>Get password settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getproductadministrators"><strong>getProductAdministrators</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security/administrator/{productId}</td>
        <td>Get product administrators</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getwebitemsecurityinfo"><strong>getWebItemSecurityInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security/{id}</td>
        <td>Check module availability</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#getwebitemsettingssecurityinfo"><strong>getWebItemSettingsSecurityInfo</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/security</td>
        <td>Get module access settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#setaccesstowebitems"><strong>setAccessToWebItems</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/security/access</td>
        <td>Set access to modules in bulk</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#setproductadministrator"><strong>setProductAdministrator</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/security/administrator</td>
        <td>Set product administrator</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#setwebitemsecurity"><strong>setWebItemSecurity</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/security</td>
        <td>Set module access</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSecurityApi.md#updatepasswordsettings"><strong>updatePasswordSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/security/password</td>
        <td>Update password settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>SSOApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSsoApi.md#getdefaultssosettingsv2"><strong>getDefaultSsoSettingsV2</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/ssov2/default</td>
        <td>Get the default SSO settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSsoApi.md#getssosettingsv2"><strong>getSsoSettingsV2</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/ssov2</td>
        <td>Get the SSO settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSsoApi.md#getssosettingsv2constants"><strong>getSsoSettingsV2Constants</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/ssov2/constants</td>
        <td>Get the SSO settings constants</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSsoApi.md#resetssosettingsv2"><strong>resetSsoSettingsV2</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/ssov2</td>
        <td>Reset the SSO settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsSsoApi.md#savessosettingsv2"><strong>saveSsoSettingsV2</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/ssov2</td>
        <td>Save the SSO settings</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>StatisticsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStatisticsApi.md#getspaceusagestatistics"><strong>getSpaceUsageStatistics</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/statistics/spaceusage/{id}</td>
        <td>Get the space usage statistics</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>StorageApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getallbackupstorages"><strong>getAllBackupStorages</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/storage/backup</td>
        <td>Get the backup storages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getallcdnstorages"><strong>getAllCdnStorages</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/storage/cdn</td>
        <td>Get the CDN storages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getallstorages"><strong>getAllStorages</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/storage</td>
        <td>Get the portal storages</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getamazons3regions"><strong>getAmazonS3Regions</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/storage/s3/regions</td>
        <td>Get the Amazon S3 regions</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#getstorageprogress"><strong>getStorageProgress</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/storage/progress</td>
        <td>Get the storage migration progress</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#resetcdntodefault"><strong>resetCdnToDefault</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/storage/cdn</td>
        <td>Reset the CDN storage settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#resetstoragetodefault"><strong>resetStorageToDefault</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/storage</td>
        <td>Reset the storage settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#updatecdnstorage"><strong>updateCdnStorage</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/storage/cdn</td>
        <td>Update the CDN storage</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsStorageApi.md#updatestorage"><strong>updateStorage</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/storage</td>
        <td>Switch the portal storage</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>TelegramApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTelegramApi.md#checktelegram"><strong>checkTelegram</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/telegram/check</td>
        <td>Check the Telegram connection</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTelegramApi.md#linktelegram"><strong>linkTelegram</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/telegram/link</td>
        <td>Get the Telegram link</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTelegramApi.md#unlinktelegram"><strong>unlinkTelegram</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/telegram/link</td>
        <td>Unlink Telegram</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>TFASettingsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#gettfaappcodes"><strong>getTfaAppCodes</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/tfaappcodes</td>
        <td>Get the TFA backup codes</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#gettfaconfirmdata"><strong>getTfaConfirmData</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/tfaapp/confirm</td>
        <td>Get TFA confirmation data</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#gettfasettings"><strong>getTfaSettings</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/tfaapp</td>
        <td>Get the TFA settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#tfaappgeneratesetupcode"><strong>tfaAppGenerateSetupCode</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/tfaapp/setup</td>
        <td>Generate the TFA setup code</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#tfavalidateauthcode"><strong>tfaValidateAuthCode</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/tfaapp/validate</td>
        <td>Validate the TFA code</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#unlinktfaapp"><strong>unlinkTfaApp</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/tfaappnewapp</td>
        <td>Unlink the TFA application</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#updatetfaappcodes"><strong>updateTfaAppCodes</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/tfaappnewcodes</td>
        <td>Regenerate the TFA backup codes</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#updatetfasettings"><strong>updateTfaSettings</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/tfaapp</td>
        <td>Update the TFA settings</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsTfaSettingsApi.md#updatetfasettingslink"><strong>updateTfaSettingsLink</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/tfaappwithlink</td>
        <td>Update TFA settings with a link</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>WebhooksApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#createwebhook"><strong>createWebhook</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/webhook</td>
        <td>Create a webhook</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#enablewebhook"><strong>enableWebhook</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/webhook/enable</td>
        <td>Switch a webhook on or off</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#gettenantwebhooks"><strong>getTenantWebhooks</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/webhook</td>
        <td>Get the portal webhooks</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#getwebhooktriggers"><strong>getWebhookTriggers</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/webhook/triggers</td>
        <td>Get the webhook triggers</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#getwebhookslogs"><strong>getWebhooksLogs</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/webhooks/log</td>
        <td>Get the webhook delivery log</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#removewebhook"><strong>removeWebhook</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/webhook/{id}</td>
        <td>Remove a webhook</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#retrywebhook"><strong>retryWebhook</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/webhook/{id}/retry</td>
        <td>Retry a webhook delivery</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#retrywebhooks"><strong>retryWebhooks</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/webhook/retry</td>
        <td>Retry webhook deliveries</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebhooksApi.md#updatewebhook"><strong>updateWebhook</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/webhook</td>
        <td>Update a webhook</td>
      </tr>
    <tr>
        <td colspan="3" style="text-align: center;"><strong>WebpluginsApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#addwebpluginfromfile"><strong>addWebPluginFromFile</strong></a></td>
        <td><strong>POST</strong> /api/2.0/settings/webplugins</td>
        <td>Add a web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#deletememberwebplugin"><strong>deleteMemberWebPlugin</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/personalwebplugins/plugins/{userId}/{name}</td>
        <td>Delete a member's web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#deletewebplugin"><strong>deleteWebPlugin</strong></a></td>
        <td><strong>DELETE</strong> /api/2.0/settings/webplugins/{name}</td>
        <td>Delete a web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#getmemberswebplugins"><strong>getMembersWebPlugins</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/personalwebplugins/plugins</td>
        <td>List members' web plugins</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#getwebplugin"><strong>getWebPlugin</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/webplugins/{name}</td>
        <td>Get a web plugin by name</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#getwebplugins"><strong>getWebPlugins</strong></a></td>
        <td><strong>GET</strong> /api/2.0/settings/webplugins</td>
        <td>Get web plugins</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#refreshwebplugin"><strong>refreshWebPlugin</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/webplugins/{name}/refresh</td>
        <td>Refresh a web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#setmemberwebplugin"><strong>setMemberWebPlugin</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/personalwebplugins/plugins/{userId}/{name}</td>
        <td>Switch a member's web plugin</td>
      </tr>
      <tr>
        <td><a href="docs/SettingsWebpluginsApi.md#updatewebplugin"><strong>updateWebPlugin</strong></a></td>
        <td><strong>PUT</strong> /api/2.0/settings/webplugins/{name}</td>
        <td>Update a web plugin</td>
      </tr>
    </tbody>
  </table>

</details>
<details>
  <summary>ThirdParty</summary>

  <table>
    <tbody>
      <tr>
        <th>Method</th>
        <th>HTTP request</th>
        <th>Description</th>
      </tr>
      <tr>
        <td colspan="3" style="text-align: center;"><strong>ThirdPartyApi</strong></td>
      </tr>
      <tr>
        <td><a href="docs/ThirdPartyApi.md#getthirdpartycode"><strong>getThirdPartyCode</strong></a></td>
        <td><strong>GET</strong> /api/2.0/thirdparty/{provider}</td>
        <td>Get provider consent URL</td>
      </tr>
    </tbody>
  </table>

</details>

## Documentation for Models

<details><summary>Models list</summary>

 - [org.openapitools.client.model.AccessRequestKeyDto](docs/AccessRequestKeyDto.md)
 - [org.openapitools.client.model.AccountEntryArrayWrapper](docs/AccountEntryArrayWrapper.md)
 - [org.openapitools.client.model.AccountEntryDto](docs/AccountEntryDto.md)
 - [org.openapitools.client.model.AccountInfoArrayWrapper](docs/AccountInfoArrayWrapper.md)
 - [org.openapitools.client.model.AccountInfoDto](docs/AccountInfoDto.md)
 - [org.openapitools.client.model.AccountLoginType](docs/AccountLoginType.md)
 - [org.openapitools.client.model.AccountSearchArea](docs/AccountSearchArea.md)
 - [org.openapitools.client.model.AceShortArrayWrapper](docs/AceShortArrayWrapper.md)
 - [org.openapitools.client.model.AceShortDto](docs/AceShortDto.md)
 - [org.openapitools.client.model.ActionLinkActionRequest](docs/ActionLinkActionRequest.md)
 - [org.openapitools.client.model.ActionLinkRequest](docs/ActionLinkRequest.md)
 - [org.openapitools.client.model.ActionType](docs/ActionType.md)
 - [org.openapitools.client.model.ActiveConnectionsDto](docs/ActiveConnectionsDto.md)
 - [org.openapitools.client.model.ActiveConnectionsItemDto](docs/ActiveConnectionsItemDto.md)
 - [org.openapitools.client.model.ActiveConnectionsWrapper](docs/ActiveConnectionsWrapper.md)
 - [org.openapitools.client.model.ActiveServiceArrayWrapper](docs/ActiveServiceArrayWrapper.md)
 - [org.openapitools.client.model.ActiveServiceDto](docs/ActiveServiceDto.md)
 - [org.openapitools.client.model.AdditionalResourcesDto](docs/AdditionalResourcesDto.md)
 - [org.openapitools.client.model.AdditionalResourcesWrapper](docs/AdditionalResourcesWrapper.md)
 - [org.openapitools.client.model.AdditionalWhiteLabelSettingsDto](docs/AdditionalWhiteLabelSettingsDto.md)
 - [org.openapitools.client.model.AdditionalWhiteLabelSettingsRequestDto](docs/AdditionalWhiteLabelSettingsRequestDto.md)
 - [org.openapitools.client.model.AdditionalWhiteLabelSettingsWrapper](docs/AdditionalWhiteLabelSettingsWrapper.md)
 - [org.openapitools.client.model.AdminMessageBaseSettingsRequestDto](docs/AdminMessageBaseSettingsRequestDto.md)
 - [org.openapitools.client.model.AdminMessageSettingsRequestDto](docs/AdminMessageSettingsRequestDto.md)
 - [org.openapitools.client.model.AiActionArgs](docs/AiActionArgs.md)
 - [org.openapitools.client.model.AiActionArgsPrompt](docs/AiActionArgsPrompt.md)
 - [org.openapitools.client.model.AiActionType](docs/AiActionType.md)
 - [org.openapitools.client.model.AiApproveToolCallRequest](docs/AiApproveToolCallRequest.md)
 - [org.openapitools.client.model.AiAssignmentMutationResult](docs/AiAssignmentMutationResult.md)
 - [org.openapitools.client.model.AiAssignmentsAssignRequest](docs/AiAssignmentsAssignRequest.md)
 - [org.openapitools.client.model.AiAssignmentsCascadeProfileDeleteRequest](docs/AiAssignmentsCascadeProfileDeleteRequest.md)
 - [org.openapitools.client.model.AiAssignmentsExpanded](docs/AiAssignmentsExpanded.md)
 - [org.openapitools.client.model.AiAssignmentsGetAllAssignments200Response](docs/AiAssignmentsGetAllAssignments200Response.md)
 - [org.openapitools.client.model.AiAttachment](docs/AiAttachment.md)
 - [org.openapitools.client.model.AiAttachmentFormKeysInner](docs/AiAttachmentFormKeysInner.md)
 - [org.openapitools.client.model.AiAttachmentsLinkToMessageRequest](docs/AiAttachmentsLinkToMessageRequest.md)
 - [org.openapitools.client.model.AiAttachmentsSaveFileRequest](docs/AiAttachmentsSaveFileRequest.md)
 - [org.openapitools.client.model.AiAttachmentsSaveFileRequestInput](docs/AiAttachmentsSaveFileRequestInput.md)
 - [org.openapitools.client.model.AiAttachmentsSaveFilesManyRequest](docs/AiAttachmentsSaveFilesManyRequest.md)
 - [org.openapitools.client.model.AiBuiltinProviderType](docs/AiBuiltinProviderType.md)
 - [org.openapitools.client.model.AiBulkAssignmentResult](docs/AiBulkAssignmentResult.md)
 - [org.openapitools.client.model.AiBulkAssignmentResultErrorsInner](docs/AiBulkAssignmentResultErrorsInner.md)
 - [org.openapitools.client.model.AiByokKey](docs/AiByokKey.md)
 - [org.openapitools.client.model.AiByokKeyInput](docs/AiByokKeyInput.md)
 - [org.openapitools.client.model.AiByokModel](docs/AiByokModel.md)
 - [org.openapitools.client.model.AiByokProvider](docs/AiByokProvider.md)
 - [org.openapitools.client.model.AiChatErrorPayload](docs/AiChatErrorPayload.md)
 - [org.openapitools.client.model.AiChatEvent](docs/AiChatEvent.md)
 - [org.openapitools.client.model.AiChatPriceDto](docs/AiChatPriceDto.md)
 - [org.openapitools.client.model.AiChatToolPermissionMode](docs/AiChatToolPermissionMode.md)
 - [org.openapitools.client.model.AiChatToolPrefsScope](docs/AiChatToolPrefsScope.md)
 - [org.openapitools.client.model.AiConfigDto](docs/AiConfigDto.md)
 - [org.openapitools.client.model.AiContextFolder](docs/AiContextFolder.md)
 - [org.openapitools.client.model.AiContextRoom](docs/AiContextRoom.md)
 - [org.openapitools.client.model.AiContextRoomKind](docs/AiContextRoomKind.md)
 - [org.openapitools.client.model.AiContextRoomRef](docs/AiContextRoomRef.md)
 - [org.openapitools.client.model.AiCreateProfileInput](docs/AiCreateProfileInput.md)
 - [org.openapitools.client.model.AiCreatePromptInput](docs/AiCreatePromptInput.md)
 - [org.openapitools.client.model.AiDocspaceProfile](docs/AiDocspaceProfile.md)
 - [org.openapitools.client.model.AiEditorToolsCall200Response](docs/AiEditorToolsCall200Response.md)
 - [org.openapitools.client.model.AiEditorToolsCallRequest](docs/AiEditorToolsCallRequest.md)
 - [org.openapitools.client.model.AiEditorToolsCallRequestKnowledgeRoomIdsInner](docs/AiEditorToolsCallRequestKnowledgeRoomIdsInner.md)
 - [org.openapitools.client.model.AiEditorToolsList200Response](docs/AiEditorToolsList200Response.md)
 - [org.openapitools.client.model.AiEditorToolsList200ResponseToolsInner](docs/AiEditorToolsList200ResponseToolsInner.md)
 - [org.openapitools.client.model.AiEmbeddingPriceDto](docs/AiEmbeddingPriceDto.md)
 - [org.openapitools.client.model.AiEmbeddingProviderType](docs/AiEmbeddingProviderType.md)
 - [org.openapitools.client.model.AiEntryMetadata](docs/AiEntryMetadata.md)
 - [org.openapitools.client.model.AiEntryMetadataCustomFieldsInner](docs/AiEntryMetadataCustomFieldsInner.md)
 - [org.openapitools.client.model.AiEntryMetadataField](docs/AiEntryMetadataField.md)
 - [org.openapitools.client.model.AiEntryMetadataFieldOptionsInner](docs/AiEntryMetadataFieldOptionsInner.md)
 - [org.openapitools.client.model.AiEntryMetadataTemplatesInner](docs/AiEntryMetadataTemplatesInner.md)
 - [org.openapitools.client.model.AiEntryPricingDtoAiChatPriceDto](docs/AiEntryPricingDtoAiChatPriceDto.md)
 - [org.openapitools.client.model.AiEntryPricingDtoAiEmbeddingPriceDto](docs/AiEntryPricingDtoAiEmbeddingPriceDto.md)
 - [org.openapitools.client.model.AiEntryPricingDtoAiImagePriceDto](docs/AiEntryPricingDtoAiImagePriceDto.md)
 - [org.openapitools.client.model.AiEntryPricingDtoDecimal](docs/AiEntryPricingDtoDecimal.md)
 - [org.openapitools.client.model.AiErrorCode](docs/AiErrorCode.md)
 - [org.openapitools.client.model.AiErrorData](docs/AiErrorData.md)
 - [org.openapitools.client.model.AiErrorResponse](docs/AiErrorResponse.md)
 - [org.openapitools.client.model.AiExportTextToDocx202Response](docs/AiExportTextToDocx202Response.md)
 - [org.openapitools.client.model.AiExportTextToDocxRequest](docs/AiExportTextToDocxRequest.md)
 - [org.openapitools.client.model.AiExportTextToDocxRequestFolderId](docs/AiExportTextToDocxRequestFolderId.md)
 - [org.openapitools.client.model.AiFolderContextRef](docs/AiFolderContextRef.md)
 - [org.openapitools.client.model.AiFolderMutationResult](docs/AiFolderMutationResult.md)
 - [org.openapitools.client.model.AiImagePriceDto](docs/AiImagePriceDto.md)
 - [org.openapitools.client.model.AiImportError](docs/AiImportError.md)
 - [org.openapitools.client.model.AiImportMode](docs/AiImportMode.md)
 - [org.openapitools.client.model.AiImportResult](docs/AiImportResult.md)
 - [org.openapitools.client.model.AiImportResultImported](docs/AiImportResultImported.md)
 - [org.openapitools.client.model.AiKnowledgeRoomRef](docs/AiKnowledgeRoomRef.md)
 - [org.openapitools.client.model.AiMCPItem](docs/AiMCPItem.md)
 - [org.openapitools.client.model.AiMetaFill200Response](docs/AiMetaFill200Response.md)
 - [org.openapitools.client.model.AiMetaFill200ResponseFilledInner](docs/AiMetaFill200ResponseFilledInner.md)
 - [org.openapitools.client.model.AiMetaFill200ResponseFilledInnerValue](docs/AiMetaFill200ResponseFilledInnerValue.md)
 - [org.openapitools.client.model.AiMetaFill200ResponseSourcesInner](docs/AiMetaFill200ResponseSourcesInner.md)
 - [org.openapitools.client.model.AiMetaFill200ResponseUnresolvedInner](docs/AiMetaFill200ResponseUnresolvedInner.md)
 - [org.openapitools.client.model.AiMetaFillRequest](docs/AiMetaFillRequest.md)
 - [org.openapitools.client.model.AiMetaGenerate200Response](docs/AiMetaGenerate200Response.md)
 - [org.openapitools.client.model.AiMetaGenerate200ResponseFieldsInner](docs/AiMetaGenerate200ResponseFieldsInner.md)
 - [org.openapitools.client.model.AiMetaGenerate200ResponseSkippedInner](docs/AiMetaGenerate200ResponseSkippedInner.md)
 - [org.openapitools.client.model.AiMetaGenerate200ResponseSourcesInner](docs/AiMetaGenerate200ResponseSourcesInner.md)
 - [org.openapitools.client.model.AiMetaGenerate402Response](docs/AiMetaGenerate402Response.md)
 - [org.openapitools.client.model.AiMetaGenerate422Response](docs/AiMetaGenerate422Response.md)
 - [org.openapitools.client.model.AiMetaGenerate422ResponseAnyOf](docs/AiMetaGenerate422ResponseAnyOf.md)
 - [org.openapitools.client.model.AiMetaGenerate422ResponseAnyOfSkippedInner](docs/AiMetaGenerate422ResponseAnyOfSkippedInner.md)
 - [org.openapitools.client.model.AiMetaGenerate502Response](docs/AiMetaGenerate502Response.md)
 - [org.openapitools.client.model.AiMetaGenerateRequest](docs/AiMetaGenerateRequest.md)
 - [org.openapitools.client.model.AiMetaGenerateRequestId](docs/AiMetaGenerateRequestId.md)
 - [org.openapitools.client.model.AiMetadataValue](docs/AiMetadataValue.md)
 - [org.openapitools.client.model.AiModel](docs/AiModel.md)
 - [org.openapitools.client.model.AiOpenAIChatCompletionChunk](docs/AiOpenAIChatCompletionChunk.md)
 - [org.openapitools.client.model.AiOpenAIChoiceDelta](docs/AiOpenAIChoiceDelta.md)
 - [org.openapitools.client.model.AiOpenAIChunkChoice](docs/AiOpenAIChunkChoice.md)
 - [org.openapitools.client.model.AiOpenAIFinishReason](docs/AiOpenAIFinishReason.md)
 - [org.openapitools.client.model.AiOpenAIStreamChunk](docs/AiOpenAIStreamChunk.md)
 - [org.openapitools.client.model.AiOpenAIStreamError](docs/AiOpenAIStreamError.md)
 - [org.openapitools.client.model.AiOpenAIStreamErrorError](docs/AiOpenAIStreamErrorError.md)
 - [org.openapitools.client.model.AiOpenAIToolCallDelta](docs/AiOpenAIToolCallDelta.md)
 - [org.openapitools.client.model.AiOpenAIToolCallDeltaFunction](docs/AiOpenAIToolCallDeltaFunction.md)
 - [org.openapitools.client.model.AiOpenOrCreateResult](docs/AiOpenOrCreateResult.md)
 - [org.openapitools.client.model.AiOpenaiChatCompletions400Response](docs/AiOpenaiChatCompletions400Response.md)
 - [org.openapitools.client.model.AiOpenaiChatCompletions400ResponseError](docs/AiOpenaiChatCompletions400ResponseError.md)
 - [org.openapitools.client.model.AiOpenaiImagesGenerations403Response](docs/AiOpenaiImagesGenerations403Response.md)
 - [org.openapitools.client.model.AiOpenaiImagesGenerations403ResponseError](docs/AiOpenaiImagesGenerations403ResponseError.md)
 - [org.openapitools.client.model.AiPreferencesSetDeepModeRequest](docs/AiPreferencesSetDeepModeRequest.md)
 - [org.openapitools.client.model.AiPreferencesSetReasoningLevelRequest](docs/AiPreferencesSetReasoningLevelRequest.md)
 - [org.openapitools.client.model.AiPreferencesSetToolPermissionModeRequest](docs/AiPreferencesSetToolPermissionModeRequest.md)
 - [org.openapitools.client.model.AiPriceCurrencyDto](docs/AiPriceCurrencyDto.md)
 - [org.openapitools.client.model.AiPricesDto](docs/AiPricesDto.md)
 - [org.openapitools.client.model.AiPricesWrapper](docs/AiPricesWrapper.md)
 - [org.openapitools.client.model.AiProfile](docs/AiProfile.md)
 - [org.openapitools.client.model.AiProfileMutationResult](docs/AiProfileMutationResult.md)
 - [org.openapitools.client.model.AiProfilesCreate400Response](docs/AiProfilesCreate400Response.md)
 - [org.openapitools.client.model.AiProfilesGetById200Response](docs/AiProfilesGetById200Response.md)
 - [org.openapitools.client.model.AiProfilesListProviderModels400Response](docs/AiProfilesListProviderModels400Response.md)
 - [org.openapitools.client.model.AiProfilesListProviderModels400ResponseAnyOf](docs/AiProfilesListProviderModels400ResponseAnyOf.md)
 - [org.openapitools.client.model.AiProfilesListProviderModelsRequest](docs/AiProfilesListProviderModelsRequest.md)
 - [org.openapitools.client.model.AiProfilesTestConnection200Response](docs/AiProfilesTestConnection200Response.md)
 - [org.openapitools.client.model.AiProfilesTestConnection200ResponseAnyOf](docs/AiProfilesTestConnection200ResponseAnyOf.md)
 - [org.openapitools.client.model.AiProjectModelDto](docs/AiProjectModelDto.md)
 - [org.openapitools.client.model.AiProjectModelWrapper](docs/AiProjectModelWrapper.md)
 - [org.openapitools.client.model.AiProjectSourceDto](docs/AiProjectSourceDto.md)
 - [org.openapitools.client.model.AiProjectSourcesDto](docs/AiProjectSourcesDto.md)
 - [org.openapitools.client.model.AiProjectSourcesWrapper](docs/AiProjectSourcesWrapper.md)
 - [org.openapitools.client.model.AiPrompt](docs/AiPrompt.md)
 - [org.openapitools.client.model.AiPromptBundle](docs/AiPromptBundle.md)
 - [org.openapitools.client.model.AiPromptFolder](docs/AiPromptFolder.md)
 - [org.openapitools.client.model.AiPromptMutationResult](docs/AiPromptMutationResult.md)
 - [org.openapitools.client.model.AiPromptsCreate400Response](docs/AiPromptsCreate400Response.md)
 - [org.openapitools.client.model.AiPromptsCreateFolder400Response](docs/AiPromptsCreateFolder400Response.md)
 - [org.openapitools.client.model.AiPromptsImportBundle400Response](docs/AiPromptsImportBundle400Response.md)
 - [org.openapitools.client.model.AiPromptsImportBundleRequest](docs/AiPromptsImportBundleRequest.md)
 - [org.openapitools.client.model.AiPromptsImportBundleRequestOptions](docs/AiPromptsImportBundleRequestOptions.md)
 - [org.openapitools.client.model.AiPromptsMoveRequest](docs/AiPromptsMoveRequest.md)
 - [org.openapitools.client.model.AiPromptsRenameFolderRequest](docs/AiPromptsRenameFolderRequest.md)
 - [org.openapitools.client.model.AiPromptsUpdateRequest](docs/AiPromptsUpdateRequest.md)
 - [org.openapitools.client.model.AiPromptsUpdateRequestUpdates](docs/AiPromptsUpdateRequestUpdates.md)
 - [org.openapitools.client.model.AiProvider](docs/AiProvider.md)
 - [org.openapitools.client.model.AiProviderType](docs/AiProviderType.md)
 - [org.openapitools.client.model.AiQueueMessages200Response](docs/AiQueueMessages200Response.md)
 - [org.openapitools.client.model.AiQueueMessagesRequest](docs/AiQueueMessagesRequest.md)
 - [org.openapitools.client.model.AiQueueMessagesRequestMessagesInner](docs/AiQueueMessagesRequestMessagesInner.md)
 - [org.openapitools.client.model.AiReasoningDepth](docs/AiReasoningDepth.md)
 - [org.openapitools.client.model.AiReasoningLevel](docs/AiReasoningLevel.md)
 - [org.openapitools.client.model.AiReasoningSupport](docs/AiReasoningSupport.md)
 - [org.openapitools.client.model.AiRegenerateStreamRequest](docs/AiRegenerateStreamRequest.md)
 - [org.openapitools.client.model.AiResolvedAssignment](docs/AiResolvedAssignment.md)
 - [org.openapitools.client.model.AiRoomProjectArrayWrapper](docs/AiRoomProjectArrayWrapper.md)
 - [org.openapitools.client.model.AiRoomProjectDto](docs/AiRoomProjectDto.md)
 - [org.openapitools.client.model.AiRoomSkill](docs/AiRoomSkill.md)
 - [org.openapitools.client.model.AiSend409Response](docs/AiSend409Response.md)
 - [org.openapitools.client.model.AiSendCustomRequest](docs/AiSendCustomRequest.md)
 - [org.openapitools.client.model.AiSendRequest](docs/AiSendRequest.md)
 - [org.openapitools.client.model.AiSendStreamBody](docs/AiSendStreamBody.md)
 - [org.openapitools.client.model.AiSendWithStream200Response](docs/AiSendWithStream200Response.md)
 - [org.openapitools.client.model.AiSettingsDto](docs/AiSettingsDto.md)
 - [org.openapitools.client.model.AiSettingsGetDocumentAgent200Response](docs/AiSettingsGetDocumentAgent200Response.md)
 - [org.openapitools.client.model.AiSettingsGetPluginAgent200Response](docs/AiSettingsGetPluginAgent200Response.md)
 - [org.openapitools.client.model.AiSettingsSetDocumentAgent200Response](docs/AiSettingsSetDocumentAgent200Response.md)
 - [org.openapitools.client.model.AiSettingsWrapper](docs/AiSettingsWrapper.md)
 - [org.openapitools.client.model.AiSkillDto](docs/AiSkillDto.md)
 - [org.openapitools.client.model.AiSkillsCreate200Response](docs/AiSkillsCreate200Response.md)
 - [org.openapitools.client.model.AiSkillsCreateRequest](docs/AiSkillsCreateRequest.md)
 - [org.openapitools.client.model.AiSkillsCreateRequestDestId](docs/AiSkillsCreateRequestDestId.md)
 - [org.openapitools.client.model.AiSkillsDto](docs/AiSkillsDto.md)
 - [org.openapitools.client.model.AiSkillsGenerate200Response](docs/AiSkillsGenerate200Response.md)
 - [org.openapitools.client.model.AiSkillsGenerateRequest](docs/AiSkillsGenerateRequest.md)
 - [org.openapitools.client.model.AiSkillsGenerateRequestDestId](docs/AiSkillsGenerateRequestDestId.md)
 - [org.openapitools.client.model.AiSkillsRoomDto](docs/AiSkillsRoomDto.md)
 - [org.openapitools.client.model.AiSkillsWrapper](docs/AiSkillsWrapper.md)
 - [org.openapitools.client.model.AiStreamErrorEvent](docs/AiStreamErrorEvent.md)
 - [org.openapitools.client.model.AiSuccessResponse](docs/AiSuccessResponse.md)
 - [org.openapitools.client.model.AiSuggestedQuestion](docs/AiSuggestedQuestion.md)
 - [org.openapitools.client.model.AiSuggestedQuestionsResult](docs/AiSuggestedQuestionsResult.md)
 - [org.openapitools.client.model.AiSummaryDto](docs/AiSummaryDto.md)
 - [org.openapitools.client.model.AiSummaryModelDto](docs/AiSummaryModelDto.md)
 - [org.openapitools.client.model.AiSummaryRoomDto](docs/AiSummaryRoomDto.md)
 - [org.openapitools.client.model.AiTemplatesInstall200Response](docs/AiTemplatesInstall200Response.md)
 - [org.openapitools.client.model.AiTemplatesInstall200ResponseSkillSetsInner](docs/AiTemplatesInstall200ResponseSkillSetsInner.md)
 - [org.openapitools.client.model.AiTemplatesInstall400Response](docs/AiTemplatesInstall400Response.md)
 - [org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOf](docs/AiTemplatesInstall400ResponseAnyOf.md)
 - [org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOfAgent](docs/AiTemplatesInstall400ResponseAnyOfAgent.md)
 - [org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOfSkillSetsInner](docs/AiTemplatesInstall400ResponseAnyOfSkillSetsInner.md)
 - [org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOfUnconfirmed](docs/AiTemplatesInstall400ResponseAnyOfUnconfirmed.md)
 - [org.openapitools.client.model.AiTemplatesInstallRequest](docs/AiTemplatesInstallRequest.md)
 - [org.openapitools.client.model.AiTemplatesList200Response](docs/AiTemplatesList200Response.md)
 - [org.openapitools.client.model.AiTemplatesList200ResponseAgentsInner](docs/AiTemplatesList200ResponseAgentsInner.md)
 - [org.openapitools.client.model.AiTemplatesList200ResponseSkillSetsInner](docs/AiTemplatesList200ResponseSkillSetsInner.md)
 - [org.openapitools.client.model.AiThread](docs/AiThread.md)
 - [org.openapitools.client.model.AiThreadMessageLike](docs/AiThreadMessageLike.md)
 - [org.openapitools.client.model.AiThreadMessageLikeContent](docs/AiThreadMessageLikeContent.md)
 - [org.openapitools.client.model.AiThreadMessageLikeContentAnyOfInner](docs/AiThreadMessageLikeContentAnyOfInner.md)
 - [org.openapitools.client.model.AiThreadMessageLikeContentAnyOfInnerAudio](docs/AiThreadMessageLikeContentAnyOfInnerAudio.md)
 - [org.openapitools.client.model.AiThreadMessageLikeContentAnyOfInnerInterrupt](docs/AiThreadMessageLikeContentAnyOfInnerInterrupt.md)
 - [org.openapitools.client.model.AiThreadMessageLikeStatus](docs/AiThreadMessageLikeStatus.md)
 - [org.openapitools.client.model.AiThreadsAppendUserMessage200Response](docs/AiThreadsAppendUserMessage200Response.md)
 - [org.openapitools.client.model.AiThreadsAppendUserMessageRequest](docs/AiThreadsAppendUserMessageRequest.md)
 - [org.openapitools.client.model.AiThreadsCreateRequest](docs/AiThreadsCreateRequest.md)
 - [org.openapitools.client.model.AiThreadsOpenOrCreateRequest](docs/AiThreadsOpenOrCreateRequest.md)
 - [org.openapitools.client.model.AiThreadsOpenOrCreateRequestEntityMeta](docs/AiThreadsOpenOrCreateRequestEntityMeta.md)
 - [org.openapitools.client.model.AiThreadsRegenerateTitle200Response](docs/AiThreadsRegenerateTitle200Response.md)
 - [org.openapitools.client.model.AiThreadsRegenerateTitleRequest](docs/AiThreadsRegenerateTitleRequest.md)
 - [org.openapitools.client.model.AiThreadsRenameRequest](docs/AiThreadsRenameRequest.md)
 - [org.openapitools.client.model.AiThreadsTouchRequest](docs/AiThreadsTouchRequest.md)
 - [org.openapitools.client.model.AiThreadsUpdateMessageRequest](docs/AiThreadsUpdateMessageRequest.md)
 - [org.openapitools.client.model.AiToolAnnotations](docs/AiToolAnnotations.md)
 - [org.openapitools.client.model.AiToolCallData](docs/AiToolCallData.md)
 - [org.openapitools.client.model.AiToolPermissionMode](docs/AiToolPermissionMode.md)
 - [org.openapitools.client.model.AiToolPermissionModeDto](docs/AiToolPermissionModeDto.md)
 - [org.openapitools.client.model.AiToolPermissionModeWrapper](docs/AiToolPermissionModeWrapper.md)
 - [org.openapitools.client.model.AiToolsAddCustomServerRequest](docs/AiToolsAddCustomServerRequest.md)
 - [org.openapitools.client.model.AiToolsBulkResult](docs/AiToolsBulkResult.md)
 - [org.openapitools.client.model.AiToolsBulkResultErrorsInner](docs/AiToolsBulkResultErrorsInner.md)
 - [org.openapitools.client.model.AiToolsListSystemTools200Response](docs/AiToolsListSystemTools200Response.md)
 - [org.openapitools.client.model.AiToolsMutationResult](docs/AiToolsMutationResult.md)
 - [org.openapitools.client.model.AiToolsRemoveCustomServerRequest](docs/AiToolsRemoveCustomServerRequest.md)
 - [org.openapitools.client.model.AiToolsReplaceAllCustomServersRequest](docs/AiToolsReplaceAllCustomServersRequest.md)
 - [org.openapitools.client.model.AiToolsSetAllowAlwaysRequest](docs/AiToolsSetAllowAlwaysRequest.md)
 - [org.openapitools.client.model.AiToolsSetDisabledRequest](docs/AiToolsSetDisabledRequest.md)
 - [org.openapitools.client.model.AiToolsUpdateCustomServerRequest](docs/AiToolsUpdateCustomServerRequest.md)
 - [org.openapitools.client.model.AiUserSettingsDto](docs/AiUserSettingsDto.md)
 - [org.openapitools.client.model.AiUserSettingsWrapper](docs/AiUserSettingsWrapper.md)
 - [org.openapitools.client.model.AiVectorizationSettingsDto](docs/AiVectorizationSettingsDto.md)
 - [org.openapitools.client.model.AiVectorizationSettingsWrapper](docs/AiVectorizationSettingsWrapper.md)
 - [org.openapitools.client.model.AiVectorizationStartTask200Response](docs/AiVectorizationStartTask200Response.md)
 - [org.openapitools.client.model.AiVectorizationStartTaskRequest](docs/AiVectorizationStartTaskRequest.md)
 - [org.openapitools.client.model.AiWebSearchConfig](docs/AiWebSearchConfig.md)
 - [org.openapitools.client.model.AiWebSearchConfigure400Response](docs/AiWebSearchConfigure400Response.md)
 - [org.openapitools.client.model.AiWebSearchConfigureRequest](docs/AiWebSearchConfigureRequest.md)
 - [org.openapitools.client.model.AiWebSearchMutationResult](docs/AiWebSearchMutationResult.md)
 - [org.openapitools.client.model.AiWebSearchSetActiveConfigRequest](docs/AiWebSearchSetActiveConfigRequest.md)
 - [org.openapitools.client.model.AiWebSearchTestConnection200Response](docs/AiWebSearchTestConnection200Response.md)
 - [org.openapitools.client.model.AiWebSearchTestConnection200ResponseAnyOf](docs/AiWebSearchTestConnection200ResponseAnyOf.md)
 - [org.openapitools.client.model.AmazonS3RegionArrayWrapper](docs/AmazonS3RegionArrayWrapper.md)
 - [org.openapitools.client.model.AmazonS3RegionDto](docs/AmazonS3RegionDto.md)
 - [org.openapitools.client.model.AnonymousConfigDto](docs/AnonymousConfigDto.md)
 - [org.openapitools.client.model.ApiDateTime](docs/ApiDateTime.md)
 - [org.openapitools.client.model.ApiKeyResponseArrayWrapper](docs/ApiKeyResponseArrayWrapper.md)
 - [org.openapitools.client.model.ApiKeyResponseDto](docs/ApiKeyResponseDto.md)
 - [org.openapitools.client.model.ApiKeyResponseWrapper](docs/ApiKeyResponseWrapper.md)
 - [org.openapitools.client.model.AppArrayWrapper](docs/AppArrayWrapper.md)
 - [org.openapitools.client.model.AppDto](docs/AppDto.md)
 - [org.openapitools.client.model.AppWrapper](docs/AppWrapper.md)
 - [org.openapitools.client.model.ApplyFilterOption](docs/ApplyFilterOption.md)
 - [org.openapitools.client.model.ApplyPromoCodeRequestDto](docs/ApplyPromoCodeRequestDto.md)
 - [org.openapitools.client.model.ArchiveRoomRequest](docs/ArchiveRoomRequest.md)
 - [org.openapitools.client.model.ArrayArrayWrapper](docs/ArrayArrayWrapper.md)
 - [org.openapitools.client.model.AssignMetadataTemplates](docs/AssignMetadataTemplates.md)
 - [org.openapitools.client.model.AuditEventArrayWrapper](docs/AuditEventArrayWrapper.md)
 - [org.openapitools.client.model.AuditEventDto](docs/AuditEventDto.md)
 - [org.openapitools.client.model.AuditReportFormat](docs/AuditReportFormat.md)
 - [org.openapitools.client.model.AuditTrailActionDto](docs/AuditTrailActionDto.md)
 - [org.openapitools.client.model.AuditTrailModuleDto](docs/AuditTrailModuleDto.md)
 - [org.openapitools.client.model.AuditTrailProductArrayWrapper](docs/AuditTrailProductArrayWrapper.md)
 - [org.openapitools.client.model.AuditTrailProductDto](docs/AuditTrailProductDto.md)
 - [org.openapitools.client.model.AuditTrailTypesDto](docs/AuditTrailTypesDto.md)
 - [org.openapitools.client.model.AuditTrailTypesWrapper](docs/AuditTrailTypesWrapper.md)
 - [org.openapitools.client.model.AuthKeyDto](docs/AuthKeyDto.md)
 - [org.openapitools.client.model.AuthKeyRequest](docs/AuthKeyRequest.md)
 - [org.openapitools.client.model.AuthRequestDto](docs/AuthRequestDto.md)
 - [org.openapitools.client.model.AuthServiceArrayWrapper](docs/AuthServiceArrayWrapper.md)
 - [org.openapitools.client.model.AuthServiceDto](docs/AuthServiceDto.md)
 - [org.openapitools.client.model.AuthWithCodeRequestDto](docs/AuthWithCodeRequestDto.md)
 - [org.openapitools.client.model.AuthenticationTokenDto](docs/AuthenticationTokenDto.md)
 - [org.openapitools.client.model.AuthenticationTokenWrapper](docs/AuthenticationTokenWrapper.md)
 - [org.openapitools.client.model.AutoCleanUpDataDto](docs/AutoCleanUpDataDto.md)
 - [org.openapitools.client.model.AutoCleanUpDataWrapper](docs/AutoCleanUpDataWrapper.md)
 - [org.openapitools.client.model.AutoCleanupRequestDto](docs/AutoCleanupRequestDto.md)
 - [org.openapitools.client.model.BackupCronRequest](docs/BackupCronRequest.md)
 - [org.openapitools.client.model.BackupHistoryRecordArrayWrapper](docs/BackupHistoryRecordArrayWrapper.md)
 - [org.openapitools.client.model.BackupHistoryRecordDto](docs/BackupHistoryRecordDto.md)
 - [org.openapitools.client.model.BackupPeriod](docs/BackupPeriod.md)
 - [org.openapitools.client.model.BackupProgressDto](docs/BackupProgressDto.md)
 - [org.openapitools.client.model.BackupProgressEnum](docs/BackupProgressEnum.md)
 - [org.openapitools.client.model.BackupProgressWrapper](docs/BackupProgressWrapper.md)
 - [org.openapitools.client.model.BackupServiceStateDto](docs/BackupServiceStateDto.md)
 - [org.openapitools.client.model.BackupServiceStateWrapper](docs/BackupServiceStateWrapper.md)
 - [org.openapitools.client.model.BackupStorageType](docs/BackupStorageType.md)
 - [org.openapitools.client.model.BackupsCountResultDto](docs/BackupsCountResultDto.md)
 - [org.openapitools.client.model.BackupsCountResultWrapper](docs/BackupsCountResultWrapper.md)
 - [org.openapitools.client.model.BalanceDto](docs/BalanceDto.md)
 - [org.openapitools.client.model.BalanceWrapper](docs/BalanceWrapper.md)
 - [org.openapitools.client.model.BaseBatchRequestDto](docs/BaseBatchRequestDto.md)
 - [org.openapitools.client.model.BaseBatchRequestDtoAllOfFileIds](docs/BaseBatchRequestDtoAllOfFileIds.md)
 - [org.openapitools.client.model.BaseBatchRequestDtoAllOfFolderIds](docs/BaseBatchRequestDtoAllOfFolderIds.md)
 - [org.openapitools.client.model.BatchRequestDto](docs/BatchRequestDto.md)
 - [org.openapitools.client.model.BatchRequestDtoAllOfDestFolderId](docs/BatchRequestDtoAllOfDestFolderId.md)
 - [org.openapitools.client.model.BatchRequestDtoAllOfFileIds](docs/BatchRequestDtoAllOfFileIds.md)
 - [org.openapitools.client.model.BatchRequestDtoAllOfFolderIds](docs/BatchRequestDtoAllOfFolderIds.md)
 - [org.openapitools.client.model.BatchTagsRequestDto](docs/BatchTagsRequestDto.md)
 - [org.openapitools.client.model.BooleanWrapper](docs/BooleanWrapper.md)
 - [org.openapitools.client.model.CapabilitiesDto](docs/CapabilitiesDto.md)
 - [org.openapitools.client.model.CapabilitiesWrapper](docs/CapabilitiesWrapper.md)
 - [org.openapitools.client.model.ChangeClientActivationRequest](docs/ChangeClientActivationRequest.md)
 - [org.openapitools.client.model.ChangeEmailRequest](docs/ChangeEmailRequest.md)
 - [org.openapitools.client.model.ChangeHistoryRequest](docs/ChangeHistoryRequest.md)
 - [org.openapitools.client.model.ChangeOwnerRequestDto](docs/ChangeOwnerRequestDto.md)
 - [org.openapitools.client.model.ChangePasswordRequest](docs/ChangePasswordRequest.md)
 - [org.openapitools.client.model.ChangeWalletServiceStateRequestDto](docs/ChangeWalletServiceStateRequestDto.md)
 - [org.openapitools.client.model.ChatSettings](docs/ChatSettings.md)
 - [org.openapitools.client.model.ChatSettingsDto](docs/ChatSettingsDto.md)
 - [org.openapitools.client.model.CheckConfirmRequestDto](docs/CheckConfirmRequestDto.md)
 - [org.openapitools.client.model.CheckConversionRequestDto](docs/CheckConversionRequestDto.md)
 - [org.openapitools.client.model.CheckDestFolderDto](docs/CheckDestFolderDto.md)
 - [org.openapitools.client.model.CheckDestFolderResult](docs/CheckDestFolderResult.md)
 - [org.openapitools.client.model.CheckDestFolderWrapper](docs/CheckDestFolderWrapper.md)
 - [org.openapitools.client.model.CheckDocServiceUrlRequestDto](docs/CheckDocServiceUrlRequestDto.md)
 - [org.openapitools.client.model.CheckFillFormDraftRequest](docs/CheckFillFormDraftRequest.md)
 - [org.openapitools.client.model.CheckUploadRequest](docs/CheckUploadRequest.md)
 - [org.openapitools.client.model.ChunkedUploadSessionDto](docs/ChunkedUploadSessionDto.md)
 - [org.openapitools.client.model.ChunkedUploadSessionResultDto](docs/ChunkedUploadSessionResultDto.md)
 - [org.openapitools.client.model.ChunkedUploadSessionResultWrapper](docs/ChunkedUploadSessionResultWrapper.md)
 - [org.openapitools.client.model.ChunkedUploadSessionWrapper](docs/ChunkedUploadSessionWrapper.md)
 - [org.openapitools.client.model.ClientInfoResponse](docs/ClientInfoResponse.md)
 - [org.openapitools.client.model.ClientResponse](docs/ClientResponse.md)
 - [org.openapitools.client.model.ClientSecretResponse](docs/ClientSecretResponse.md)
 - [org.openapitools.client.model.CoEditingConfigDto](docs/CoEditingConfigDto.md)
 - [org.openapitools.client.model.CoEditingConfigMode](docs/CoEditingConfigMode.md)
 - [org.openapitools.client.model.ColorThemeColorsDto](docs/ColorThemeColorsDto.md)
 - [org.openapitools.client.model.ColorThemeColorsRequestDto](docs/ColorThemeColorsRequestDto.md)
 - [org.openapitools.client.model.CompanyWhiteLabelSettingsDto](docs/CompanyWhiteLabelSettingsDto.md)
 - [org.openapitools.client.model.CompanyWhiteLabelSettingsRequestDto](docs/CompanyWhiteLabelSettingsRequestDto.md)
 - [org.openapitools.client.model.CompanyWhiteLabelSettingsWrapper](docs/CompanyWhiteLabelSettingsWrapper.md)
 - [org.openapitools.client.model.ConfigurationDto](docs/ConfigurationDto.md)
 - [org.openapitools.client.model.ConfigurationWrapper](docs/ConfigurationWrapper.md)
 - [org.openapitools.client.model.ConfirmData](docs/ConfirmData.md)
 - [org.openapitools.client.model.ConfirmDto](docs/ConfirmDto.md)
 - [org.openapitools.client.model.ConfirmType](docs/ConfirmType.md)
 - [org.openapitools.client.model.ConfirmWrapper](docs/ConfirmWrapper.md)
 - [org.openapitools.client.model.ConnectionTestResultDto](docs/ConnectionTestResultDto.md)
 - [org.openapitools.client.model.ConnectionTestResultWrapper](docs/ConnectionTestResultWrapper.md)
 - [org.openapitools.client.model.Contact](docs/Contact.md)
 - [org.openapitools.client.model.ConversationResultArrayWrapper](docs/ConversationResultArrayWrapper.md)
 - [org.openapitools.client.model.ConversationResultDto](docs/ConversationResultDto.md)
 - [org.openapitools.client.model.ConvertDocumentLayoutRequest](docs/ConvertDocumentLayoutRequest.md)
 - [org.openapitools.client.model.ConvertDocumentRendererRequest](docs/ConvertDocumentRendererRequest.md)
 - [org.openapitools.client.model.ConvertFileRequestDto](docs/ConvertFileRequestDto.md)
 - [org.openapitools.client.model.ConvertPdfRequest](docs/ConvertPdfRequest.md)
 - [org.openapitools.client.model.ConvertSpreadsheetLayoutRequest](docs/ConvertSpreadsheetLayoutRequest.md)
 - [org.openapitools.client.model.ConvertSpreadsheetMarginsRequest](docs/ConvertSpreadsheetMarginsRequest.md)
 - [org.openapitools.client.model.ConvertSpreadsheetPageSizeRequest](docs/ConvertSpreadsheetPageSizeRequest.md)
 - [org.openapitools.client.model.ConvertThumbnailRequest](docs/ConvertThumbnailRequest.md)
 - [org.openapitools.client.model.CookieSettingsDto](docs/CookieSettingsDto.md)
 - [org.openapitools.client.model.CookieSettingsRequestDto](docs/CookieSettingsRequestDto.md)
 - [org.openapitools.client.model.CookieSettingsWrapper](docs/CookieSettingsWrapper.md)
 - [org.openapitools.client.model.CopyAsRequest](docs/CopyAsRequest.md)
 - [org.openapitools.client.model.CopyAsRequestDestFolderId](docs/CopyAsRequestDestFolderId.md)
 - [org.openapitools.client.model.CoverRequestDto](docs/CoverRequestDto.md)
 - [org.openapitools.client.model.CoversResultArrayWrapper](docs/CoversResultArrayWrapper.md)
 - [org.openapitools.client.model.CoversResultDto](docs/CoversResultDto.md)
 - [org.openapitools.client.model.CreateApiKeyRequestDto](docs/CreateApiKeyRequestDto.md)
 - [org.openapitools.client.model.CreateBackupScheduleRequestDto](docs/CreateBackupScheduleRequestDto.md)
 - [org.openapitools.client.model.CreateClientRequest](docs/CreateClientRequest.md)
 - [org.openapitools.client.model.CreateFileRequest](docs/CreateFileRequest.md)
 - [org.openapitools.client.model.CreateFileRequestTemplateId](docs/CreateFileRequestTemplateId.md)
 - [org.openapitools.client.model.CreateFolderRequest](docs/CreateFolderRequest.md)
 - [org.openapitools.client.model.CreateKnowledgeBaseFromRoomRequest](docs/CreateKnowledgeBaseFromRoomRequest.md)
 - [org.openapitools.client.model.CreateMetadataTemplateRequestDto](docs/CreateMetadataTemplateRequestDto.md)
 - [org.openapitools.client.model.CreateRoomFromTemplateDto](docs/CreateRoomFromTemplateDto.md)
 - [org.openapitools.client.model.CreateRoomRequestDto](docs/CreateRoomRequestDto.md)
 - [org.openapitools.client.model.CreateServiceLimitRequestDto](docs/CreateServiceLimitRequestDto.md)
 - [org.openapitools.client.model.CreateTagRequestDto](docs/CreateTagRequestDto.md)
 - [org.openapitools.client.model.CreateTextOrHtmlFileRequest](docs/CreateTextOrHtmlFileRequest.md)
 - [org.openapitools.client.model.CreateThirdPartyRoomRequest](docs/CreateThirdPartyRoomRequest.md)
 - [org.openapitools.client.model.CreateWebhooksConfigRequestDto](docs/CreateWebhooksConfigRequestDto.md)
 - [org.openapitools.client.model.CronParamsDto](docs/CronParamsDto.md)
 - [org.openapitools.client.model.CspDto](docs/CspDto.md)
 - [org.openapitools.client.model.CspRequestDto](docs/CspRequestDto.md)
 - [org.openapitools.client.model.CspWrapper](docs/CspWrapper.md)
 - [org.openapitools.client.model.CurrenciesArrayWrapper](docs/CurrenciesArrayWrapper.md)
 - [org.openapitools.client.model.CurrenciesDto](docs/CurrenciesDto.md)
 - [org.openapitools.client.model.CurrentLicenseInfo](docs/CurrentLicenseInfo.md)
 - [org.openapitools.client.model.CustomColorThemeDto](docs/CustomColorThemeDto.md)
 - [org.openapitools.client.model.CustomColorThemeRequestDto](docs/CustomColorThemeRequestDto.md)
 - [org.openapitools.client.model.CustomColorThemesSettingsDto](docs/CustomColorThemesSettingsDto.md)
 - [org.openapitools.client.model.CustomColorThemesSettingsRequestDto](docs/CustomColorThemesSettingsRequestDto.md)
 - [org.openapitools.client.model.CustomColorThemesSettingsWrapper](docs/CustomColorThemesSettingsWrapper.md)
 - [org.openapitools.client.model.CustomFieldRequest](docs/CustomFieldRequest.md)
 - [org.openapitools.client.model.CustomFieldValueArrayWrapper](docs/CustomFieldValueArrayWrapper.md)
 - [org.openapitools.client.model.CustomFieldValueDto](docs/CustomFieldValueDto.md)
 - [org.openapitools.client.model.CustomFilterRequest](docs/CustomFilterRequest.md)
 - [org.openapitools.client.model.CustomerConfigDto](docs/CustomerConfigDto.md)
 - [org.openapitools.client.model.CustomerInfoDto](docs/CustomerInfoDto.md)
 - [org.openapitools.client.model.CustomerInfoWrapper](docs/CustomerInfoWrapper.md)
 - [org.openapitools.client.model.CustomerMonthlyUsageArrayWrapper](docs/CustomerMonthlyUsageArrayWrapper.md)
 - [org.openapitools.client.model.CustomerMonthlyUsageDto](docs/CustomerMonthlyUsageDto.md)
 - [org.openapitools.client.model.CustomerMonthlyUsageReportRequestDto](docs/CustomerMonthlyUsageReportRequestDto.md)
 - [org.openapitools.client.model.CustomerOperationsReportRequestDto](docs/CustomerOperationsReportRequestDto.md)
 - [org.openapitools.client.model.CustomerServiceUsageDto](docs/CustomerServiceUsageDto.md)
 - [org.openapitools.client.model.CustomerServiceUsageReportDto](docs/CustomerServiceUsageReportDto.md)
 - [org.openapitools.client.model.CustomerServiceUsageReportRequestDto](docs/CustomerServiceUsageReportRequestDto.md)
 - [org.openapitools.client.model.CustomerServiceUsageReportWrapper](docs/CustomerServiceUsageReportWrapper.md)
 - [org.openapitools.client.model.CustomizationConfigDto](docs/CustomizationConfigDto.md)
 - [org.openapitools.client.model.DarkThemeSettingsDto](docs/DarkThemeSettingsDto.md)
 - [org.openapitools.client.model.DarkThemeSettingsRequestDto](docs/DarkThemeSettingsRequestDto.md)
 - [org.openapitools.client.model.DarkThemeSettingsType](docs/DarkThemeSettingsType.md)
 - [org.openapitools.client.model.DarkThemeSettingsWrapper](docs/DarkThemeSettingsWrapper.md)
 - [org.openapitools.client.model.DateToAutoCleanUp](docs/DateToAutoCleanUp.md)
 - [org.openapitools.client.model.DeepLinkConfigurationRequestDto](docs/DeepLinkConfigurationRequestDto.md)
 - [org.openapitools.client.model.DeepLinkDto](docs/DeepLinkDto.md)
 - [org.openapitools.client.model.DeepLinkHandlingMode](docs/DeepLinkHandlingMode.md)
 - [org.openapitools.client.model.DeepLinkHandlingModeWrapper](docs/DeepLinkHandlingModeWrapper.md)
 - [org.openapitools.client.model.DeepLinkSettingsRequestDto](docs/DeepLinkSettingsRequestDto.md)
 - [org.openapitools.client.model.DefaultProductRequestDto](docs/DefaultProductRequestDto.md)
 - [org.openapitools.client.model.DefaultTemplateItemDto](docs/DefaultTemplateItemDto.md)
 - [org.openapitools.client.model.DefaultTemplateSettingsDto](docs/DefaultTemplateSettingsDto.md)
 - [org.openapitools.client.model.DefaultTemplateSettingsRequestDto](docs/DefaultTemplateSettingsRequestDto.md)
 - [org.openapitools.client.model.DefaultTemplateSettingsRequestDtoSelectedFile](docs/DefaultTemplateSettingsRequestDtoSelectedFile.md)
 - [org.openapitools.client.model.DefaultTemplateSettingsResetRequestDto](docs/DefaultTemplateSettingsResetRequestDto.md)
 - [org.openapitools.client.model.DefaultTemplateSettingsWrapper](docs/DefaultTemplateSettingsWrapper.md)
 - [org.openapitools.client.model.DeleteBatchRequestDto](docs/DeleteBatchRequestDto.md)
 - [org.openapitools.client.model.DeleteBatchRequestDtoAllOfFileIds](docs/DeleteBatchRequestDtoAllOfFileIds.md)
 - [org.openapitools.client.model.DeleteBatchRequestDtoAllOfFolderIds](docs/DeleteBatchRequestDtoAllOfFolderIds.md)
 - [org.openapitools.client.model.DeleteFileRequest](docs/DeleteFileRequest.md)
 - [org.openapitools.client.model.DeleteFolderRequest](docs/DeleteFolderRequest.md)
 - [org.openapitools.client.model.DeleteRoomRequest](docs/DeleteRoomRequest.md)
 - [org.openapitools.client.model.DeleteVersionBatchRequestDto](docs/DeleteVersionBatchRequestDto.md)
 - [org.openapitools.client.model.DepositDto](docs/DepositDto.md)
 - [org.openapitools.client.model.DepositInitiator](docs/DepositInitiator.md)
 - [org.openapitools.client.model.DepositReportDto](docs/DepositReportDto.md)
 - [org.openapitools.client.model.DepositReportWrapper](docs/DepositReportWrapper.md)
 - [org.openapitools.client.model.DisplayRequestDto](docs/DisplayRequestDto.md)
 - [org.openapitools.client.model.DistributedTaskStatus](docs/DistributedTaskStatus.md)
 - [org.openapitools.client.model.DnsSettingsRequestDto](docs/DnsSettingsRequestDto.md)
 - [org.openapitools.client.model.DocServiceUrlDto](docs/DocServiceUrlDto.md)
 - [org.openapitools.client.model.DocServiceUrlWrapper](docs/DocServiceUrlWrapper.md)
 - [org.openapitools.client.model.DocsCloudConfigDto](docs/DocsCloudConfigDto.md)
 - [org.openapitools.client.model.DocsCloudConfigRequestDto](docs/DocsCloudConfigRequestDto.md)
 - [org.openapitools.client.model.DocsCloudConfigWrapper](docs/DocsCloudConfigWrapper.md)
 - [org.openapitools.client.model.DocsCloudDevPackRequestDto](docs/DocsCloudDevPackRequestDto.md)
 - [org.openapitools.client.model.DocsCloudIpFilterConfigDto](docs/DocsCloudIpFilterConfigDto.md)
 - [org.openapitools.client.model.DocsCloudIpFilterConfigRequest](docs/DocsCloudIpFilterConfigRequest.md)
 - [org.openapitools.client.model.DocsCloudIpFilterRuleDto](docs/DocsCloudIpFilterRuleDto.md)
 - [org.openapitools.client.model.DocsCloudIpFilterRuleRequest](docs/DocsCloudIpFilterRuleRequest.md)
 - [org.openapitools.client.model.DocsCloudLicenseInfoDto](docs/DocsCloudLicenseInfoDto.md)
 - [org.openapitools.client.model.DocsCloudPaymentDto](docs/DocsCloudPaymentDto.md)
 - [org.openapitools.client.model.DocsCloudQuotaDto](docs/DocsCloudQuotaDto.md)
 - [org.openapitools.client.model.DocsCloudQuotaUserDto](docs/DocsCloudQuotaUserDto.md)
 - [org.openapitools.client.model.DocsCloudQuotaWrapper](docs/DocsCloudQuotaWrapper.md)
 - [org.openapitools.client.model.DocsCloudSecurityConfigDto](docs/DocsCloudSecurityConfigDto.md)
 - [org.openapitools.client.model.DocsCloudSecurityConfigRequest](docs/DocsCloudSecurityConfigRequest.md)
 - [org.openapitools.client.model.DocsCloudServerConfigDto](docs/DocsCloudServerConfigDto.md)
 - [org.openapitools.client.model.DocsCloudServerConfigRequest](docs/DocsCloudServerConfigRequest.md)
 - [org.openapitools.client.model.DocsCloudServerInfoDto](docs/DocsCloudServerInfoDto.md)
 - [org.openapitools.client.model.DocsCloudStatsDto](docs/DocsCloudStatsDto.md)
 - [org.openapitools.client.model.DocsCloudTenantDto](docs/DocsCloudTenantDto.md)
 - [org.openapitools.client.model.DocsCloudTenantInfoDto](docs/DocsCloudTenantInfoDto.md)
 - [org.openapitools.client.model.DocsCloudTenantInfoWrapper](docs/DocsCloudTenantInfoWrapper.md)
 - [org.openapitools.client.model.DocsCloudTenantWrapper](docs/DocsCloudTenantWrapper.md)
 - [org.openapitools.client.model.DocsCloudUsageDto](docs/DocsCloudUsageDto.md)
 - [org.openapitools.client.model.DocsCloudUsageWrapper](docs/DocsCloudUsageWrapper.md)
 - [org.openapitools.client.model.DocsCloudUserStatsDto](docs/DocsCloudUserStatsDto.md)
 - [org.openapitools.client.model.DocsCloudUsersLimitDto](docs/DocsCloudUsersLimitDto.md)
 - [org.openapitools.client.model.DocsCloudWopiConfigDto](docs/DocsCloudWopiConfigDto.md)
 - [org.openapitools.client.model.DocsCloudWopiConfigRequest](docs/DocsCloudWopiConfigRequest.md)
 - [org.openapitools.client.model.DocumentBuilderTaskDto](docs/DocumentBuilderTaskDto.md)
 - [org.openapitools.client.model.DocumentBuilderTaskWrapper](docs/DocumentBuilderTaskWrapper.md)
 - [org.openapitools.client.model.DocumentConfigDto](docs/DocumentConfigDto.md)
 - [org.openapitools.client.model.DocumentOptionsDto](docs/DocumentOptionsDto.md)
 - [org.openapitools.client.model.DocumentServerLicenseDto](docs/DocumentServerLicenseDto.md)
 - [org.openapitools.client.model.DomainCheckResponseDto](docs/DomainCheckResponseDto.md)
 - [org.openapitools.client.model.DomainModel](docs/DomainModel.md)
 - [org.openapitools.client.model.DomainNameRulesDto](docs/DomainNameRulesDto.md)
 - [org.openapitools.client.model.DoubleNullableWrapper](docs/DoubleNullableWrapper.md)
 - [org.openapitools.client.model.DoubleWrapper](docs/DoubleWrapper.md)
 - [org.openapitools.client.model.DownloadRequestDto](docs/DownloadRequestDto.md)
 - [org.openapitools.client.model.DownloadRequestDtoAllOfFileIds](docs/DownloadRequestDtoAllOfFileIds.md)
 - [org.openapitools.client.model.DownloadRequestDtoAllOfFolderIds](docs/DownloadRequestDtoAllOfFolderIds.md)
 - [org.openapitools.client.model.DownloadRequestItemDto](docs/DownloadRequestItemDto.md)
 - [org.openapitools.client.model.DownloadRequestItemDtoKey](docs/DownloadRequestItemDtoKey.md)
 - [org.openapitools.client.model.DraftLocation](docs/DraftLocation.md)
 - [org.openapitools.client.model.DuplicateRequestDto](docs/DuplicateRequestDto.md)
 - [org.openapitools.client.model.DuplicateRequestDtoAllOfFileIds](docs/DuplicateRequestDtoAllOfFileIds.md)
 - [org.openapitools.client.model.DuplicateRequestDtoAllOfFolderIds](docs/DuplicateRequestDtoAllOfFolderIds.md)
 - [org.openapitools.client.model.EditHistoryArrayWrapper](docs/EditHistoryArrayWrapper.md)
 - [org.openapitools.client.model.EditHistoryAuthorDto](docs/EditHistoryAuthorDto.md)
 - [org.openapitools.client.model.EditHistoryChangesDto](docs/EditHistoryChangesDto.md)
 - [org.openapitools.client.model.EditHistoryDataDto](docs/EditHistoryDataDto.md)
 - [org.openapitools.client.model.EditHistoryDataWrapper](docs/EditHistoryDataWrapper.md)
 - [org.openapitools.client.model.EditHistoryDto](docs/EditHistoryDto.md)
 - [org.openapitools.client.model.EditHistoryUrlDto](docs/EditHistoryUrlDto.md)
 - [org.openapitools.client.model.EditorConfigurationDto](docs/EditorConfigurationDto.md)
 - [org.openapitools.client.model.EditorToolCallParametersDto](docs/EditorToolCallParametersDto.md)
 - [org.openapitools.client.model.EditorToolCallStateDto](docs/EditorToolCallStateDto.md)
 - [org.openapitools.client.model.EditorType](docs/EditorType.md)
 - [org.openapitools.client.model.EmailActivationSettingsDto](docs/EmailActivationSettingsDto.md)
 - [org.openapitools.client.model.EmailActivationSettingsRequestDto](docs/EmailActivationSettingsRequestDto.md)
 - [org.openapitools.client.model.EmailActivationSettingsWrapper](docs/EmailActivationSettingsWrapper.md)
 - [org.openapitools.client.model.EmailInvitationDto](docs/EmailInvitationDto.md)
 - [org.openapitools.client.model.EmailMemberRequestDto](docs/EmailMemberRequestDto.md)
 - [org.openapitools.client.model.EmbeddedConfigDto](docs/EmbeddedConfigDto.md)
 - [org.openapitools.client.model.EmployeeActivationStatus](docs/EmployeeActivationStatus.md)
 - [org.openapitools.client.model.EmployeeArrayWrapper](docs/EmployeeArrayWrapper.md)
 - [org.openapitools.client.model.EmployeeDto](docs/EmployeeDto.md)
 - [org.openapitools.client.model.EmployeeFullArrayWrapper](docs/EmployeeFullArrayWrapper.md)
 - [org.openapitools.client.model.EmployeeFullDto](docs/EmployeeFullDto.md)
 - [org.openapitools.client.model.EmployeeFullWrapper](docs/EmployeeFullWrapper.md)
 - [org.openapitools.client.model.EmployeeStatus](docs/EmployeeStatus.md)
 - [org.openapitools.client.model.EmployeeType](docs/EmployeeType.md)
 - [org.openapitools.client.model.EmployeeWrapper](docs/EmployeeWrapper.md)
 - [org.openapitools.client.model.EnabledModuleArrayWrapper](docs/EnabledModuleArrayWrapper.md)
 - [org.openapitools.client.model.EnabledModuleDto](docs/EnabledModuleDto.md)
 - [org.openapitools.client.model.EncryptionKeyArrayWrapper](docs/EncryptionKeyArrayWrapper.md)
 - [org.openapitools.client.model.EncryptionKeyDto](docs/EncryptionKeyDto.md)
 - [org.openapitools.client.model.EncryptionKeyRequestDto](docs/EncryptionKeyRequestDto.md)
 - [org.openapitools.client.model.EncryptionSettingsDto](docs/EncryptionSettingsDto.md)
 - [org.openapitools.client.model.EncryptionSettingsWrapper](docs/EncryptionSettingsWrapper.md)
 - [org.openapitools.client.model.EncryptionStatus](docs/EncryptionStatus.md)
 - [org.openapitools.client.model.EntityQuotaDto](docs/EntityQuotaDto.md)
 - [org.openapitools.client.model.EntityQuotaSettingsDto](docs/EntityQuotaSettingsDto.md)
 - [org.openapitools.client.model.EntityQuotaSettingsWrapper](docs/EntityQuotaSettingsWrapper.md)
 - [org.openapitools.client.model.EntryFieldDto](docs/EntryFieldDto.md)
 - [org.openapitools.client.model.EntryMetadataDto](docs/EntryMetadataDto.md)
 - [org.openapitools.client.model.EntryMetadataWrapper](docs/EntryMetadataWrapper.md)
 - [org.openapitools.client.model.EntryTemplateDto](docs/EntryTemplateDto.md)
 - [org.openapitools.client.model.EntryType](docs/EntryType.md)
 - [org.openapitools.client.model.ErrorApiResponse](docs/ErrorApiResponse.md)
 - [org.openapitools.client.model.ErrorApiResponseError](docs/ErrorApiResponseError.md)
 - [org.openapitools.client.model.ExchangeToken200Response](docs/ExchangeToken200Response.md)
 - [org.openapitools.client.model.ExternalDatabaseConnectionRequestDto](docs/ExternalDatabaseConnectionRequestDto.md)
 - [org.openapitools.client.model.ExternalDatabaseType](docs/ExternalDatabaseType.md)
 - [org.openapitools.client.model.ExternalDbSyncFormResultDto](docs/ExternalDbSyncFormResultDto.md)
 - [org.openapitools.client.model.ExternalDbSyncTaskDto](docs/ExternalDbSyncTaskDto.md)
 - [org.openapitools.client.model.ExternalDbSyncTaskWrapper](docs/ExternalDbSyncTaskWrapper.md)
 - [org.openapitools.client.model.ExternalResourceDto](docs/ExternalResourceDto.md)
 - [org.openapitools.client.model.ExternalResourcesDto](docs/ExternalResourcesDto.md)
 - [org.openapitools.client.model.ExternalShareDto](docs/ExternalShareDto.md)
 - [org.openapitools.client.model.ExternalShareRequestParam](docs/ExternalShareRequestParam.md)
 - [org.openapitools.client.model.ExternalShareStatus](docs/ExternalShareStatus.md)
 - [org.openapitools.client.model.ExternalShareWrapper](docs/ExternalShareWrapper.md)
 - [org.openapitools.client.model.ExternalSharingSettingsDto](docs/ExternalSharingSettingsDto.md)
 - [org.openapitools.client.model.ExternalSharingSettingsRequestDto](docs/ExternalSharingSettingsRequestDto.md)
 - [org.openapitools.client.model.ExternalSharingSettingsWrapper](docs/ExternalSharingSettingsWrapper.md)
 - [org.openapitools.client.model.FeatureUsedDto](docs/FeatureUsedDto.md)
 - [org.openapitools.client.model.FeedbackConfigDto](docs/FeedbackConfigDto.md)
 - [org.openapitools.client.model.FieldError](docs/FieldError.md)
 - [org.openapitools.client.model.FileArrayWrapper](docs/FileArrayWrapper.md)
 - [org.openapitools.client.model.FileConflictResolveType](docs/FileConflictResolveType.md)
 - [org.openapitools.client.model.FileDto](docs/FileDto.md)
 - [org.openapitools.client.model.FileDtoAllOfViewAccessibility](docs/FileDtoAllOfViewAccessibility.md)
 - [org.openapitools.client.model.FileEncryptionInfoDto](docs/FileEncryptionInfoDto.md)
 - [org.openapitools.client.model.FileEncryptionInfoWrapper](docs/FileEncryptionInfoWrapper.md)
 - [org.openapitools.client.model.FileEntryArrayWrapper](docs/FileEntryArrayWrapper.md)
 - [org.openapitools.client.model.FileEntryBaseArrayWrapper](docs/FileEntryBaseArrayWrapper.md)
 - [org.openapitools.client.model.FileEntryBaseDto](docs/FileEntryBaseDto.md)
 - [org.openapitools.client.model.FileEntryBaseWrapper](docs/FileEntryBaseWrapper.md)
 - [org.openapitools.client.model.FileEntryDto](docs/FileEntryDto.md)
 - [org.openapitools.client.model.FileEntryDtoAllOfAvailableShareRights](docs/FileEntryDtoAllOfAvailableShareRights.md)
 - [org.openapitools.client.model.FileEntryDtoAllOfSecurity](docs/FileEntryDtoAllOfSecurity.md)
 - [org.openapitools.client.model.FileEntryDtoAllOfShareSettings](docs/FileEntryDtoAllOfShareSettings.md)
 - [org.openapitools.client.model.FileEntryType](docs/FileEntryType.md)
 - [org.openapitools.client.model.FileKeysDto](docs/FileKeysDto.md)
 - [org.openapitools.client.model.FileKeysWrittenDto](docs/FileKeysWrittenDto.md)
 - [org.openapitools.client.model.FileKeysWrittenWrapper](docs/FileKeysWrittenWrapper.md)
 - [org.openapitools.client.model.FileLinkDto](docs/FileLinkDto.md)
 - [org.openapitools.client.model.FileLinkRequest](docs/FileLinkRequest.md)
 - [org.openapitools.client.model.FileLinkWrapper](docs/FileLinkWrapper.md)
 - [org.openapitools.client.model.FileOperationArrayWrapper](docs/FileOperationArrayWrapper.md)
 - [org.openapitools.client.model.FileOperationDto](docs/FileOperationDto.md)
 - [org.openapitools.client.model.FileOperationRequestBaseDto](docs/FileOperationRequestBaseDto.md)
 - [org.openapitools.client.model.FileOperationType](docs/FileOperationType.md)
 - [org.openapitools.client.model.FileOperationWrapper](docs/FileOperationWrapper.md)
 - [org.openapitools.client.model.FileReferenceDataDto](docs/FileReferenceDataDto.md)
 - [org.openapitools.client.model.FileReferenceDto](docs/FileReferenceDto.md)
 - [org.openapitools.client.model.FileReferenceWrapper](docs/FileReferenceWrapper.md)
 - [org.openapitools.client.model.FileShare](docs/FileShare.md)
 - [org.openapitools.client.model.FileShareArrayWrapper](docs/FileShareArrayWrapper.md)
 - [org.openapitools.client.model.FileShareDto](docs/FileShareDto.md)
 - [org.openapitools.client.model.FileShareLink](docs/FileShareLink.md)
 - [org.openapitools.client.model.FileShareParams](docs/FileShareParams.md)
 - [org.openapitools.client.model.FileShareResponseArrayWrapper](docs/FileShareResponseArrayWrapper.md)
 - [org.openapitools.client.model.FileShareWrapper](docs/FileShareWrapper.md)
 - [org.openapitools.client.model.FileStatus](docs/FileStatus.md)
 - [org.openapitools.client.model.FileType](docs/FileType.md)
 - [org.openapitools.client.model.FileUploadResultDto](docs/FileUploadResultDto.md)
 - [org.openapitools.client.model.FileUploadResultWrapper](docs/FileUploadResultWrapper.md)
 - [org.openapitools.client.model.FileWrapper](docs/FileWrapper.md)
 - [org.openapitools.client.model.FilesSettingsDto](docs/FilesSettingsDto.md)
 - [org.openapitools.client.model.FilesSettingsDtoInternalFormats](docs/FilesSettingsDtoInternalFormats.md)
 - [org.openapitools.client.model.FilesSettingsWrapper](docs/FilesSettingsWrapper.md)
 - [org.openapitools.client.model.FilesStatisticsFolder](docs/FilesStatisticsFolder.md)
 - [org.openapitools.client.model.FilesStatisticsResultDto](docs/FilesStatisticsResultDto.md)
 - [org.openapitools.client.model.FilesStatisticsResultWrapper](docs/FilesStatisticsResultWrapper.md)
 - [org.openapitools.client.model.FillFormRequestDto](docs/FillFormRequestDto.md)
 - [org.openapitools.client.model.FillingFormResultDto](docs/FillingFormResultDto.md)
 - [org.openapitools.client.model.FillingFormResultWrapper](docs/FillingFormResultWrapper.md)
 - [org.openapitools.client.model.FilterType](docs/FilterType.md)
 - [org.openapitools.client.model.FinishDto](docs/FinishDto.md)
 - [org.openapitools.client.model.FirebaseDeviceDto](docs/FirebaseDeviceDto.md)
 - [org.openapitools.client.model.FirebaseDeviceWrapper](docs/FirebaseDeviceWrapper.md)
 - [org.openapitools.client.model.FirebaseDto](docs/FirebaseDto.md)
 - [org.openapitools.client.model.FirebaseRequestDto](docs/FirebaseRequestDto.md)
 - [org.openapitools.client.model.FolderArrayWrapper](docs/FolderArrayWrapper.md)
 - [org.openapitools.client.model.FolderContentArrayWrapper](docs/FolderContentArrayWrapper.md)
 - [org.openapitools.client.model.FolderContentDto](docs/FolderContentDto.md)
 - [org.openapitools.client.model.FolderContentWrapper](docs/FolderContentWrapper.md)
 - [org.openapitools.client.model.FolderDto](docs/FolderDto.md)
 - [org.openapitools.client.model.FolderLinkRequest](docs/FolderLinkRequest.md)
 - [org.openapitools.client.model.FolderMetadataSearch](docs/FolderMetadataSearch.md)
 - [org.openapitools.client.model.FolderType](docs/FolderType.md)
 - [org.openapitools.client.model.FolderWrapper](docs/FolderWrapper.md)
 - [org.openapitools.client.model.FormFieldDto](docs/FormFieldDto.md)
 - [org.openapitools.client.model.FormFieldKeyChangeRequest](docs/FormFieldKeyChangeRequest.md)
 - [org.openapitools.client.model.FormFieldType](docs/FormFieldType.md)
 - [org.openapitools.client.model.FormFieldsDto](docs/FormFieldsDto.md)
 - [org.openapitools.client.model.FormFieldsWrapper](docs/FormFieldsWrapper.md)
 - [org.openapitools.client.model.FormFillingManageAction](docs/FormFillingManageAction.md)
 - [org.openapitools.client.model.FormFillingStatus](docs/FormFillingStatus.md)
 - [org.openapitools.client.model.FormGalleryDto](docs/FormGalleryDto.md)
 - [org.openapitools.client.model.FormMetadataDto](docs/FormMetadataDto.md)
 - [org.openapitools.client.model.FormResultsDto](docs/FormResultsDto.md)
 - [org.openapitools.client.model.FormRoleArrayWrapper](docs/FormRoleArrayWrapper.md)
 - [org.openapitools.client.model.FormRoleDto](docs/FormRoleDto.md)
 - [org.openapitools.client.model.FormRoleRequest](docs/FormRoleRequest.md)
 - [org.openapitools.client.model.FormSubmissionsDto](docs/FormSubmissionsDto.md)
 - [org.openapitools.client.model.FormSubmissionsWrapper](docs/FormSubmissionsWrapper.md)
 - [org.openapitools.client.model.FormsItemArrayWrapper](docs/FormsItemArrayWrapper.md)
 - [org.openapitools.client.model.FormsItemDataDto](docs/FormsItemDataDto.md)
 - [org.openapitools.client.model.FormsItemDto](docs/FormsItemDto.md)
 - [org.openapitools.client.model.GenerateDocxToolCallParametersDto](docs/GenerateDocxToolCallParametersDto.md)
 - [org.openapitools.client.model.GenerateFormToolCallParametersDto](docs/GenerateFormToolCallParametersDto.md)
 - [org.openapitools.client.model.GeneratePresentationToolCallParametersDto](docs/GeneratePresentationToolCallParametersDto.md)
 - [org.openapitools.client.model.GetPortalPrices200Response](docs/GetPortalPrices200Response.md)
 - [org.openapitools.client.model.GetPortalPrices200ResponseLinksInner](docs/GetPortalPrices200ResponseLinksInner.md)
 - [org.openapitools.client.model.GetReferenceDataDto](docs/GetReferenceDataDto.md)
 - [org.openapitools.client.model.GobackConfigDto](docs/GobackConfigDto.md)
 - [org.openapitools.client.model.GoodwillBalanceDto](docs/GoodwillBalanceDto.md)
 - [org.openapitools.client.model.GoodwillBalanceWrapper](docs/GoodwillBalanceWrapper.md)
 - [org.openapitools.client.model.GoodwillLotDto](docs/GoodwillLotDto.md)
 - [org.openapitools.client.model.GreetingSettingsRequestDto](docs/GreetingSettingsRequestDto.md)
 - [org.openapitools.client.model.GroupArrayWrapper](docs/GroupArrayWrapper.md)
 - [org.openapitools.client.model.GroupDto](docs/GroupDto.md)
 - [org.openapitools.client.model.GroupMemberSecurityArrayWrapper](docs/GroupMemberSecurityArrayWrapper.md)
 - [org.openapitools.client.model.GroupMemberSecurityDto](docs/GroupMemberSecurityDto.md)
 - [org.openapitools.client.model.GroupRequestDto](docs/GroupRequestDto.md)
 - [org.openapitools.client.model.GroupSummaryArrayWrapper](docs/GroupSummaryArrayWrapper.md)
 - [org.openapitools.client.model.GroupSummaryDto](docs/GroupSummaryDto.md)
 - [org.openapitools.client.model.GroupWrapper](docs/GroupWrapper.md)
 - [org.openapitools.client.model.HideConfirmConvertRequestDto](docs/HideConfirmConvertRequestDto.md)
 - [org.openapitools.client.model.HistoryActionDto](docs/HistoryActionDto.md)
 - [org.openapitools.client.model.HistoryArrayWrapper](docs/HistoryArrayWrapper.md)
 - [org.openapitools.client.model.HistoryDataDto](docs/HistoryDataDto.md)
 - [org.openapitools.client.model.HistoryDto](docs/HistoryDto.md)
 - [org.openapitools.client.model.ICompressWrapper](docs/ICompressWrapper.md)
 - [org.openapitools.client.model.IconRequest](docs/IconRequest.md)
 - [org.openapitools.client.model.ImageSizeDto](docs/ImageSizeDto.md)
 - [org.openapitools.client.model.ImportableApiEntity](docs/ImportableApiEntity.md)
 - [org.openapitools.client.model.InfoConfigDto](docs/InfoConfigDto.md)
 - [org.openapitools.client.model.Int32Wrapper](docs/Int32Wrapper.md)
 - [org.openapitools.client.model.Int64Wrapper](docs/Int64Wrapper.md)
 - [org.openapitools.client.model.InvitationLinkCreateRequestDto](docs/InvitationLinkCreateRequestDto.md)
 - [org.openapitools.client.model.InvitationLinkDeleteRequestDto](docs/InvitationLinkDeleteRequestDto.md)
 - [org.openapitools.client.model.InvitationLinkDto](docs/InvitationLinkDto.md)
 - [org.openapitools.client.model.InvitationLinkUpdateRequestDto](docs/InvitationLinkUpdateRequestDto.md)
 - [org.openapitools.client.model.InvitationLinkWrapper](docs/InvitationLinkWrapper.md)
 - [org.openapitools.client.model.InviteUsersRequestDto](docs/InviteUsersRequestDto.md)
 - [org.openapitools.client.model.IpRestrictionArrayWrapper](docs/IpRestrictionArrayWrapper.md)
 - [org.openapitools.client.model.IpRestrictionDto](docs/IpRestrictionDto.md)
 - [org.openapitools.client.model.IpRestrictionEntryDto](docs/IpRestrictionEntryDto.md)
 - [org.openapitools.client.model.IpRestrictionsDto](docs/IpRestrictionsDto.md)
 - [org.openapitools.client.model.IpRestrictionsSettingsDto](docs/IpRestrictionsSettingsDto.md)
 - [org.openapitools.client.model.IpRestrictionsSettingsWrapper](docs/IpRestrictionsSettingsWrapper.md)
 - [org.openapitools.client.model.IpRestrictionsWrapper](docs/IpRestrictionsWrapper.md)
 - [org.openapitools.client.model.IsDefaultWhiteLabelLogosArrayWrapper](docs/IsDefaultWhiteLabelLogosArrayWrapper.md)
 - [org.openapitools.client.model.IsDefaultWhiteLabelLogosDto](docs/IsDefaultWhiteLabelLogosDto.md)
 - [org.openapitools.client.model.IsDefaultWhiteLabelLogosWrapper](docs/IsDefaultWhiteLabelLogosWrapper.md)
 - [org.openapitools.client.model.ItemKeyValuePairBooleanString](docs/ItemKeyValuePairBooleanString.md)
 - [org.openapitools.client.model.ItemKeyValuePairBooleanStringWrapper](docs/ItemKeyValuePairBooleanStringWrapper.md)
 - [org.openapitools.client.model.ItemKeyValuePairObjectObject](docs/ItemKeyValuePairObjectObject.md)
 - [org.openapitools.client.model.ItemKeyValuePairStringBoolean](docs/ItemKeyValuePairStringBoolean.md)
 - [org.openapitools.client.model.ItemKeyValuePairStringLogoRequestDto](docs/ItemKeyValuePairStringLogoRequestDto.md)
 - [org.openapitools.client.model.ItemKeyValuePairStringString](docs/ItemKeyValuePairStringString.md)
 - [org.openapitools.client.model.JsonValueWrapper](docs/JsonValueWrapper.md)
 - [org.openapitools.client.model.KnowledgeBaseCreatingStatusArrayWrapper](docs/KnowledgeBaseCreatingStatusArrayWrapper.md)
 - [org.openapitools.client.model.KnowledgeBaseCreatingStatusDto](docs/KnowledgeBaseCreatingStatusDto.md)
 - [org.openapitools.client.model.KnowledgeBaseCreatingStatusWrapper](docs/KnowledgeBaseCreatingStatusWrapper.md)
 - [org.openapitools.client.model.KnowledgeBaseSkipReason](docs/KnowledgeBaseSkipReason.md)
 - [org.openapitools.client.model.KnowledgeBaseSkippedFilesDto](docs/KnowledgeBaseSkippedFilesDto.md)
 - [org.openapitools.client.model.KnowledgeBaseSourceFileDto](docs/KnowledgeBaseSourceFileDto.md)
 - [org.openapitools.client.model.KnowledgeBaseSourceSummaryDto](docs/KnowledgeBaseSourceSummaryDto.md)
 - [org.openapitools.client.model.KnowledgeBaseSourceSummaryWrapper](docs/KnowledgeBaseSourceSummaryWrapper.md)
 - [org.openapitools.client.model.LicenseQuotaReportResponseDto](docs/LicenseQuotaReportResponseDto.md)
 - [org.openapitools.client.model.LicenseQuotaResponseDto](docs/LicenseQuotaResponseDto.md)
 - [org.openapitools.client.model.LicensorDetailsArrayWrapper](docs/LicensorDetailsArrayWrapper.md)
 - [org.openapitools.client.model.LicensorDetailsDto](docs/LicensorDetailsDto.md)
 - [org.openapitools.client.model.LicensorDetailsWrapper](docs/LicensorDetailsWrapper.md)
 - [org.openapitools.client.model.LinkAccountRequestDto](docs/LinkAccountRequestDto.md)
 - [org.openapitools.client.model.LinkAiProjectSourcesRequest](docs/LinkAiProjectSourcesRequest.md)
 - [org.openapitools.client.model.LinkSecretWrapDto](docs/LinkSecretWrapDto.md)
 - [org.openapitools.client.model.LinkSecretWrapRequest](docs/LinkSecretWrapRequest.md)
 - [org.openapitools.client.model.LinkType](docs/LinkType.md)
 - [org.openapitools.client.model.LocationType](docs/LocationType.md)
 - [org.openapitools.client.model.LockFileRequest](docs/LockFileRequest.md)
 - [org.openapitools.client.model.LoginEventArrayWrapper](docs/LoginEventArrayWrapper.md)
 - [org.openapitools.client.model.LoginEventDto](docs/LoginEventDto.md)
 - [org.openapitools.client.model.LoginProvider](docs/LoginProvider.md)
 - [org.openapitools.client.model.LoginSettingsDto](docs/LoginSettingsDto.md)
 - [org.openapitools.client.model.LoginSettingsRequestDto](docs/LoginSettingsRequestDto.md)
 - [org.openapitools.client.model.LoginSettingsWrapper](docs/LoginSettingsWrapper.md)
 - [org.openapitools.client.model.LogoConfigDto](docs/LogoConfigDto.md)
 - [org.openapitools.client.model.LogoCoverDto](docs/LogoCoverDto.md)
 - [org.openapitools.client.model.LogoDto](docs/LogoDto.md)
 - [org.openapitools.client.model.LogoRequest](docs/LogoRequest.md)
 - [org.openapitools.client.model.LogoRequestDto](docs/LogoRequestDto.md)
 - [org.openapitools.client.model.MailDomainSettingsRequestDto](docs/MailDomainSettingsRequestDto.md)
 - [org.openapitools.client.model.ManageFormFillingDto](docs/ManageFormFillingDto.md)
 - [org.openapitools.client.model.MemberRequestDto](docs/MemberRequestDto.md)
 - [org.openapitools.client.model.MemberWebPluginArrayWrapper](docs/MemberWebPluginArrayWrapper.md)
 - [org.openapitools.client.model.MemberWebPluginDto](docs/MemberWebPluginDto.md)
 - [org.openapitools.client.model.MemberWebPluginWrapper](docs/MemberWebPluginWrapper.md)
 - [org.openapitools.client.model.MembersRequest](docs/MembersRequest.md)
 - [org.openapitools.client.model.MentionArrayWrapper](docs/MentionArrayWrapper.md)
 - [org.openapitools.client.model.MentionDto](docs/MentionDto.md)
 - [org.openapitools.client.model.MentionMessageRequest](docs/MentionMessageRequest.md)
 - [org.openapitools.client.model.MessageAction](docs/MessageAction.md)
 - [org.openapitools.client.model.MetadataConflictResolveType](docs/MetadataConflictResolveType.md)
 - [org.openapitools.client.model.MetadataFieldDto](docs/MetadataFieldDto.md)
 - [org.openapitools.client.model.MetadataFieldOptionDto](docs/MetadataFieldOptionDto.md)
 - [org.openapitools.client.model.MetadataFieldOptionRequest](docs/MetadataFieldOptionRequest.md)
 - [org.openapitools.client.model.MetadataFieldRequest](docs/MetadataFieldRequest.md)
 - [org.openapitools.client.model.MetadataFieldType](docs/MetadataFieldType.md)
 - [org.openapitools.client.model.MetadataFieldWrapper](docs/MetadataFieldWrapper.md)
 - [org.openapitools.client.model.MetadataFilterConditionRequest](docs/MetadataFilterConditionRequest.md)
 - [org.openapitools.client.model.MetadataMatchDto](docs/MetadataMatchDto.md)
 - [org.openapitools.client.model.MetadataOperationDto](docs/MetadataOperationDto.md)
 - [org.openapitools.client.model.MetadataOperationWrapper](docs/MetadataOperationWrapper.md)
 - [org.openapitools.client.model.MetadataTemplateArrayWrapper](docs/MetadataTemplateArrayWrapper.md)
 - [org.openapitools.client.model.MetadataTemplateDto](docs/MetadataTemplateDto.md)
 - [org.openapitools.client.model.MetadataTemplateWrapper](docs/MetadataTemplateWrapper.md)
 - [org.openapitools.client.model.MetadataValueDto](docs/MetadataValueDto.md)
 - [org.openapitools.client.model.MetadataValueRequest](docs/MetadataValueRequest.md)
 - [org.openapitools.client.model.MigratingApiFiles](docs/MigratingApiFiles.md)
 - [org.openapitools.client.model.MigratingApiGroup](docs/MigratingApiGroup.md)
 - [org.openapitools.client.model.MigratingApiUser](docs/MigratingApiUser.md)
 - [org.openapitools.client.model.MigrationApiInfo](docs/MigrationApiInfo.md)
 - [org.openapitools.client.model.MigrationStatusDto](docs/MigrationStatusDto.md)
 - [org.openapitools.client.model.MigrationStatusWrapper](docs/MigrationStatusWrapper.md)
 - [org.openapitools.client.model.MobilePhoneActivationStatus](docs/MobilePhoneActivationStatus.md)
 - [org.openapitools.client.model.MobileRequestDto](docs/MobileRequestDto.md)
 - [org.openapitools.client.model.Module](docs/Module.md)
 - [org.openapitools.client.model.ModuleWrapper](docs/ModuleWrapper.md)
 - [org.openapitools.client.model.MultiSizeLogoCoverDto](docs/MultiSizeLogoCoverDto.md)
 - [org.openapitools.client.model.NewItemsDtoFileEntryBaseDto](docs/NewItemsDtoFileEntryBaseDto.md)
 - [org.openapitools.client.model.NewItemsDtoRoomNewItemsDto](docs/NewItemsDtoRoomNewItemsDto.md)
 - [org.openapitools.client.model.NewItemsFileEntryBaseArrayWrapper](docs/NewItemsFileEntryBaseArrayWrapper.md)
 - [org.openapitools.client.model.NewItemsRoomNewItemsArrayWrapper](docs/NewItemsRoomNewItemsArrayWrapper.md)
 - [org.openapitools.client.model.NotificationChannelDto](docs/NotificationChannelDto.md)
 - [org.openapitools.client.model.NotificationChannelStatusDto](docs/NotificationChannelStatusDto.md)
 - [org.openapitools.client.model.NotificationChannelStatusWrapper](docs/NotificationChannelStatusWrapper.md)
 - [org.openapitools.client.model.NotificationSettingsDto](docs/NotificationSettingsDto.md)
 - [org.openapitools.client.model.NotificationSettingsRequestDto](docs/NotificationSettingsRequestDto.md)
 - [org.openapitools.client.model.NotificationSettingsWrapper](docs/NotificationSettingsWrapper.md)
 - [org.openapitools.client.model.NotificationType](docs/NotificationType.md)
 - [org.openapitools.client.model.ObjectArrayWrapper](docs/ObjectArrayWrapper.md)
 - [org.openapitools.client.model.OpenDepositDto](docs/OpenDepositDto.md)
 - [org.openapitools.client.model.OpenDepositItemDto](docs/OpenDepositItemDto.md)
 - [org.openapitools.client.model.OpenDepositStatus](docs/OpenDepositStatus.md)
 - [org.openapitools.client.model.OpenDepositWrapper](docs/OpenDepositWrapper.md)
 - [org.openapitools.client.model.OperationDto](docs/OperationDto.md)
 - [org.openapitools.client.model.OperationOrderType](docs/OperationOrderType.md)
 - [org.openapitools.client.model.OperationSourceDto](docs/OperationSourceDto.md)
 - [org.openapitools.client.model.OperationStatus](docs/OperationStatus.md)
 - [org.openapitools.client.model.OperationTokenUsageDto](docs/OperationTokenUsageDto.md)
 - [org.openapitools.client.model.OperationType](docs/OperationType.md)
 - [org.openapitools.client.model.OrderByDto](docs/OrderByDto.md)
 - [org.openapitools.client.model.OrderRequestDto](docs/OrderRequestDto.md)
 - [org.openapitools.client.model.OrdersItemRequestDto](docs/OrdersItemRequestDto.md)
 - [org.openapitools.client.model.OrdersRequestDto](docs/OrdersRequestDto.md)
 - [org.openapitools.client.model.OwnerChangeInstructionsDto](docs/OwnerChangeInstructionsDto.md)
 - [org.openapitools.client.model.OwnerChangeInstructionsWrapper](docs/OwnerChangeInstructionsWrapper.md)
 - [org.openapitools.client.model.OwnerIdSettingsRequestDto](docs/OwnerIdSettingsRequestDto.md)
 - [org.openapitools.client.model.PageableClientInfoResponse](docs/PageableClientInfoResponse.md)
 - [org.openapitools.client.model.PageableClientResponse](docs/PageableClientResponse.md)
 - [org.openapitools.client.model.PageableModificationResponse](docs/PageableModificationResponse.md)
 - [org.openapitools.client.model.PageableResponse](docs/PageableResponse.md)
 - [org.openapitools.client.model.PasswordHashSettingsDto](docs/PasswordHashSettingsDto.md)
 - [org.openapitools.client.model.PasswordSettingsDto](docs/PasswordSettingsDto.md)
 - [org.openapitools.client.model.PasswordSettingsRequestDto](docs/PasswordSettingsRequestDto.md)
 - [org.openapitools.client.model.PasswordSettingsWrapper](docs/PasswordSettingsWrapper.md)
 - [org.openapitools.client.model.PaymentCalculationDto](docs/PaymentCalculationDto.md)
 - [org.openapitools.client.model.PaymentCalculationWrapper](docs/PaymentCalculationWrapper.md)
 - [org.openapitools.client.model.PaymentMethodStatus](docs/PaymentMethodStatus.md)
 - [org.openapitools.client.model.PaymentSettingsDto](docs/PaymentSettingsDto.md)
 - [org.openapitools.client.model.PaymentSettingsWrapper](docs/PaymentSettingsWrapper.md)
 - [org.openapitools.client.model.PaymentUrlRequestDto](docs/PaymentUrlRequestDto.md)
 - [org.openapitools.client.model.Payments](docs/Payments.md)
 - [org.openapitools.client.model.PermissionsConfigDto](docs/PermissionsConfigDto.md)
 - [org.openapitools.client.model.PluginsConfigDto](docs/PluginsConfigDto.md)
 - [org.openapitools.client.model.PluginsDto](docs/PluginsDto.md)
 - [org.openapitools.client.model.PortalListResponseDto](docs/PortalListResponseDto.md)
 - [org.openapitools.client.model.PortalNameValidationResponseDto](docs/PortalNameValidationResponseDto.md)
 - [org.openapitools.client.model.PortalRegistrationResponseDto](docs/PortalRegistrationResponseDto.md)
 - [org.openapitools.client.model.PortalRemovalResponseDto](docs/PortalRemovalResponseDto.md)
 - [org.openapitools.client.model.PortalSettingResponseDto](docs/PortalSettingResponseDto.md)
 - [org.openapitools.client.model.PortalSignInLinkDto](docs/PortalSignInLinkDto.md)
 - [org.openapitools.client.model.PortalSignInResponseDto](docs/PortalSignInResponseDto.md)
 - [org.openapitools.client.model.PortalStatusResponseDto](docs/PortalStatusResponseDto.md)
 - [org.openapitools.client.model.PortalUserDto](docs/PortalUserDto.md)
 - [org.openapitools.client.model.PortalUserWrapper](docs/PortalUserWrapper.md)
 - [org.openapitools.client.model.PriceDto](docs/PriceDto.md)
 - [org.openapitools.client.model.PriceStatus](docs/PriceStatus.md)
 - [org.openapitools.client.model.PriceTimeUnit](docs/PriceTimeUnit.md)
 - [org.openapitools.client.model.ProblemDetail](docs/ProblemDetail.md)
 - [org.openapitools.client.model.ProductAdministratorDto](docs/ProductAdministratorDto.md)
 - [org.openapitools.client.model.ProductAdministratorWrapper](docs/ProductAdministratorWrapper.md)
 - [org.openapitools.client.model.ProductQuantityType](docs/ProductQuantityType.md)
 - [org.openapitools.client.model.ProductType](docs/ProductType.md)
 - [org.openapitools.client.model.PromoCodeDto](docs/PromoCodeDto.md)
 - [org.openapitools.client.model.PromoCodeStatus](docs/PromoCodeStatus.md)
 - [org.openapitools.client.model.PromoCodeWrapper](docs/PromoCodeWrapper.md)
 - [org.openapitools.client.model.ProviderArrayWrapper](docs/ProviderArrayWrapper.md)
 - [org.openapitools.client.model.ProviderDto](docs/ProviderDto.md)
 - [org.openapitools.client.model.ProviderFilter](docs/ProviderFilter.md)
 - [org.openapitools.client.model.ProvisionPortalRequestDto](docs/ProvisionPortalRequestDto.md)
 - [org.openapitools.client.model.ProvisionProviderDto](docs/ProvisionProviderDto.md)
 - [org.openapitools.client.model.QuantityRequestDto](docs/QuantityRequestDto.md)
 - [org.openapitools.client.model.QuotaArrayWrapper](docs/QuotaArrayWrapper.md)
 - [org.openapitools.client.model.QuotaDto](docs/QuotaDto.md)
 - [org.openapitools.client.model.QuotaFilter](docs/QuotaFilter.md)
 - [org.openapitools.client.model.QuotaScope](docs/QuotaScope.md)
 - [org.openapitools.client.model.QuotaSettingsRequestDto](docs/QuotaSettingsRequestDto.md)
 - [org.openapitools.client.model.QuotaSettingsRequestDtoDefaultQuota](docs/QuotaSettingsRequestDtoDefaultQuota.md)
 - [org.openapitools.client.model.QuotaState](docs/QuotaState.md)
 - [org.openapitools.client.model.QuotaUsageDto](docs/QuotaUsageDto.md)
 - [org.openapitools.client.model.QuotaWrapper](docs/QuotaWrapper.md)
 - [org.openapitools.client.model.RecaptchaType](docs/RecaptchaType.md)
 - [org.openapitools.client.model.RecentConfigDto](docs/RecentConfigDto.md)
 - [org.openapitools.client.model.RegStatus](docs/RegStatus.md)
 - [org.openapitools.client.model.ReportDto](docs/ReportDto.md)
 - [org.openapitools.client.model.ReportWrapper](docs/ReportWrapper.md)
 - [org.openapitools.client.model.RequestLocation](docs/RequestLocation.md)
 - [org.openapitools.client.model.RestrictedAiModelsDto](docs/RestrictedAiModelsDto.md)
 - [org.openapitools.client.model.RestrictedAiModelsWrapper](docs/RestrictedAiModelsWrapper.md)
 - [org.openapitools.client.model.ReviewConfigDto](docs/ReviewConfigDto.md)
 - [org.openapitools.client.model.RoomDataLifetimeDto](docs/RoomDataLifetimeDto.md)
 - [org.openapitools.client.model.RoomDataLifetimePeriod](docs/RoomDataLifetimePeriod.md)
 - [org.openapitools.client.model.RoomFromTemplateStatusDto](docs/RoomFromTemplateStatusDto.md)
 - [org.openapitools.client.model.RoomFromTemplateStatusWrapper](docs/RoomFromTemplateStatusWrapper.md)
 - [org.openapitools.client.model.RoomGroupArrayWrapper](docs/RoomGroupArrayWrapper.md)
 - [org.openapitools.client.model.RoomGroupDto](docs/RoomGroupDto.md)
 - [org.openapitools.client.model.RoomGroupRequestDto](docs/RoomGroupRequestDto.md)
 - [org.openapitools.client.model.RoomGroupWrapper](docs/RoomGroupWrapper.md)
 - [org.openapitools.client.model.RoomInvitation](docs/RoomInvitation.md)
 - [org.openapitools.client.model.RoomInvitationRequest](docs/RoomInvitationRequest.md)
 - [org.openapitools.client.model.RoomLinkRequest](docs/RoomLinkRequest.md)
 - [org.openapitools.client.model.RoomMissingFileKeysArrayWrapper](docs/RoomMissingFileKeysArrayWrapper.md)
 - [org.openapitools.client.model.RoomMissingFileKeysDto](docs/RoomMissingFileKeysDto.md)
 - [org.openapitools.client.model.RoomNewItemsDto](docs/RoomNewItemsDto.md)
 - [org.openapitools.client.model.RoomPrivacyFilter](docs/RoomPrivacyFilter.md)
 - [org.openapitools.client.model.RoomSecurityDto](docs/RoomSecurityDto.md)
 - [org.openapitools.client.model.RoomSecurityError](docs/RoomSecurityError.md)
 - [org.openapitools.client.model.RoomSecurityWrapper](docs/RoomSecurityWrapper.md)
 - [org.openapitools.client.model.RoomTemplateDto](docs/RoomTemplateDto.md)
 - [org.openapitools.client.model.RoomTemplateStatusDto](docs/RoomTemplateStatusDto.md)
 - [org.openapitools.client.model.RoomTemplateStatusWrapper](docs/RoomTemplateStatusWrapper.md)
 - [org.openapitools.client.model.RoomType](docs/RoomType.md)
 - [org.openapitools.client.model.RoomsMetadataSearchRequestDto](docs/RoomsMetadataSearchRequestDto.md)
 - [org.openapitools.client.model.RoomsNotificationSettingsDto](docs/RoomsNotificationSettingsDto.md)
 - [org.openapitools.client.model.RoomsNotificationSettingsWrapper](docs/RoomsNotificationSettingsWrapper.md)
 - [org.openapitools.client.model.RoomsNotificationsSettingsRequestDto](docs/RoomsNotificationsSettingsRequestDto.md)
 - [org.openapitools.client.model.RunBuilderScriptOutputRequest](docs/RunBuilderScriptOutputRequest.md)
 - [org.openapitools.client.model.RunBuilderScriptRequestDto](docs/RunBuilderScriptRequestDto.md)
 - [org.openapitools.client.model.RunBuilderScriptRequestDtoArgument](docs/RunBuilderScriptRequestDtoArgument.md)
 - [org.openapitools.client.model.SalesRequestDto](docs/SalesRequestDto.md)
 - [org.openapitools.client.model.SaveAdditionalResourcesRequest](docs/SaveAdditionalResourcesRequest.md)
 - [org.openapitools.client.model.SaveAsPdfRequest](docs/SaveAsPdfRequest.md)
 - [org.openapitools.client.model.SaveAuthKeysRequestDto](docs/SaveAuthKeysRequestDto.md)
 - [org.openapitools.client.model.SaveCompanyInfoRequest](docs/SaveCompanyInfoRequest.md)
 - [org.openapitools.client.model.SaveFormRoleMappingDto](docs/SaveFormRoleMappingDto.md)
 - [org.openapitools.client.model.ScheduleDto](docs/ScheduleDto.md)
 - [org.openapitools.client.model.ScheduleWrapper](docs/ScheduleWrapper.md)
 - [org.openapitools.client.model.ScopeResponse](docs/ScopeResponse.md)
 - [org.openapitools.client.model.SearchArea](docs/SearchArea.md)
 - [org.openapitools.client.model.SecurityArrayWrapper](docs/SecurityArrayWrapper.md)
 - [org.openapitools.client.model.SecurityDto](docs/SecurityDto.md)
 - [org.openapitools.client.model.SecurityInfoRequestDto](docs/SecurityInfoRequestDto.md)
 - [org.openapitools.client.model.SecurityInfoSimpleRequestDto](docs/SecurityInfoSimpleRequestDto.md)
 - [org.openapitools.client.model.SecurityRequestDto](docs/SecurityRequestDto.md)
 - [org.openapitools.client.model.SendModuleEventRequest](docs/SendModuleEventRequest.md)
 - [org.openapitools.client.model.ServiceLimitDto](docs/ServiceLimitDto.md)
 - [org.openapitools.client.model.ServiceLimitOrderBy](docs/ServiceLimitOrderBy.md)
 - [org.openapitools.client.model.ServiceLimitPeriod](docs/ServiceLimitPeriod.md)
 - [org.openapitools.client.model.ServiceLimitReportDto](docs/ServiceLimitReportDto.md)
 - [org.openapitools.client.model.ServiceLimitReportWrapper](docs/ServiceLimitReportWrapper.md)
 - [org.openapitools.client.model.ServiceLimitScope](docs/ServiceLimitScope.md)
 - [org.openapitools.client.model.ServiceLimitUsageDto](docs/ServiceLimitUsageDto.md)
 - [org.openapitools.client.model.ServiceLimitWrapper](docs/ServiceLimitWrapper.md)
 - [org.openapitools.client.model.ServicePriceArrayWrapper](docs/ServicePriceArrayWrapper.md)
 - [org.openapitools.client.model.ServicePriceDto](docs/ServicePriceDto.md)
 - [org.openapitools.client.model.SessionRequest](docs/SessionRequest.md)
 - [org.openapitools.client.model.SetAppEnabledRequest](docs/SetAppEnabledRequest.md)
 - [org.openapitools.client.model.SetAppSettingsRequest](docs/SetAppSettingsRequest.md)
 - [org.openapitools.client.model.SetAuditLifetimeSettingsRequest](docs/SetAuditLifetimeSettingsRequest.md)
 - [org.openapitools.client.model.SetCustomFields](docs/SetCustomFields.md)
 - [org.openapitools.client.model.SetDeepLinkHandlingModeRequestDto](docs/SetDeepLinkHandlingModeRequestDto.md)
 - [org.openapitools.client.model.SetFormFieldChangesRequest](docs/SetFormFieldChangesRequest.md)
 - [org.openapitools.client.model.SetManagerRequest](docs/SetManagerRequest.md)
 - [org.openapitools.client.model.SetMemberWebPluginRequest](docs/SetMemberWebPluginRequest.md)
 - [org.openapitools.client.model.SetMetadataValues](docs/SetMetadataValues.md)
 - [org.openapitools.client.model.SetParticipantServiceLimitsRequestDto](docs/SetParticipantServiceLimitsRequestDto.md)
 - [org.openapitools.client.model.SetPublicDto](docs/SetPublicDto.md)
 - [org.openapitools.client.model.SetRestrictedAiModelsRequestDto](docs/SetRestrictedAiModelsRequestDto.md)
 - [org.openapitools.client.model.SetWalletTopUpSettingsRequest](docs/SetWalletTopUpSettingsRequest.md)
 - [org.openapitools.client.model.SettingsDto](docs/SettingsDto.md)
 - [org.openapitools.client.model.SettingsModel](docs/SettingsModel.md)
 - [org.openapitools.client.model.SettingsRequestDto](docs/SettingsRequestDto.md)
 - [org.openapitools.client.model.SettingsWrapper](docs/SettingsWrapper.md)
 - [org.openapitools.client.model.ShareFilterType](docs/ShareFilterType.md)
 - [org.openapitools.client.model.SignupAccountRequestDto](docs/SignupAccountRequestDto.md)
 - [org.openapitools.client.model.SmtpOperationStatusDto](docs/SmtpOperationStatusDto.md)
 - [org.openapitools.client.model.SmtpOperationStatusWrapper](docs/SmtpOperationStatusWrapper.md)
 - [org.openapitools.client.model.SmtpSettingsDto](docs/SmtpSettingsDto.md)
 - [org.openapitools.client.model.SmtpSettingsWrapper](docs/SmtpSettingsWrapper.md)
 - [org.openapitools.client.model.SocketSettingsDto](docs/SocketSettingsDto.md)
 - [org.openapitools.client.model.SocketSettingsWrapper](docs/SocketSettingsWrapper.md)
 - [org.openapitools.client.model.SortOrder](docs/SortOrder.md)
 - [org.openapitools.client.model.SortedByType](docs/SortedByType.md)
 - [org.openapitools.client.model.SsoBindingTypeDto](docs/SsoBindingTypeDto.md)
 - [org.openapitools.client.model.SsoCertificateDto](docs/SsoCertificateDto.md)
 - [org.openapitools.client.model.SsoEncryptAlgorithmTypeDto](docs/SsoEncryptAlgorithmTypeDto.md)
 - [org.openapitools.client.model.SsoFieldMappingDto](docs/SsoFieldMappingDto.md)
 - [org.openapitools.client.model.SsoIdpCertificateActionTypeDto](docs/SsoIdpCertificateActionTypeDto.md)
 - [org.openapitools.client.model.SsoIdpCertificateAdvancedDto](docs/SsoIdpCertificateAdvancedDto.md)
 - [org.openapitools.client.model.SsoIdpSettingsDto](docs/SsoIdpSettingsDto.md)
 - [org.openapitools.client.model.SsoNameIdFormatTypeDto](docs/SsoNameIdFormatTypeDto.md)
 - [org.openapitools.client.model.SsoSettingsConstantsDto](docs/SsoSettingsConstantsDto.md)
 - [org.openapitools.client.model.SsoSettingsConstantsWrapper](docs/SsoSettingsConstantsWrapper.md)
 - [org.openapitools.client.model.SsoSettingsDto](docs/SsoSettingsDto.md)
 - [org.openapitools.client.model.SsoSettingsRequestDto](docs/SsoSettingsRequestDto.md)
 - [org.openapitools.client.model.SsoSettingsWrapper](docs/SsoSettingsWrapper.md)
 - [org.openapitools.client.model.SsoSigningAlgorithmTypeDto](docs/SsoSigningAlgorithmTypeDto.md)
 - [org.openapitools.client.model.SsoSpCertificateActionTypeDto](docs/SsoSpCertificateActionTypeDto.md)
 - [org.openapitools.client.model.SsoSpCertificateAdvancedDto](docs/SsoSpCertificateAdvancedDto.md)
 - [org.openapitools.client.model.StartBackupRequestDto](docs/StartBackupRequestDto.md)
 - [org.openapitools.client.model.StartBackupRestoreRequestDto](docs/StartBackupRestoreRequestDto.md)
 - [org.openapitools.client.model.StartEditRequest](docs/StartEditRequest.md)
 - [org.openapitools.client.model.StartFillingForm](docs/StartFillingForm.md)
 - [org.openapitools.client.model.StartFillingMode](docs/StartFillingMode.md)
 - [org.openapitools.client.model.StartReassignRequestDto](docs/StartReassignRequestDto.md)
 - [org.openapitools.client.model.StartUpdateUserTypeDto](docs/StartUpdateUserTypeDto.md)
 - [org.openapitools.client.model.StorageArrayWrapper](docs/StorageArrayWrapper.md)
 - [org.openapitools.client.model.StorageDto](docs/StorageDto.md)
 - [org.openapitools.client.model.StorageEncryptionRequestDto](docs/StorageEncryptionRequestDto.md)
 - [org.openapitools.client.model.StorageFilter](docs/StorageFilter.md)
 - [org.openapitools.client.model.StorageRequestDto](docs/StorageRequestDto.md)
 - [org.openapitools.client.model.StorageSettingsDto](docs/StorageSettingsDto.md)
 - [org.openapitools.client.model.StorageSettingsWrapper](docs/StorageSettingsWrapper.md)
 - [org.openapitools.client.model.StringArrayWrapper](docs/StringArrayWrapper.md)
 - [org.openapitools.client.model.StringWrapper](docs/StringWrapper.md)
 - [org.openapitools.client.model.StudioDefaultPageSettingsDto](docs/StudioDefaultPageSettingsDto.md)
 - [org.openapitools.client.model.StudioDefaultPageSettingsWrapper](docs/StudioDefaultPageSettingsWrapper.md)
 - [org.openapitools.client.model.SubAccountDto](docs/SubAccountDto.md)
 - [org.openapitools.client.model.SubjectType](docs/SubjectType.md)
 - [org.openapitools.client.model.SubmitFormDto](docs/SubmitFormDto.md)
 - [org.openapitools.client.model.SubscriptionBalanceDto](docs/SubscriptionBalanceDto.md)
 - [org.openapitools.client.model.SubscriptionBalanceWrapper](docs/SubscriptionBalanceWrapper.md)
 - [org.openapitools.client.model.TariffDto](docs/TariffDto.md)
 - [org.openapitools.client.model.TariffQuotaDto](docs/TariffQuotaDto.md)
 - [org.openapitools.client.model.TariffState](docs/TariffState.md)
 - [org.openapitools.client.model.TariffWrapper](docs/TariffWrapper.md)
 - [org.openapitools.client.model.TaskProgressResponseDto](docs/TaskProgressResponseDto.md)
 - [org.openapitools.client.model.TaskProgressResponseWrapper](docs/TaskProgressResponseWrapper.md)
 - [org.openapitools.client.model.TelegramStatusDto](docs/TelegramStatusDto.md)
 - [org.openapitools.client.model.TelegramStatusWrapper](docs/TelegramStatusWrapper.md)
 - [org.openapitools.client.model.TemplatesConfigDto](docs/TemplatesConfigDto.md)
 - [org.openapitools.client.model.TemplatesRequestDto](docs/TemplatesRequestDto.md)
 - [org.openapitools.client.model.TenantAiAccessSettingsDto](docs/TenantAiAccessSettingsDto.md)
 - [org.openapitools.client.model.TenantAiAccessSettingsRequestDto](docs/TenantAiAccessSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantAiAccessSettingsWrapper](docs/TenantAiAccessSettingsWrapper.md)
 - [org.openapitools.client.model.TenantAuditSettingsDto](docs/TenantAuditSettingsDto.md)
 - [org.openapitools.client.model.TenantAuditSettingsRequestDto](docs/TenantAuditSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantAuditSettingsWrapper](docs/TenantAuditSettingsWrapper.md)
 - [org.openapitools.client.model.TenantBannerSettingsDto](docs/TenantBannerSettingsDto.md)
 - [org.openapitools.client.model.TenantBannerSettingsRequestDto](docs/TenantBannerSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantBannerSettingsWrapper](docs/TenantBannerSettingsWrapper.md)
 - [org.openapitools.client.model.TenantDeepLinkSettingsDto](docs/TenantDeepLinkSettingsDto.md)
 - [org.openapitools.client.model.TenantDeepLinkSettingsWrapper](docs/TenantDeepLinkSettingsWrapper.md)
 - [org.openapitools.client.model.TenantDevToolsAccessSettingsDto](docs/TenantDevToolsAccessSettingsDto.md)
 - [org.openapitools.client.model.TenantDevToolsAccessSettingsRequestDto](docs/TenantDevToolsAccessSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantDevToolsAccessSettingsWrapper](docs/TenantDevToolsAccessSettingsWrapper.md)
 - [org.openapitools.client.model.TenantDto](docs/TenantDto.md)
 - [org.openapitools.client.model.TenantIndustry](docs/TenantIndustry.md)
 - [org.openapitools.client.model.TenantModel](docs/TenantModel.md)
 - [org.openapitools.client.model.TenantOwnerDto](docs/TenantOwnerDto.md)
 - [org.openapitools.client.model.TenantQuotaDto](docs/TenantQuotaDto.md)
 - [org.openapitools.client.model.TenantQuotaFeatureDto](docs/TenantQuotaFeatureDto.md)
 - [org.openapitools.client.model.TenantQuotaSettingsDto](docs/TenantQuotaSettingsDto.md)
 - [org.openapitools.client.model.TenantQuotaSettingsRequestDto](docs/TenantQuotaSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantQuotaSettingsWrapper](docs/TenantQuotaSettingsWrapper.md)
 - [org.openapitools.client.model.TenantQuotaWrapper](docs/TenantQuotaWrapper.md)
 - [org.openapitools.client.model.TenantResponseDto](docs/TenantResponseDto.md)
 - [org.openapitools.client.model.TenantStatus](docs/TenantStatus.md)
 - [org.openapitools.client.model.TenantTrustedDomainsType](docs/TenantTrustedDomainsType.md)
 - [org.openapitools.client.model.TenantUserInvitationSettingsDto](docs/TenantUserInvitationSettingsDto.md)
 - [org.openapitools.client.model.TenantUserInvitationSettingsRequestDto](docs/TenantUserInvitationSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantUserInvitationSettingsWrapper](docs/TenantUserInvitationSettingsWrapper.md)
 - [org.openapitools.client.model.TenantWalletService](docs/TenantWalletService.md)
 - [org.openapitools.client.model.TenantWalletServiceSettingsDto](docs/TenantWalletServiceSettingsDto.md)
 - [org.openapitools.client.model.TenantWalletServiceSettingsWrapper](docs/TenantWalletServiceSettingsWrapper.md)
 - [org.openapitools.client.model.TenantWalletSettingsDto](docs/TenantWalletSettingsDto.md)
 - [org.openapitools.client.model.TenantWalletSettingsRequestDto](docs/TenantWalletSettingsRequestDto.md)
 - [org.openapitools.client.model.TenantWalletSettingsWrapper](docs/TenantWalletSettingsWrapper.md)
 - [org.openapitools.client.model.TenantWizardSettingsDto](docs/TenantWizardSettingsDto.md)
 - [org.openapitools.client.model.TenantWrapper](docs/TenantWrapper.md)
 - [org.openapitools.client.model.TerminateRequestDto](docs/TerminateRequestDto.md)
 - [org.openapitools.client.model.TfaAppCodeArrayWrapper](docs/TfaAppCodeArrayWrapper.md)
 - [org.openapitools.client.model.TfaAppCodeDto](docs/TfaAppCodeDto.md)
 - [org.openapitools.client.model.TfaConfirmDataDto](docs/TfaConfirmDataDto.md)
 - [org.openapitools.client.model.TfaConfirmDataWrapper](docs/TfaConfirmDataWrapper.md)
 - [org.openapitools.client.model.TfaRequestDto](docs/TfaRequestDto.md)
 - [org.openapitools.client.model.TfaSettingsArrayWrapper](docs/TfaSettingsArrayWrapper.md)
 - [org.openapitools.client.model.TfaSettingsDto](docs/TfaSettingsDto.md)
 - [org.openapitools.client.model.TfaSetupCodeDto](docs/TfaSetupCodeDto.md)
 - [org.openapitools.client.model.TfaSetupCodeWrapper](docs/TfaSetupCodeWrapper.md)
 - [org.openapitools.client.model.TfaType](docs/TfaType.md)
 - [org.openapitools.client.model.TfaValidateRequestDto](docs/TfaValidateRequestDto.md)
 - [org.openapitools.client.model.ThirdPartyAccountArrayWrapper](docs/ThirdPartyAccountArrayWrapper.md)
 - [org.openapitools.client.model.ThirdPartyAccountDto](docs/ThirdPartyAccountDto.md)
 - [org.openapitools.client.model.ThirdPartyBackupRequestDto](docs/ThirdPartyBackupRequestDto.md)
 - [org.openapitools.client.model.ThirdPartyCheckConversionRequestDto](docs/ThirdPartyCheckConversionRequestDto.md)
 - [org.openapitools.client.model.ThirdPartyChunkedUploadSessionDto](docs/ThirdPartyChunkedUploadSessionDto.md)
 - [org.openapitools.client.model.ThirdPartyChunkedUploadSessionResultDto](docs/ThirdPartyChunkedUploadSessionResultDto.md)
 - [org.openapitools.client.model.ThirdPartyChunkedUploadSessionResultWrapper](docs/ThirdPartyChunkedUploadSessionResultWrapper.md)
 - [org.openapitools.client.model.ThirdPartyChunkedUploadSessionWrapper](docs/ThirdPartyChunkedUploadSessionWrapper.md)
 - [org.openapitools.client.model.ThirdPartyConfigurationDto](docs/ThirdPartyConfigurationDto.md)
 - [org.openapitools.client.model.ThirdPartyConfigurationWrapper](docs/ThirdPartyConfigurationWrapper.md)
 - [org.openapitools.client.model.ThirdPartyDraftLocation](docs/ThirdPartyDraftLocation.md)
 - [org.openapitools.client.model.ThirdPartyFileArrayWrapper](docs/ThirdPartyFileArrayWrapper.md)
 - [org.openapitools.client.model.ThirdPartyFileDto](docs/ThirdPartyFileDto.md)
 - [org.openapitools.client.model.ThirdPartyFileEntryDto](docs/ThirdPartyFileEntryDto.md)
 - [org.openapitools.client.model.ThirdPartyFileWrapper](docs/ThirdPartyFileWrapper.md)
 - [org.openapitools.client.model.ThirdPartyFolderArrayWrapper](docs/ThirdPartyFolderArrayWrapper.md)
 - [org.openapitools.client.model.ThirdPartyFolderContentDto](docs/ThirdPartyFolderContentDto.md)
 - [org.openapitools.client.model.ThirdPartyFolderContentWrapper](docs/ThirdPartyFolderContentWrapper.md)
 - [org.openapitools.client.model.ThirdPartyFolderDto](docs/ThirdPartyFolderDto.md)
 - [org.openapitools.client.model.ThirdPartyFolderWrapper](docs/ThirdPartyFolderWrapper.md)
 - [org.openapitools.client.model.ThirdPartyRequestDto](docs/ThirdPartyRequestDto.md)
 - [org.openapitools.client.model.ThirdPartySaveAsPdfRequest](docs/ThirdPartySaveAsPdfRequest.md)
 - [org.openapitools.client.model.ThirdPartyUploadSessionResponseDto](docs/ThirdPartyUploadSessionResponseDto.md)
 - [org.openapitools.client.model.ThirdPartyUploadSessionResponseWrapper](docs/ThirdPartyUploadSessionResponseWrapper.md)
 - [org.openapitools.client.model.Thumbnail](docs/Thumbnail.md)
 - [org.openapitools.client.model.ThumbnailsDataDto](docs/ThumbnailsDataDto.md)
 - [org.openapitools.client.model.ThumbnailsDataWrapper](docs/ThumbnailsDataWrapper.md)
 - [org.openapitools.client.model.ThumbnailsRequest](docs/ThumbnailsRequest.md)
 - [org.openapitools.client.model.TimeBoundDto](docs/TimeBoundDto.md)
 - [org.openapitools.client.model.TimezoneArrayWrapper](docs/TimezoneArrayWrapper.md)
 - [org.openapitools.client.model.TimezoneDto](docs/TimezoneDto.md)
 - [org.openapitools.client.model.TokenDiagnosticsDto](docs/TokenDiagnosticsDto.md)
 - [org.openapitools.client.model.TokenDiagnosticsWrapper](docs/TokenDiagnosticsWrapper.md)
 - [org.openapitools.client.model.TopUpDepositRequestDto](docs/TopUpDepositRequestDto.md)
 - [org.openapitools.client.model.TransactionInfoDto](docs/TransactionInfoDto.md)
 - [org.openapitools.client.model.TurnOnAdminMessageSettingsRequestDto](docs/TurnOnAdminMessageSettingsRequestDto.md)
 - [org.openapitools.client.model.UnlinkAiProjectSourcesRequest](docs/UnlinkAiProjectSourcesRequest.md)
 - [org.openapitools.client.model.UpcomingPaymentArrayWrapper](docs/UpcomingPaymentArrayWrapper.md)
 - [org.openapitools.client.model.UpcomingPaymentDto](docs/UpcomingPaymentDto.md)
 - [org.openapitools.client.model.UpdateAiProjectModelRequest](docs/UpdateAiProjectModelRequest.md)
 - [org.openapitools.client.model.UpdateApiKeyRequest](docs/UpdateApiKeyRequest.md)
 - [org.openapitools.client.model.UpdateClientRequest](docs/UpdateClientRequest.md)
 - [org.openapitools.client.model.UpdateCommentRequest](docs/UpdateCommentRequest.md)
 - [org.openapitools.client.model.UpdateFileRequest](docs/UpdateFileRequest.md)
 - [org.openapitools.client.model.UpdateFolderMetadataTemplateRequest](docs/UpdateFolderMetadataTemplateRequest.md)
 - [org.openapitools.client.model.UpdateGroupRequest](docs/UpdateGroupRequest.md)
 - [org.openapitools.client.model.UpdateMemberCultureRequest](docs/UpdateMemberCultureRequest.md)
 - [org.openapitools.client.model.UpdateMemberRequestDto](docs/UpdateMemberRequestDto.md)
 - [org.openapitools.client.model.UpdateMembersQuotaRequestDto](docs/UpdateMembersQuotaRequestDto.md)
 - [org.openapitools.client.model.UpdateMembersQuotaRequestDtoQuota](docs/UpdateMembersQuotaRequestDtoQuota.md)
 - [org.openapitools.client.model.UpdateMembersRequestDto](docs/UpdateMembersRequestDto.md)
 - [org.openapitools.client.model.UpdateMetadataFieldRequest](docs/UpdateMetadataFieldRequest.md)
 - [org.openapitools.client.model.UpdateMetadataTemplate](docs/UpdateMetadataTemplate.md)
 - [org.openapitools.client.model.UpdatePhotoMemberRequest](docs/UpdatePhotoMemberRequest.md)
 - [org.openapitools.client.model.UpdateRoomGroupRequest](docs/UpdateRoomGroupRequest.md)
 - [org.openapitools.client.model.UpdateRoomRequest](docs/UpdateRoomRequest.md)
 - [org.openapitools.client.model.UpdateRoomsQuotaRequestDto](docs/UpdateRoomsQuotaRequestDto.md)
 - [org.openapitools.client.model.UpdateRoomsRoomIdsRequestDto](docs/UpdateRoomsRoomIdsRequestDto.md)
 - [org.openapitools.client.model.UpdateServiceLimitRequestDto](docs/UpdateServiceLimitRequestDto.md)
 - [org.openapitools.client.model.UpdateTagRequestDto](docs/UpdateTagRequestDto.md)
 - [org.openapitools.client.model.UpdateWebhooksConfigRequestDto](docs/UpdateWebhooksConfigRequestDto.md)
 - [org.openapitools.client.model.UploadResultDto](docs/UploadResultDto.md)
 - [org.openapitools.client.model.UploadResultWrapper](docs/UploadResultWrapper.md)
 - [org.openapitools.client.model.UploadSessionResponseDto](docs/UploadSessionResponseDto.md)
 - [org.openapitools.client.model.UploadSessionResponseWrapper](docs/UploadSessionResponseWrapper.md)
 - [org.openapitools.client.model.UsageSpaceStatItemArrayWrapper](docs/UsageSpaceStatItemArrayWrapper.md)
 - [org.openapitools.client.model.UsageSpaceStatItemDto](docs/UsageSpaceStatItemDto.md)
 - [org.openapitools.client.model.UserConfigDto](docs/UserConfigDto.md)
 - [org.openapitools.client.model.UserExistsResponseDto](docs/UserExistsResponseDto.md)
 - [org.openapitools.client.model.UserExistsResponseWrapper](docs/UserExistsResponseWrapper.md)
 - [org.openapitools.client.model.UserInvitation](docs/UserInvitation.md)
 - [org.openapitools.client.model.UserInvitationRequestDto](docs/UserInvitationRequestDto.md)
 - [org.openapitools.client.model.UserServiceLimitDto](docs/UserServiceLimitDto.md)
 - [org.openapitools.client.model.ValidationErrorResponse](docs/ValidationErrorResponse.md)
 - [org.openapitools.client.model.ValidationResult](docs/ValidationResult.md)
 - [org.openapitools.client.model.VectorizationStatus](docs/VectorizationStatus.md)
 - [org.openapitools.client.model.WalletQuantityRequestDto](docs/WalletQuantityRequestDto.md)
 - [org.openapitools.client.model.WalletServiceArrayWrapper](docs/WalletServiceArrayWrapper.md)
 - [org.openapitools.client.model.WalletServiceDto](docs/WalletServiceDto.md)
 - [org.openapitools.client.model.WalletServiceWrapper](docs/WalletServiceWrapper.md)
 - [org.openapitools.client.model.WatermarkAdditions](docs/WatermarkAdditions.md)
 - [org.openapitools.client.model.WatermarkDto](docs/WatermarkDto.md)
 - [org.openapitools.client.model.WatermarkOnDrawDto](docs/WatermarkOnDrawDto.md)
 - [org.openapitools.client.model.WatermarkParagraphDto](docs/WatermarkParagraphDto.md)
 - [org.openapitools.client.model.WatermarkRequestDto](docs/WatermarkRequestDto.md)
 - [org.openapitools.client.model.WatermarkTextRunDto](docs/WatermarkTextRunDto.md)
 - [org.openapitools.client.model.WebItemSecurityRequestDto](docs/WebItemSecurityRequestDto.md)
 - [org.openapitools.client.model.WebItemsSecurityRequestDto](docs/WebItemsSecurityRequestDto.md)
 - [org.openapitools.client.model.WebPluginArrayWrapper](docs/WebPluginArrayWrapper.md)
 - [org.openapitools.client.model.WebPluginBaseDto](docs/WebPluginBaseDto.md)
 - [org.openapitools.client.model.WebPluginDto](docs/WebPluginDto.md)
 - [org.openapitools.client.model.WebPluginRequest](docs/WebPluginRequest.md)
 - [org.openapitools.client.model.WebPluginWrapper](docs/WebPluginWrapper.md)
 - [org.openapitools.client.model.WebhookGroupStatus](docs/WebhookGroupStatus.md)
 - [org.openapitools.client.model.WebhookRetryRequestDto](docs/WebhookRetryRequestDto.md)
 - [org.openapitools.client.model.WebhookTrigger](docs/WebhookTrigger.md)
 - [org.openapitools.client.model.WebhookTriggerArrayWrapper](docs/WebhookTriggerArrayWrapper.md)
 - [org.openapitools.client.model.WebhookTriggerDto](docs/WebhookTriggerDto.md)
 - [org.openapitools.client.model.WebhooksConfigDto](docs/WebhooksConfigDto.md)
 - [org.openapitools.client.model.WebhooksConfigWithStatusArrayWrapper](docs/WebhooksConfigWithStatusArrayWrapper.md)
 - [org.openapitools.client.model.WebhooksConfigWithStatusDto](docs/WebhooksConfigWithStatusDto.md)
 - [org.openapitools.client.model.WebhooksConfigWrapper](docs/WebhooksConfigWrapper.md)
 - [org.openapitools.client.model.WebhooksLogArrayWrapper](docs/WebhooksLogArrayWrapper.md)
 - [org.openapitools.client.model.WebhooksLogDto](docs/WebhooksLogDto.md)
 - [org.openapitools.client.model.WebhooksLogWrapper](docs/WebhooksLogWrapper.md)
 - [org.openapitools.client.model.WhiteLabelItemArrayWrapper](docs/WhiteLabelItemArrayWrapper.md)
 - [org.openapitools.client.model.WhiteLabelItemDto](docs/WhiteLabelItemDto.md)
 - [org.openapitools.client.model.WhiteLabelItemPathDto](docs/WhiteLabelItemPathDto.md)
 - [org.openapitools.client.model.WhiteLabelItemSizeDto](docs/WhiteLabelItemSizeDto.md)
 - [org.openapitools.client.model.WhiteLabelLogoType](docs/WhiteLabelLogoType.md)
 - [org.openapitools.client.model.WhiteLabelRequestDto](docs/WhiteLabelRequestDto.md)
 - [org.openapitools.client.model.WizardRequestDto](docs/WizardRequestDto.md)
 - [org.openapitools.client.model.WizardSettingsDto](docs/WizardSettingsDto.md)
 - [org.openapitools.client.model.WizardSettingsWrapper](docs/WizardSettingsWrapper.md)
 - [org.openapitools.client.model.XlsxReportResponseDto](docs/XlsxReportResponseDto.md)
 - [org.openapitools.client.model.XlsxReportResponseWrapper](docs/XlsxReportResponseWrapper.md)

</details>

## Recommendation

It's recommended to create an instance of `ApiClient` per thread in a multithreaded environment to avoid any potential issues.

## Author

support@onlyoffice.com

