

# AiAttachment

Persistent record for a single attachment (file or image) referenced from a user message. Files carry extracted text in `content`; images carry base64 data in `base64`. Metadata (`title`, `path`, `type`) is always present for display purposes regardless of whether the heavy payload is loaded.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Storage-assigned UUID. |  |
|**kind** | [**KindEnum**](#KindEnum) | file | image. |  |
|**source** | [**SourceEnum**](#SourceEnum) | Where the attachment came from: `user` - attached by the user (also when unset); `tool` - produced by a tool call (for example `generate_image`). |  [optional] |
|**title** | **String** | Display label (filename or user-visible title). |  |
|**content** | **String** | Extracted text for files. |  [optional] |
|**base64** | **String** | Base64 data URL for images. |  [optional] |
|**path** | **String** | Original host file path (for files). |  [optional] |
|**type** | **BigDecimal** | ONLYOFFICE file type code (for files). |  [optional] |
|**messageId** | **String** | Owning message id once linked. Unset while the attachment is a draft. |  [optional] |
|**threadId** | **String** | Owning thread id once linked. Unset while the attachment is a draft. |  [optional] |
|**entityId** | **String** | The room or folder the attachment was created in, as an opaque token; once the attachment is bound to a message it repeats the thread's own scope. |  [optional] |
|**createdAt** | **BigDecimal** | Storage-assigned creation timestamp. |  |
|**canAnalyze** | **Boolean** | Whether the attached form can be analyzed. |  [optional] |
|**formKeys** | [**List&lt;AiAttachmentFormKeysInner&gt;**](AiAttachmentFormKeysInner.md) | Keys of the fields inside the form. `key` is the field identifier, `text` its human-readable label. |  [optional] |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| FILE | &quot;file&quot; |
| IMAGE | &quot;image&quot; |



## Enum: SourceEnum

| Name | Value |
|---- | -----|
| USER | &quot;user&quot; |
| TOOL | &quot;tool&quot; |



