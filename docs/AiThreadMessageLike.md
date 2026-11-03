

# AiThreadMessageLike

A single chat message as it travels on the wire.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Storage-assigned message id (absent on inbound drafts). |  [optional] |
|**role** | [**RoleEnum**](#RoleEnum) | Message author role. |  |
|**content** | [**AiThreadMessageLikeContent**](AiThreadMessageLikeContent.md) |  |  |
|**createdAt** | **String** | Creation timestamp, ISO-8601 on the wire. |  [optional] |
|**status** | [**AiThreadMessageLikeStatus**](AiThreadMessageLikeStatus.md) |  |  [optional] |
|**metadata** | **Object** | Per-message metadata. The chat library writes `custom` (with the round's `contextEntityId`) and `steps` (token usage per provider request); `unstable_state`, `unstable_annotations`, `unstable_data` and `submittedFeedback` may appear as well. Read it as an open map. |  [optional] |
|**attachments** | **List&lt;Object&gt;** | Attachments linked to the message (`id`, `type`, `name`, `contentType`, `status`, `content`). Read them as open objects. |  [optional] |



## Enum: RoleEnum

| Name | Value |
|---- | -----|
| USER | &quot;user&quot; |
| ASSISTANT | &quot;assistant&quot; |
| SYSTEM | &quot;system&quot; |



